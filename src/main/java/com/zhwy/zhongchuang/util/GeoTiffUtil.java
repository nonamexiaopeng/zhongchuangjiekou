package com.zhwy.zhongchuang.util;

import com.zhwy.zhongchuang.service.CompositeRiskService;
import org.geotools.coverage.grid.GridCoverage2D;
import org.geotools.coverage.grid.GridCoverageFactory;
import org.geotools.gce.geotiff.GeoTiffReader;
import org.geotools.gce.geotiff.GeoTiffWriter;
import org.geotools.geometry.jts.ReferencedEnvelope;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.media.jai.RasterFactory;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GeoTiffUtil {
    private static final Logger logger = LoggerFactory.getLogger(CompositeRiskService.class);

    /**
     * 读取多个TIFF文件并进行像元级加权叠加
     */
    public static void createCompositeRaster(List<String> inputPaths, List<Double> weights, String outputPath) throws Exception {
        if (inputPaths.size() != weights.size()) {
            throw new IllegalArgumentException("输入文件数量与权重数量不一致");
        }

        logger.info("开始读取 {} 个栅格文件", inputPaths.size());
        List<GridCoverage2D> coverages = new ArrayList<>();
        for (String path : inputPaths) {
            GeoTiffReader reader = new GeoTiffReader(new File(path));
            GridCoverage2D coverage = reader.read(null);
            coverages.add(coverage);
            reader.dispose();
        }
        
        // 以第一个栅格为基准
        GridCoverage2D base = coverages.get(0);
        ReferencedEnvelope env = (ReferencedEnvelope) base.getEnvelope();
        int width = base.getRenderedImage().getWidth();
        int height = base.getRenderedImage().getHeight();
        
        logger.info("基准栅格: {}x{} 像素", width, height);
        
        // 创建输出栅格
        WritableRaster resultRaster = RasterFactory.createBandedRaster(DataBuffer.TYPE_FLOAT, width, height, 1, null);
        
        // 像元级加权叠加计算
        logger.info("开始像元级加权计算...");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double sum = 0.0;
                
                for (int i = 0; i < coverages.size(); i++) {
                    Raster raster = coverages.get(i).getRenderedImage().getData();
                    double pixelValue = raster.getSampleDouble(x, y, 0);
                    double weight = weights.get(i);
                    
                    if (!Double.isNaN(pixelValue)) {
                        sum += pixelValue * weight;
                    }
                }
                
                resultRaster.setSample(x, y, 0, sum);
            }
        }
        
        // 创建并输出结果
        GridCoverageFactory gcf = new GridCoverageFactory();
        GridCoverage2D resultCoverage = gcf.create("composite_risk", resultRaster, env);
        writeGridCoverageAsGeoTiff(resultCoverage, outputPath);
        
        logger.info("结果栅格已输出: {}", outputPath);
        
        // 清理资源
        for (GridCoverage2D cov : coverages) {
            cov.dispose(true);
        }
    }

    /**
     * 写 GridCoverage2D 到 GeoTIFF 文件
     */
    public static void writeGridCoverageAsGeoTiff(GridCoverage2D coverage, String path) throws Exception {
        File out = new File(path);
        GeoTiffWriter writer = new GeoTiffWriter(out);
        writer.write(coverage, null);
        writer.dispose();
    }

    /**
     * 复制 GeoTIFF 文件
     */
    public static void copyGeoTiff(String src, String dst) throws Exception {
        java.nio.file.Files.copy(new File(src).toPath(), new File(dst).toPath(), 
            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * 从 GridCoverage2D 中抽样（返回所有像元的值数组）
     */
    public static double[] sampleValuesFromCoverage(GridCoverage2D cov) {
        int w = cov.getRenderedImage().getWidth();
        int h = cov.getRenderedImage().getHeight();
        double[] vals = new double[w * h];
        Raster r = cov.getRenderedImage().getData();
        int idx = 0;
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double v = r.getSampleDouble(x, y, 0);
                if (Double.isNaN(v)) v = 0;
                vals[idx++] = v;
            }
        }
        return vals;
    }

    /**
     * 对 coverage 根据 breaks 生成分类 coverage（每个像元替换为 class index）
     */
    public static GridCoverage2D classifyCoverage(GridCoverage2D cov, double[] breaks) {
        int w = cov.getRenderedImage().getWidth();
        int h = cov.getRenderedImage().getHeight();
        WritableRaster wr = RasterFactory.createBandedRaster(DataBuffer.TYPE_FLOAT, w, h, 1, null);
        Raster r = cov.getRenderedImage().getData();

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                double v = r.getSampleDouble(x, y, 0);
                int cls = classifyValue(v, breaks);
                wr.setSample(x, y, 0, cls);
            }
        }

        ReferencedEnvelope env = (ReferencedEnvelope) cov.getEnvelope();
        GridCoverageFactory gcf = new GridCoverageFactory();
        return gcf.create("classified", wr, env);
    }

    private static int classifyValue(double v, double[] breaks) {
        if (breaks == null || breaks.length == 0) return 0;
        for (int i = 0; i < breaks.length - 1; i++) {
            if (v >= breaks[i] && v < breaks[i + 1]) return i;
        }
        if (v < breaks[0]) return -1;
        return breaks.length - 1;
    }
}
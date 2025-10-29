package com.zhwy.zhongchuang.service;

import com.zhwy.zhongchuang.dto.CompositeRiskResult;
import com.zhwy.zhongchuang.request.CompositeRiskRequest;
import com.zhwy.zhongchuang.util.GeoTiffUtil;
import com.zhwy.zhongchuang.util.JenksNaturalBreaks;
import org.geotools.coverage.grid.GridCoverage2D;
import org.geotools.gce.geotiff.GeoTiffReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class CompositeRiskService {

    private static final Logger logger = LoggerFactory.getLogger(CompositeRiskService.class);

    /**
     * 主入口：根据 request 决定运行模式
     */
    public CompositeRiskResult calculate(CompositeRiskRequest request) throws Exception {
        logger.info("开始验证请求参数...");
        validateRequest(request);
        logger.info("请求参数验证通过");

        // 若传入 rasterPaths 则走栅格叠加模式
        if (request.getRasterPaths() != null && !request.getRasterPaths().isEmpty()) {
            logger.info("进入栅格叠加模式，栅格文件数量: {}", request.getRasterPaths().size());
            return computeFromRasters(request);
        } else {
            logger.info("进入标量计算模式，指标数量: {}", request.getIndexes().size());
            return computeFromScalars(request);
        }
    }

    private void validateRequest(CompositeRiskRequest req) {
        logger.debug("验证请求参数...");
        
        // 简单校验
        if (req.getWeights() == null || req.getWeights().isEmpty()) {
            throw new IllegalArgumentException("必须提供 weights");
        }
        
        double sumW = req.getWeights().stream().filter(Objects::nonNull).mapToDouble(Double::doubleValue).sum();
        logger.debug("权重总和: {}", sumW);
        
        if (Math.abs(sumW - 1.0) > 1e-6) {
            throw new IllegalArgumentException("权重总和必须为1，当前和=" + sumW);
        }
        
        logger.debug("权重验证通过");
    }

    /**
     * 标量模式：简单的加权计算（演示用）
     */
    private CompositeRiskResult computeFromScalars(CompositeRiskRequest req) throws Exception {
        List<Double> indexes = req.getIndexes();
        List<Double> weights = req.getWeights();

        logger.info("标量计算 - 指标数量: {}, 权重数量: {}", indexes.size(), weights.size());

        if (indexes == null || indexes.size() != weights.size()) {
            throw new IllegalArgumentException("indexes 与 weights 数量不一致");
        }

        double composite = 0.0;
        for (int i = 0; i < indexes.size(); i++) {
            double index = indexes.get(i);
            double weight = weights.get(i);
            composite += index * weight;
            logger.debug("指标[{}]: 值={}, 权重={}, 贡献值={}", i, index, weight, index * weight);
        }

        logger.info("综合风险值计算结果: {}", composite);

        String outDir = req.getOutputDir();
        logger.info("创建输出目录: {}", outDir);
        new File(outDir).mkdirs();
        
        // 标量模式只返回计算结果，不生成TIFF
        return new CompositeRiskResult(composite, null, null, "success");
    }

    /**
     * 栅格叠加模式：读取 input rasters -> 加权融合 -> 输出 GeoTIFF
     */
    private CompositeRiskResult computeFromRasters(CompositeRiskRequest req) throws Exception {
        List<String> rasterPaths = req.getRasterPaths();
        List<Double> weights = req.getWeights();

        logger.info("栅格叠加 - 栅格文件数量: {}, 权重数量: {}", rasterPaths.size(), weights.size());

        if (rasterPaths.size() != weights.size()) {
            throw new IllegalArgumentException("rasterPaths 与 weights 数量不一致");
        }

        String outDir = req.getOutputDir();
        logger.info("创建输出目录: {}", outDir);
        new File(outDir).mkdirs();
        String outPath = outDir + File.separator + "composite_risk.tif";
        String classifiedPath = outDir + File.separator + "composite_risk_classified.tif";

        logger.info("开始栅格叠加计算...");
        
        // 核心：多源栅格数据加权叠加
        GeoTiffUtil.createCompositeRaster(rasterPaths, weights, outPath);
        
        logger.info("栅格叠加完成，输出文件: {}", outPath);

        // 读取结果并计算统计信息
        GridCoverage2D result = readOutputRaster(outPath);
        double[] values = GeoTiffUtil.sampleValuesFromCoverage(result);
        double mean = Arrays.stream(values).average().orElse(0);
        double max = Arrays.stream(values).max().orElse(0);
        double min = Arrays.stream(values).min().orElse(0);
        
        logger.info("结果统计 - 平均值: {:.4f}, 最小值: {:.4f}, 最大值: {:.4f}", mean, min, max);

        // 分类处理
        try {
            logger.info("开始Jenks分类...");
            int numClasses = Math.min(5, values.length);
            JenksNaturalBreaks jb = new JenksNaturalBreaks(values, numClasses);
            double[] breaks = jb.getBreaks();
            logger.info("Jenks分类断点: {}", Arrays.toString(breaks));

            GridCoverage2D classified = GeoTiffUtil.classifyCoverage(result, breaks);
            GeoTiffUtil.writeGridCoverageAsGeoTiff(classified, classifiedPath);
            logger.info("分类结果已输出: {}", classifiedPath);
        } catch (Exception e) {
            logger.error("Jenks分类失败: {}，跳过分类步骤", e.getMessage());
            GeoTiffUtil.copyGeoTiff(outPath, classifiedPath);
            logger.info("使用原文件作为分类结果");
        }

        return new CompositeRiskResult(mean, outPath, classifiedPath, "success");
    }

    private GridCoverage2D readOutputRaster(String path) throws Exception {
        GeoTiffReader reader = new GeoTiffReader(new File(path));
        return reader.read(null);
    }
}
package com.zhwy.zhongchuang.request;

import java.util.List;

public class CompositeRiskRequest {
    // 灾种名，逗号分隔或列表均可（可用于记录/展示）
    private List<String> hazards;

    // 标量索引：对应 hazards 的每个灾种的单值危险性指数 (0..1)
    private List<Double> indexes;

    // 权重：对应 hazards 的每个灾种，和应为 1.0（允许微误差）
    private List<Double> weights;

    // 可选：每灾种对应的 GeoTIFF 服务/磁盘路径（如果提供，则走栅格融合）
    private List<String> rasterPaths;

    // 输出目录（可覆盖默认）
    private String outputDir = "C:\\zhwy\\geotiff";

    // 输出格式，目前仅支持 "GeoTIFF"
    private String outputFormat = "GeoTIFF";

    // getter / setter
    // ... (省略标准 getter/setter，实际复制时请生成或使用 Lombok)
    public List<String> getHazards() { return hazards; }
    public void setHazards(List<String> hazards) { this.hazards = hazards; }
    public List<Double> getIndexes() { return indexes; }
    public void setIndexes(List<Double> indexes) { this.indexes = indexes; }
    public List<Double> getWeights() { return weights; }
    public void setWeights(List<Double> weights) { this.weights = weights; }
    public List<String> getRasterPaths() { return rasterPaths; }
    public void setRasterPaths(List<String> rasterPaths) { this.rasterPaths = rasterPaths; }
    public String getOutputDir() { return outputDir; }
    public void setOutputDir(String outputDir) { this.outputDir = outputDir; }
    public String getOutputFormat() { return outputFormat; }
    public void setOutputFormat(String outputFormat) { this.outputFormat = outputFormat; }
}

package com.zhwy.zhongchuang.dto;

public class CompositeRiskResult {
    private Double compositeValue;
    private String rasterPath;
    private String classifiedRasterPath;
    private String status;

    public CompositeRiskResult(Double compositeValue, String rasterPath, String classifiedRasterPath, String status) {
        this.compositeValue = compositeValue;
        this.rasterPath = rasterPath;
        this.classifiedRasterPath = classifiedRasterPath;
        this.status = status;
    }

    public Double getCompositeValue() {
        return compositeValue;
    }

    public void setCompositeValue(Double compositeValue) {
        this.compositeValue = compositeValue;
    }

    public String getRasterPath() {
        return rasterPath;
    }

    public void setRasterPath(String rasterPath) {
        this.rasterPath = rasterPath;
    }

    public String getClassifiedRasterPath() {
        return classifiedRasterPath;
    }

    public void setClassifiedRasterPath(String classifiedRasterPath) {
        this.classifiedRasterPath = classifiedRasterPath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
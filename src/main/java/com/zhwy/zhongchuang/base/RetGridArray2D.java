package com.zhwy.zhongchuang.base;

import java.io.Serializable;
import java.util.ArrayList;

public class RetGridArray2D implements Serializable {
    private static final long serialVersionUID = 8269993518539494655L;

    /** 格点数据 */
    private ArrayList<float[]> datas = new ArrayList<float[]>();
    /** 请求信息 */
    private RequestInfo requestInfo;
    /** 起始纬度 */
    private float startLat = 0.00f;
    /** 起始经度 */
    private float startLon = 0.00f;
    /** 结束纬度 */
    private float endLat = 0.00f;
    /** 结束经度 */
    private float endLon = 0.00f;
    /** 纬度计数 */
    private int latCount = 0;
    /** 经度计数 */
    private int lonCount = 0;
    /** 纬度步长 */
    private float latStep = 0.00f;
    /** 经度步长 */
    private float lonStep = 0.00f;
    /** 单位 */
    private String units = "";
    /** 服务要素名称 */
    private String userEleName = "";
    /** 纬度 */
    private float[] lats;
    /** 经度 */
    private float[] lons;
    /** 缺测值 */
    float missing;
    /** 列数 */
    private int columns = 0;

    /**
     * 格点数据结构
     */
    public RetGridArray2D() {
        datas = new ArrayList<float[]>();
    }

    public ArrayList<float[]> getDatas() {
        return datas;
    }

    public void setDatas(ArrayList<float[]> datas) {
        this.datas = datas;
    }

    public RequestInfo getRequestInfo() {
        return requestInfo;
    }

    public void setRequestInfo(RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    public float getStartLat() {
        return startLat;
    }

    public void setStartLat(float startLat) {
        this.startLat = startLat;
    }

    public float getStartLon() {
        return startLon;
    }

    public void setStartLon(float startLon) {
        this.startLon = startLon;
    }

    public float getEndLat() {
        return endLat;
    }

    public void setEndLat(float endLat) {
        this.endLat = endLat;
    }

    public float getEndLon() {
        return endLon;
    }

    public void setEndLon(float endLon) {
        this.endLon = endLon;
    }

    public int getLatCount() {
        return latCount;
    }

    public void setLatCount(int latCount) {
        this.latCount = latCount;
    }

    public int getLonCount() {
        return lonCount;
    }

    public void setLonCount(int lonCount) {
        this.lonCount = lonCount;
    }

    public float getLatStep() {
        return latStep;
    }

    public void setLatStep(float latStep) {
        this.latStep = latStep;
    }

    public float getLonStep() {
        return lonStep;
    }

    public void setLonStep(float lonStep) {
        this.lonStep = lonStep;
    }

    /** 获取要素单位 */
    public String getUnits() {
        return units;
    }

    /**
     * 设置要素单位
     * @param units 单位
     */
    public void setUnits(String units) {
        this.units = units;
    }

    /** 获取要素服务名 */
    public String getUserEleName() {
        return userEleName;
    }

    /**
     * 设置要素服务名
     * @param userEleName 要素服务名
     */
    public void setUserEleName(String userEleName) {
        this.userEleName = userEleName;
    }

    /**
     * 获取纬度值列表
     * @return
     */
    public float[] getLats() {
        // 纬度间隔数据有
        if ((lats == null) && (latStep > 0)) {
            lats = new float[latCount];
            for (int i = 0; i < latCount; i++) {
                lats[i] = this.startLat + i * latStep;
            }
        }
        return lats;
    }

    public void setLats(float[] lats) {
        this.lats = lats;
    }

    public float[] getLons() {
        // 纬度间隔数据有
        if ((lons == null) && (lonStep > 0)) {
            lats = new float[this.lonCount];
            for (int i = 0; i < lonCount; i++) {
                lons[i] = this.startLon + i * lonStep;
            }
        }
        return lons;
    }

    public void setLons(float[] lons) {
        this.lons = lons;
    }

    public float getMissing() {
        return missing;
    }

    public void setMissing(float missing) {
        this.missing = missing;
    }

    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }
}


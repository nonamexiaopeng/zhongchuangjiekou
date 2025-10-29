package com.zhwy.zhongchuang.base;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @Description:
 * @author 
 */
public class RetGridScalar implements Serializable {
	private static final long serialVersionUID = 860558835648697094L;

	/** 标量数据 */
	private float[] datas;
	/** 请求信息 */
	private RequestInfo requestInfo = null;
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
	/** 时间 */
	private float[] times;
	/** 层次 */
	private float[] levels;
	/** 纬度 */
	private float[] lats;
	/** 经度 */
	private float[] lons;
	/** 数据形状说明，即time,level,lat,lon */
	private int[] shape;
	/** 缺测值 */
	float missing;

	public float getMissing() {
		return missing;
	}

	public void setMissing(float missing) {
		this.missing = missing;
	}

	public float[] getDatas() {
		return datas;
	}

	public void setDatas(float[] datas) {
		if (this.datas == null) {
			this.datas = new float[datas.length];
		}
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

	public float[] getTimes() {
		return times;
	}

	public void setTimes(float[] times) {
		this.times = times;
	}

	public float[] getLevels() {
		return levels;
	}

	public void setLevels(float[] levels) {
		this.levels = levels;
	}

	public float[] getLats() {
		return lats;
	}

	public void setLats(float[] lats) {
		this.lats = lats;
	}

	public float[] getLons() {
		return lons;
	}

	public void setLons(float[] lons) {
		this.lons = lons;
	}

	/** 获取要素单位 */
	public String getUnits() {
		return units;
	}
	
	/** 
	 * 设置要素单位
	 * @param units 要素单位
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
	 * 数据形状说明，即time,level,lat,lon
	 */
	public int[] getShape() {
		return shape;
	}

	/**
	 * 设置数据维度信息
	 * @param shape 数据形状说明，即time,level,lat,lon
	 */
	public void setShape(int[] shape) {
		this.shape = shape;
	}

	/**
	 * 转为RetGridArray2D结构
	 * 
	 * @return
	 */
	public RetGridArray2D toRetGridArray2D() {
		RetGridArray2D result = new RetGridArray2D();
		result.setRequestInfo(requestInfo);
		result.setStartLat(startLat);
		result.setStartLon(startLon);
		result.setEndLat(endLat);
		result.setEndLon(endLon);
		result.setLatCount(latCount);
		result.setLonCount(lonCount);
		result.setLatStep(latStep);
		result.setLonStep(lonStep);
		result.setUserEleName(userEleName);
		result.setUnits(units);
		result.setColumns(lonCount);
		result.setMissing(missing);

		ArrayList<float[]> dataList = new ArrayList<float[]>();
		for (int i = 0; i < latCount; i++) {
			float[] cols = new float[lonCount];
            System.arraycopy(datas, i * lonCount + 0, cols, 0, lonCount);
			dataList.add(cols);
		}
		result.setDatas(dataList);
		return result;
	}

	/**
	 * 转为2维标量
	 * @return
	 */
	public RetGridScalar2D toRetGridScalar2D() {
		RetGridScalar2D result = new RetGridScalar2D();
		result.setRequestInfo(requestInfo);
		result.setStartLat(startLat);
		result.setStartLon(startLon);
		result.setEndLat(endLat);
		result.setEndLon(endLon);
		result.setLatCount(latCount);
		result.setLonCount(lonCount);
		result.setLatStep(latStep);
		result.setLonStep(lonStep);	
		result.setUserEleName(userEleName);
		result.setUnits(units);
		result.setMissing(missing);
		result.setShape(shape);
		int size = 1;
		for (int i = 0; i < shape.length; i++) {
			size *= shape[i];
		}
		float[] values = new float[size];
//		for (int i = 0; i < size; i++) {
//			values[i] = this.datas[i];
//		}
		System.arraycopy(this.datas, 0, values, 0, size);
		result.setByteSize(size * 4L);
		result.setDatas(values);
		return result;
	}

}

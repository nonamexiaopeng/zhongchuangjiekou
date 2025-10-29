package com.zhwy.zhongchuang.base;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @Description:
 * @author 
 */
public class RetGridScalar2D implements Serializable {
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

	/** 纬度 */
	private float[] lats;
	/** 经度 */
	private float[] lons;
	/** 缺测值 */
	float missing;
	/** 数据形状说明，即time,level,lat,lon */
	private int[] shape;
	/** 数据字节数 */
	long byteSize = 0L;

	public float[] getDatas() {
		return datas;
	}

	public void setDatas(float[] datas) {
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
	
	/** 数据形状说明，即time,level,lat,lon */
	public int[] getShape() {
		return shape;
	}

	/**
	 * 设置数据维度信息 
	 * @param shape time,level,lat,lon
	 */
	public void setShape(int[] shape) {
		this.shape = shape;
	}

	public float[] getLats() {
		// 纬度间隔数据有
		if (lats == null) {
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
			lons = new float[this.lonCount];
			for (int i = 0; i < lonCount; i++) {
				lons[i] = this.startLon + i * lonStep;
			}
		}
		return lons;
	}

	public void setLons(float[] lons) {
		this.lons = lons;
	}

	/** 要素单位 */
	public String getUnits() {
		return units;
	}

	/**
	 * 要素单位
	 * @param units 单位
	 */
	public void setUnits(String units) {
		this.units = units;
	}

	/** 要素服务名 */
	public String getUserEleName() {
		return userEleName;
	}

	/**
	 * 设置要素服务名
	 * @param userEleName
	 */
	public void setUserEleName(String userEleName) {
		this.userEleName = userEleName;
	}

	public float getMissing() {
		return missing;
	}

	public void setMissing(float missing) {
		this.missing = missing;
	}

	/**
	 * 得到字节数
	 * @return
	 */
	public long getByteSize() {
		if (byteSize == 0) {
			long size = 0;
			if (datas != null) {
				size = datas.length;
			}
			byteSize = size * 4;
		}
		return byteSize;
	}

	public void setByteSize(long byteSize) {
		this.byteSize = byteSize;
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

}

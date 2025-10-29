package com.zhwy.zhongchuang.base;

import java.io.Serializable;

/**
 * @Description:
 * @author 
 */
public class RetGridVector2D implements Serializable{
	private static final long serialVersionUID = -5458232421553745325L;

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
	/** 纬度 */
	private float[] lats;
	/** 经度 */
	private float[] lons;
	/** U分量数据 */
	private float[] u_datas;
	/** V分量数据 */
	private float[] v_datas;
	/** U分量缺测值 **/
	private float uMissing = -9999.0f;
	/** V分量缺测值 **/
	private float vMissing = -9999.0f;
	/** 字节数量 */
	private long byteSize = 0L;
	/** u变量名称 */
	private String u_userEleName = "";
	/** v变量名称 */
	private String v_userEleName = "";
	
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
	
	public float[] getLats() {
		// 纬度间隔数据有
		if ((lats == null) && (latStep > 0)) {
			lats = new float[latCount];
			for (int i = 0; i < latCount; i++) {
				lats[i] = startLat + i * latStep;
			}
		}
		return lats;
	}

	public void setLats(float[] lats) {
		this.lats = lats;
	}

	public float[] getLons() {
		// 纬度间隔数据有
		if (lons == null && lonStep > 0) {
			lons = new float[lonCount];
			for (int i = 0; i < lonCount; i++) {
				lons[i] = startLon + i * lonStep;
			}
		}
		return lons;
	}

	public void setLons(float[] lons) {
		this.lons = lons;
	}

	public float[] getU_datas() {
		return u_datas;
	}

	public void setU_datas(float[] u_datas) {
		this.u_datas = u_datas;
	}

	public float[] getV_datas() {
		return v_datas;
	}

	public void setV_datas(float[] v_datas) {
		this.v_datas = v_datas;
	}

	public String getU_userEleName() {
		return u_userEleName;
	}

	public void setU_userEleName(String u_eleName) {
		this.u_userEleName = u_eleName;
	}

	public String getV_userEleName() {
		return v_userEleName;
	}

	public void setV_userEleName(String v_eleName) {
		this.v_userEleName = v_eleName;
	}

	public float getuMissing() {
		return uMissing;
	}

	public void setuMissing(float uMissing) {
		this.uMissing = uMissing;
	}

	public float getvMissing() {
		return vMissing;
	}

	public void setvMissing(float vMissing) {
		this.vMissing = vMissing;
	}

	public void setByteSize(long byteSize) {
		this.byteSize = byteSize;
	}
	
	/**
	 * 得到字节数
	 * @return
	 */
	public long getByteSize() {
		if (byteSize == 0) {
			long size = 0;
			if (u_datas != null) {
				size = u_datas.length;
			}
			if (v_datas != null) {
				size = size + v_datas.length;
			}
			byteSize = size * 4;
		}
		return byteSize;
	}

}

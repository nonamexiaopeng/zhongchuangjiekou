package com.zhwy.zhongchuang.base;

/**
 * @Description:
 * @author 
 */
public class RetDataBlock {
	private static final long serialVersionUID = 232379938691720795L;

	/** 数据名称 */
	private String dataName;
	/** 数据内容 */
	private byte[] byteArray;
	/** 请求信息 */
	private RequestInfo requestInfo = null;
	
	public RetDataBlock() {
		dataName = "";
		byteArray = null;
	}

	public String getDataName() {
		return dataName;
	}

	public void setDataName(String dataName) {
		this.dataName = dataName;
	}

	public byte[] getByteArray() {
		return byteArray;
	}

	public void setByteArray(byte[] byteArray) {
		this.byteArray = byteArray;
	}
	
	public RequestInfo getRequestInfo() {
		if(requestInfo == null) {
			requestInfo = new RequestInfo();
			requestInfo.errorMessage = "Error,RequestInfo is null";
			requestInfo.errorCode = -10002;
		}
		return requestInfo;
	}

	public void setRequestInfo(RequestInfo requestInfo) {
		this.requestInfo = requestInfo;
	}
}

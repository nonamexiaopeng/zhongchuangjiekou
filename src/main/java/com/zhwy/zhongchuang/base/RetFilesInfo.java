package com.zhwy.zhongchuang.base;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @Description:
 * @author 
 */
public class RetFilesInfo implements Serializable{
	private static final long serialVersionUID = 3970981886354338971L;

	/** 文件索引信息列表 */
	private ArrayList<FileInfo> fileInfos = new ArrayList<FileInfo>();
	/** 请求信息 */
	private RequestInfo requestInfo = null;
	/** 文件索引信息数 */
	private int count = 0;

	public RetFilesInfo() {

	}
	
	public ArrayList<FileInfo> getFileInfos() {
		return fileInfos;
	}

	public void setFileInfos(ArrayList<FileInfo> fileInfos) {
		this.fileInfos = fileInfos;
	}

	public RequestInfo getRequestInfo() {
		return requestInfo;
	}

	public void setRequestInfo(RequestInfo requestInfo) {
		this.requestInfo = requestInfo;
	}
	
	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	/**
	 * 添加文件信息
	 * @param fileInfo 文件信息
	 */
	public void addData(FileInfo fileInfo) {
		if (fileInfo != null) {
			fileInfos.add(fileInfo);
		}
	}

	public void printData() {
		if ((fileInfos != null) && (fileInfos.size() > 0)) {
			for (int i = 0; i < fileInfos.size(); i++) {
				System.out.println("------------No." + (i+1));
				System.out.println(fileInfos.get(i).createTextContent());
			}
		}
	}
}

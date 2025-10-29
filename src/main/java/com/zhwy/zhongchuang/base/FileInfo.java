package com.zhwy.zhongchuang.base;

import com.zhwy.zhongchuang.helper.CommonHelper;
import org.dom4j.Element;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @Description:
 * @author 
 */
public class FileInfo implements Serializable{
	private static final long serialVersionUID = 19033976314513026L;
	/** 文件名 */
	public String fileName = "";
	/** 文件全路径 */
	public String savePath = "";
	/** 文件格式 */
	public String suffix = "";
	/** 文件大小 */
	public long size = 0;
	/** 文件下载url */
	public String fileUrl = "";
	public String imgBase64 = ""; //现在未用
	/** 其他文件索引(字段)信息，不包含上面已有信息 */
	private ArrayList<String> attributes = new ArrayList<String>();

	public FileInfo() {
		attributes = new ArrayList<String>();
	}

	/**
	 * 获取文件信息字符串
	 * @return
	 */
	public String getStringArray() {
		return fileName + "," + suffix + "," + size + "," + fileUrl + "," + imgBase64;
	}

	public String getFileName() {
		return fileName;
	}


	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getSavePath() {
		return savePath;
	}

	public void setSavePath(String savePath) {
		this.savePath = savePath;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public long getSize() {
		return size;
	}

	public void setSize(long size) {
		this.size = size;
	}

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getImgBase64() {
		return imgBase64;
	}

	public void setImgBase64(String imgBase64) {
		this.imgBase64 = imgBase64;
	}

	public void addAttribute(String attribute) {
		if (attribute == null) {
			attribute = "-";
		}
		attributes.add(attribute);
	}

	public ArrayList<String> getAttributes() {
		return attributes;
	}

	public void setAttributes(ArrayList<String> attributes) {
		this.attributes = attributes;
	}

	/**
	 * 创建txt格式内容,以空格分隔
	 * @return
	 */
	public String createTextContent() {
		String text = fileName + " " + suffix + " " + size + " " + fileUrl + " " + imgBase64;
		if (attributes != null) {
			for (int j = 0; j < attributes.size(); j++) {
				text = text + " " + attributes.get(j);
			}
		}
		return text + "\n";
	}

	/**
	 * 创建txt格式内容,以指定分隔符分隔
	 * @param splitStr 分隔符
	 * @return
	 */
	public String createTextContent(String splitStr) {
		String text = fileName + splitStr + suffix + splitStr + size + splitStr + fileUrl;
		if (attributes != null) {
			for (int j = 0; j < attributes.size(); j++) {
				text = text + splitStr + attributes.get(j);
			}
		}
		return text + "\n";
	}

	/**
	 * 创建xml格式内容
	 * @param columns 元素名
	 * @param indexes 元素值在属性中的位置(第5个元素开始)
	 * @param root 根节点
	 */
	public void createXmlContent(String[] columns, ArrayList<Integer> indexes, Element root) {
		Element element = root.addElement("R");
		element.addAttribute(columns[0], fileName);
		element.addAttribute(columns[1], suffix);
		element.addAttribute(columns[2], String.valueOf(size));
		element.addAttribute(columns[3], fileUrl);
		element.addAttribute("IMGBASE64", imgBase64);
		for (int j = 0; j < indexes.size(); j++) {
			element.addAttribute(columns[j + 4], attributes.get(indexes.get(j)));
		}
	}

	/**
	 * 创建json格式内容
	 * @param columns 元素名
	 * @param indexes 元素值在属性中的位置(第5个元素开始)
	 * @param buffer json格式内容字符缓存
	 */
	public void createJsonContent(String[] columns, ArrayList<Integer> indexes, StringBuffer buffer) {
		buffer.append("{\"" + columns[0] + "\":\"" + fileName + "\"," + "\"" + columns[1] + "\":\"" + suffix + "\","
				+ "\"" + columns[2] + "\":\"" + size + "\"," + "\"" + columns[3] + "\":\"" + fileUrl + "\","
				+ "\"IMGBASE64\":\"" + imgBase64 + "\",");
		for (int j = 0; j < indexes.size(); j++) {
			buffer.append("\"" + columns[j + 4] + "\":\"" + CommonHelper.getQueryData(attributes.get(indexes.get(j)))
					+ "\",");
		}
		buffer.deleteCharAt(buffer.length() - 1);
		buffer.append("},");
	}

	/**
	 * 创建html格式内容
	 * @param indexes 字段值的位置索引
	 * @param buffer 内容字符缓存
	 */
	public void createHtmlContent(ArrayList<Integer> indexes, StringBuffer buffer) {
		buffer.append("<tr>");
		buffer.append("<td>" + fileName + "</td>");
		buffer.append("<td>" + suffix + "</td>");
		buffer.append("<td>" + size + "</td>");
		buffer.append("<td>" + fileUrl + "</td>");
//		buffer.append("<td>" + imgBase64 + "</td>");
		for (int j = 0; j < indexes.size(); j++) {
			buffer.append("<td>" + attributes.get(indexes.get(j)) + "</td>");
		}
		buffer.append("</tr>");
	}

}

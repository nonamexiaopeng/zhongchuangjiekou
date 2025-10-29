package com.zhwy.zhongchuang.dataformat;

import com.zhwy.zhongchuang.base.*;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;

import java.util.ArrayList;
import java.util.List;


/**
 * 数据结构结果格式化为html字符串
 * 
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class HtmlWriterServiceImpl implements DataWriterService {
	/** 判断table头是否需要中文转换 */
	private boolean ifTransform;
	/** 中文列名 */
	private String chnColumms;

	public HtmlWriterServiceImpl(boolean ifTransform, String chnColumms, String units) {
		this.ifTransform = ifTransform;
		this.chnColumms = chnColumms;
	}
	
	/**
	 * 得到float最大保留4位的值，20150627 比如f=123.34 返回123.34 ，如果f=123.345656,返回123.3457
	 * 
	 * @param value 待转换的值 
	 * @return
	 */
	private float getfloatValue(float value) {
		int scale = 4; // 设置保留位数
		// 表示四舍五入，可以选择其他舍值方式，例如去尾，等等.
		int roundingMode = 4;
		java.math.BigDecimal bd = new java.math.BigDecimal((double) value);
		bd = bd.setScale(scale, roundingMode);
		value = bd.floatValue();
		return value;
	}

	/**
	 * 生成RetArray2D数据结构html格式字符串
	 * @param retArray2D 二维数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retArray2D.getRequestInfo();
		// 当为-1时，html显示表格头
		if (requestInfo.getErrorCode() < -1) {
			return SerializedStringException.getHtmlError(requestInfo); // 异常情况
		} else {
			generateHeader(columnNames, buffer, ifTransform);
			generateArray2DBody(retArray2D.getDatas(), buffer);
			generateEnd(buffer);
		}
		return buffer.toString();
	}

	/**
	 * 生成RetGridArray2D数据结构html格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
		// 封装返回数据
		StringBuilder buf = new StringBuilder("<table border='1'>");
		if (ret.getRequestInfo().getErrorCode() == 0) {
			// 输出表头
			List<float[]> datas = ret.getDatas();
			int columns = ret.getLonCount();
			int rows = ret.getLatCount();
			buf.append("<thead>");
			buf.append("<tr>");
			buf.append("<td>").append("纬度/经度").append("</td>");
			for (int i = 0; i < columns; i++) {
				buf.append("<td>").append(getfloatValue(ret.getStartLon() + i * ret.getLonStep())).append("</td>");
			}
			buf.append("</tr>");
			buf.append("</thead>");
			buf.append("<tbody>");
			for (int i = 0; i < rows; i++) {
				float[] colunms = datas.get(i);
				buf.append("<tr>");
				buf.append("<td>").append(getfloatValue(ret.getStartLat() + (i) * ret.getLatStep())).append("</td>");
				for (int j = 0, cloumn_size = colunms.length; j < cloumn_size; j++) {
					buf.append("<td>").append(colunms[j]).append("</td>");
				}
				buf.append("</tr>");
			}
			buf.append("</tbody>");
		}
		buf.append("</table>");
		return buf.toString();
	}

	/**
	 * 生成RetFilesInfo数据结构html格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retFiles.getRequestInfo();
		Object[] columAttrs = CommonHelper.getFileInfoHeader(columnNames);
		String columns = (String) columAttrs[0];
		ArrayList<Integer> indexes = (ArrayList<Integer>) columAttrs[1];
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getHtmlError(requestInfo); // 异常情况
		} else {
			generateHeader(columns, buffer, ifTransform);
			generateRetFileInfoBody(retFiles.getFileInfos(), indexes, buffer);
			generateEnd(buffer);
		}
		return buffer.toString();
	}

	// 
	/**
	 * 生成HTML标题
	 * @param columnNames
	 * @param buffer
	 * @param ifTransform
	 * @throws ApiException
	 */
	public void generateHeader(String columnNames, StringBuffer buffer, boolean ifTransform) throws ApiException {
		String[] columns = CommonHelper.getColumnNames(columnNames);
		String[] chnColums = null;
		if (ifTransform && chnColumms != null) {
			chnColums = CommonHelper.getColumnNames(chnColumms);
		} else {
			ifTransform = false;
		}
		buffer.append("<table border=\"1\"><thead><tr>");
		for (int i = 0; i < columns.length; i++) {
			if (ifTransform) {
				buffer.append("<td>" + chnColums[i] + "</td>");
			} else {
				buffer.append("<td>" + columns[i] + "</td>");
			}
		}
		buffer.append("</tr></thead>");
	}

	/**
	 * 根据RetArray2D生成HTML中的Body
	 * @param datas 二维数据
	 * @param buffer 字符串缓存
	 */
	public void generateArray2DBody(ArrayList<String[]> datas, StringBuffer buffer) {
		if (datas != null && datas.size() > 0) {
			buffer.append("<tbody>");
			for (int i = 0; i < datas.size(); i++) {
				buffer.append("<tr>");
				String[] row = datas.get(i);
				for (int j = 0; j < row.length; j++) {
					buffer.append("<td>" + row[j] + "</td>");
				}
				buffer.append("</tr>");
			}
			buffer.append("</tbody>");
		}
	}

	/**
	 * 根据RetFileInfo生成HTML中的Body
	 * @param datas 二维数据
	 * @param indexes 字段值的位置索引
	 * @param buffer
	 */
	public void generateRetFileInfoBody(ArrayList<FileInfo> datas, ArrayList<Integer> indexes, StringBuffer buffer) {
		if (datas != null && datas.size() > 0) {
			buffer.append("<tbody>");
			for (int i = 0; i < datas.size(); i++) {
				FileInfo fileInfo = datas.get(i);
				fileInfo.createHtmlContent(indexes, buffer);
			}
			buffer.append("</tbody>");
		}
	}

	/**
	 * 生成HTML尾
	 * @param buffer
	 */
	public void generateEnd(StringBuffer buffer) {
		buffer.append("</table>");
	}
	
	/**
	 * 生成RetGridScalar数据结构html格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException {
		// 封装返回数据
		StringBuilder buf = new StringBuilder("<table border='1'>");
		if (ret.getRequestInfo().getErrorCode() == 0) {
			// 输出表头
			float [] datas = ret.getDatas();
			int columns = ret.getLonCount();
			int rows = ret.getLatCount();
			buf.append("<thead>");
			buf.append("<tr>");
			buf.append("<td>").append("纬度/经度").append("</td>");
			for (int i = 0; i < columns; i++) {
				buf.append("<td>").append(getfloatValue(ret.getStartLon() + i * ret.getLonStep())).append("</td>");
			}
			buf.append("</tr>");
			buf.append("</thead>");
			buf.append("<tbody>");
			
			for (int i = 0; i < rows; i++) {
				int index = i * columns;
				buf.append("<tr>");
				buf.append("<td>").append(getfloatValue(ret.getStartLat() + (i) * ret.getLatStep())).append("</td>");
				for (int j = 0, cloumn_size = columns; j < cloumn_size; j++) {
					buf.append("<td>").append(datas[index+j]).append("</td>");
				}
				buf.append("</tr>");
			}
			
			buf.append("</tbody>");
		}
		buf.append("</table>");
		return buf.toString();
	}
}

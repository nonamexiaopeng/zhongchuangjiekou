package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.*;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;

import java.util.ArrayList;
import java.util.List;


/**
 * 数据结构结果格式化为text字符串
 * 
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class TextWriterServiceImpl implements DataWriterService {
	/** 分隔符 */
	String splitChr = " ";
	
	public TextWriterServiceImpl() {
		
	}

	public TextWriterServiceImpl(String splitStr) {
		splitChr = splitStr;
	}

	/**
	 * 生成RetArray2D数据结构TEXT格式字符串
	 * @param retArray2D 二维数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retArray2D.getRequestInfo();
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getTEXTError(requestInfo); // 异常情况
		} else {
			generateRetArray2DBody(retArray2D.getDatas(), columnNames, buffer);
			generateRetArray2DHeader(buffer, requestInfo);
		}
		return buffer.toString();
	}

	/**
	 * 生成RetGridArray2D数据结构TEXT格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
		// 封装返回数据
		StringBuilder buf = new StringBuilder("");
		buf.append("returnCode=").append("" + ret.getRequestInfo().getErrorCode() + "").append(splitChr);
		buf.append("returnMessage=").append("" + ret.getRequestInfo().getErrorMessage() + "").append(splitChr);
		buf.append("startLat=").append("" + ret.getStartLat() + "").append(splitChr);
		buf.append("startLon=").append("" + ret.getStartLon() + "").append(splitChr);
		buf.append("endLat=").append("" + ret.getEndLat() + "").append(splitChr);
		buf.append("endLon=").append("" + ret.getEndLon() + "").append(splitChr);
		// 交换latCount与lonCount
		buf.append("lonAixsCount=").append("" + ret.getLatCount() + "").append(splitChr);
		buf.append("latAixsCount=").append("" + ret.getLonCount() + "").append(splitChr);
		buf.append("latStep=").append("" + ret.getLatStep() + "").append(splitChr);
		buf.append("lonStep=").append("" + ret.getLonStep() + "").append(splitChr);
		buf.append("requestParams=").append("" + ret.getRequestInfo().getRequestParams() + "").append(splitChr);
		buf.append("requestTime=")
				.append("" + CommonHelper.timeStringFormat(ret.getRequestInfo().getRequestTime()) + "")
				.append(splitChr);
		buf.append("responseTime=")
				.append("" + CommonHelper.timeStringFormat(ret.getRequestInfo().getResponseTime()) + "")
				.append(splitChr);
		buf.append("takeTime=").append("" + CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()) + "")
				.append(splitChr);
		buf.append("\r\n");
		if (ret.getRequestInfo().getErrorCode() == 0) {
			List<float[]> datas = ret.getDatas();
			StringBuilder sb = new StringBuilder();
			for (int i = 0, row = datas.size(); i < row; i++) {
				float[] colunms = datas.get(i);
				for (int j = 0, col = colunms.length; j < col; j++) {
					if (j == (col - 1)) {
						sb.append(colunms[j]).append("\r\n");
					} else {
						sb.append(colunms[j]).append(splitChr);
					}
				}
			}
			buf.append(sb.toString());
		}
		return buf.toString();
	}

	/**
	 * 生成RetFilesInfo数据结构TEXT格式字符串
	 * @param retFiles 文件信息列表
	 * @param columnNames 列名字符串
	 */
	public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retFiles.getRequestInfo();
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getTEXTError(requestInfo); // 异常情况
		} else {
			generateRetFileBody(retFiles.getFileInfos(), columnNames, buffer);
			generateRetFileHeader(buffer, requestInfo);
		}
		return buffer.toString();
	}

	/**
	 * 根据RetArray2D生成返回TEXT数据的Header部分
	 * @param buffer 字符串缓存
	 * @param requestInfo 请求信息
	 * @throws ApiException
	 */
	private void generateRetArray2DHeader(StringBuffer buffer, RequestInfo requestInfo) {
		if (buffer != null) {
			requestInfo.setResponseTime(System.currentTimeMillis());
			buffer.insert(0,"returnCode=\"" + requestInfo.getErrorCode() + "\" returnMessage=\"" + requestInfo.getErrorMessage()
					+ "\" rowCount=\"" + requestInfo.getRowCount() + "\" colCount=\""
					+ requestInfo.getColCount() + "\" requestParams=\"" + requestInfo.getRequestParams()
					+ "\" requestTime=\"" + CommonHelper.timeStringFormat(requestInfo.getRequestTime())
					+ "\" responseTime=\"" + CommonHelper.timeStringFormat(requestInfo.getResponseTime())
					+ "\" takeTime=\"" + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\"\r\n");
		}
	}

	/**
	 * 根据RetFilesInfo生成返回TEXT数据的Header部分
	 * @param buffer 字符串缓存
	 * @param requestInfo 请求信息
	 * @throws ApiException
	 */
	private void generateRetFileHeader(StringBuffer buffer, RequestInfo requestInfo) {
		if (buffer != null) {
			requestInfo.setResponseTime(System.currentTimeMillis());
			buffer.insert(0,"returnCode=\"" + requestInfo.getErrorCode() + "\" returnMessage=\"" + requestInfo.getErrorMessage()
					+ "\" fileCount=\"" + requestInfo.getRowCount() + "\" colCount=\""
					+ requestInfo.getColCount() + "\" requestParams=\"" + requestInfo.getRequestParams()
					+ "\" requestTime=\"" + CommonHelper.timeStringFormat(requestInfo.getRequestTime())
					+ "\" responseTime=\"" + CommonHelper.timeStringFormat(requestInfo.getResponseTime())
					+ "\" takeTime=\"" + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\"\r\n");
		}
	}

	/**
	 * 根据RetArray2D生成返回TEXT数据的Body部分
	 * @param datas 二维数据
	 * @param columnNames 列名字符串
	 * @param buffer 字符串缓存
	 * @throws ApiException
	 */
	private void generateRetArray2DBody(ArrayList<String[]> datas, String columnNames, StringBuffer buffer)
			throws ApiException {
		if (datas != null && datas.size() > 0) {
			String[] columns = CommonHelper.getColumnNames(columnNames);
			for (int i = 0; i < columns.length; i++) {
				buffer.append(columns[i] + splitChr);
			}
			buffer.deleteCharAt(buffer.length() - 1);
			buffer.append("\r\n");
			for (int i = 0; i < datas.size(); i++) {
				String[] row = datas.get(i);
				for (int j = 0; j < row.length; j++) {
					buffer.append(CommonHelper.getQueryData(row[j]) + splitChr);
				}
				buffer.deleteCharAt(buffer.length() - 1);
				buffer.append("\r\n");
			}
		}
	}

	/**
	 * 根据RetFilesInfo生成返回TEXT数据的Body部分
	 * @param datas 文件信息数据
	 * @param columnNames 列名字符串
	 * @param buffer 字符串缓存
	 * @throws ApiException
	 */
	private void generateRetFileBody(ArrayList<FileInfo> datas, String columnNames, StringBuffer buffer)
			throws ApiException {
		if ((datas != null) && (datas.size() > 0)) {
			String[] columns = CommonHelper.getColumnNames(columnNames);
			for (int i = 0; i < columns.length; i++) {
				buffer.append(columns[i] + splitChr);
			}
			buffer.deleteCharAt(buffer.length() - 1);
			buffer.append("\r\n");
			for (int i = 0; i < datas.size(); i++) {
				FileInfo row = datas.get(i);
				buffer.append(row.createTextContent());
			}
		}
	}
	
	/**
	 * 生成RetGridScalar数据结构TEXT格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException {
		// 封装返回数据
		StringBuilder buf = new StringBuilder("");
		buf.append("returnCode=").append("" + ret.getRequestInfo().getErrorCode() + "").append(splitChr);
		buf.append("returnMessage=").append("" + ret.getRequestInfo().getErrorMessage() + "").append(splitChr);
		buf.append("startLat=").append("" + ret.getStartLat() + "").append(splitChr);
		buf.append("startLon=").append("" + ret.getStartLon() + "").append(splitChr);
		buf.append("endLat=").append("" + ret.getEndLat() + "").append(splitChr);
		buf.append("endLon=").append("" + ret.getEndLon() + "").append(splitChr);
		// 交换latCount与lonCount
		buf.append("lonAixsCount=").append("" + ret.getLatCount() + "").append(splitChr);
		buf.append("latAixsCount=").append("" + ret.getLonCount() + "").append(splitChr);
		buf.append("latStep=").append("" + ret.getLatStep() + "").append(splitChr);
		buf.append("lonStep=").append("" + ret.getLonStep() + "").append(splitChr);
		buf.append("requestParams=").append("" + ret.getRequestInfo().getRequestParams() + "").append(splitChr);
		buf.append("requestTime=")
				.append("" + CommonHelper.timeStringFormat(ret.getRequestInfo().getRequestTime()) + "")
				.append(splitChr);
		buf.append("responseTime=")
				.append("" + CommonHelper.timeStringFormat(ret.getRequestInfo().getResponseTime()) + "")
				.append(splitChr);
		buf.append("takeTime=").append("" + CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()) + "")
				.append(splitChr);
		if(ret.getTimes() != null) { //预报时效
			float [] validTime = ret.getTimes();
			buf.append("validTime=");
			for (int i = 0; i < validTime.length; i++) {
				if (i == validTime.length-1) {
					buf.append(String.valueOf(validTime[i]));
				} else {
					buf.append(String.valueOf(validTime[i])).append(",");
				}
			}
			buf.append(splitChr);
		}
		if(ret.getLevels() != null) { //层次
			float [] levels = ret.getLevels();
			buf.append("levels=");
			for (int i = 0; i < levels.length; i++) {
				if (i == levels.length-1) {
					buf.append(String.valueOf(levels[i]));
				} else {
					buf.append(String.valueOf(levels[i])).append(",");
				}
			}
			buf.append(splitChr);
		}
		if(ret.getShape() != null) {
			int [] shape = ret.getShape();
			buf.append("shape=");
			for (int i = 0; i < shape.length; i++) {
				if (i== shape.length-1) {
					buf.append(String.valueOf(shape[i]));
				} else {
					buf.append(String.valueOf(shape[i])).append(",");
				}
			}
			buf.append(splitChr);
		}
		buf.append("\r\n");
		if (ret.getRequestInfo().getErrorCode() == 0) {
			StringBuilder sb = new StringBuilder();
			float [] datas = ret.getDatas();
			int [] shape = ret.getShape();
			int rank = shape.length;
			if(2 == rank) {
				for (int i = 0; i < shape[0]; i++) {
					int index = i * shape[1];
					for(int j = 0; j < shape[1]; j++) {
						if (j == (shape[1] - 1)) {
							sb.append(datas[index + j]).append("\r\n");
						} else {
							sb.append(datas[index + j]).append(splitChr);
						}
					}
				}
			} else if(3 == rank) {
				//多个平面数据
				for (int m = 0; m < shape[0]; m++) {
					int offset1 = m * shape[1] * shape[2];
					//一个平面数据
					for(int i = 0; i < shape[1]; i++) {
						int index = offset1 + i * shape[2];
						//一行数据
						for (int j = 0; j < shape[2]; j++) {
							if (j == (shape[2] - 1)) {
								sb.append(datas[index + j]).append("\r\n");
							} else {
								sb.append(datas[index + j]).append(splitChr);
							}
						}
					}
				}
			} else if(4 == rank) {
				for (int n = 0; n < shape[0]; n++) {
					int offset1 = n * shape[1] * shape[2] * shape[3];
					//多个平面数据
					for (int m = 0; m < shape[1]; m++) {
						int offset2 = m * shape[2] * shape[3];
						//一个平面数据
						for(int i = 0; i < shape[2]; i++) {
							int index = offset1 + offset2 + i * shape[3];
							//一行数据
							for (int j = 0; j < shape[3]; j++) {
								if (j == (shape[3] - 1)) {
									sb.append(datas[index + j]).append("\r\n");
								} else {
									sb.append(datas[index + j]).append(splitChr);
								}
							}
						}
					}
				}
			}			

			buf.append(sb.toString());
		}
		return buf.toString();
	}
}

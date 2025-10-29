package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.*;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;

import java.util.ArrayList;
import java.util.List;


/**
 * 数据结构结果格式化为CSV字符串 数据第一行为字段描述 第二行开始为数据，数据之间用逗号分开
 * 
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class CsvWriterServiceImpl implements DataWriterService {
	/** 数据分隔符 */
	final static String splitStr = ",";

	/**
	 * RetArray2D数据结构格式化
	 * @param retArray2D 待格式化的二维数据结果
	 * @param columnNames 列名字符串，逗号分隔
	 */
	public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retArray2D.getRequestInfo();
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getTEXTError(requestInfo); // 异常时，输出格式
		} else {
			generateRetArray2DBody(retArray2D.getDatas(), columnNames, buffer);
		}
		return buffer.toString();
	}

	/**
	 * RetGridArray2D数据结构格式化
	 * @param ret 格点二维数据
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
		StringBuilder buf = new StringBuilder("");
		if (ret.getRequestInfo().getErrorCode() == 0) {
			List<float[]> datas = ret.getDatas();
			StringBuilder sb = new StringBuilder();
			for (int i = 0, row = datas.size(); i < row; i++) {
				float[] colunms = datas.get(i);
				for (int j = 0, cloumn = colunms.length; j < cloumn; j++) {
					if (j == (cloumn - 1)) {
						//sb.deleteCharAt(sb.length() - 1);
						sb.append(colunms[j]).append("\r\n");
					} else {
						sb.append(colunms[j]).append(splitStr);
					}
				}
			}
			buf.append(sb.toString());
		} else {
			return SerializedStringException.getTEXTError(ret.getRequestInfo()); // 异常时，输出字符
		}
		return buf.toString();
	}

	/**
	 * RetFilesInfo数据结构格式化
	 * @param retFiles 文件信息列表
	 * @param columnNames 列名字符串，逗号分隔
	 */
	public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
		StringBuffer buffer = new StringBuffer();
		RequestInfo requestInfo = retFiles.getRequestInfo();
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getTEXTError(requestInfo);
		} else {
			generateRetFileBody(retFiles.getFileInfos(), columnNames, buffer);
		}
		return buffer.toString();
	}

	/**
	 * 生成二维数据主体内容
	 * @param datas 二维数据
	 * @param columnNames 列名
	 * @param buffer 字符串缓存
	 * @throws ApiException
	 */
	private void generateRetArray2DBody(ArrayList<String[]> datas, String columnNames, StringBuffer buffer)
			throws ApiException {
		if (datas != null && datas.size() > 0) {
			String[] columns = CommonHelper.getColumnNames(columnNames);
			for (int i = 0; i < columns.length; i++) {
				buffer.append(columns[i] + splitStr);
			}
			buffer.deleteCharAt(buffer.length() - 1);
			buffer.append("\r\n");
			for (int i = 0; i < datas.size(); i++) {
				String[] row = datas.get(i);
				for (int j = 0; j < row.length; j++) {
					buffer.append(CommonHelper.getQueryData(row[j]) + splitStr);
				}
				buffer.deleteCharAt(buffer.length() - 1);
				buffer.append("\r\n");
			}
		}
	}

	/**
	 * 生成文件信息主体内容
	 * @param datas 文件信息
	 * @param columnNames 列名
	 * @param buffer
	 * @throws ApiException
	 */
	private void generateRetFileBody(ArrayList<FileInfo> datas, String columnNames, StringBuffer buffer)
			throws ApiException {
		if (datas != null && datas.size() > 0) {
			String[] columns = CommonHelper.getColumnNames(columnNames);
			for (int i = 0; i < columns.length; i++) {
				buffer.append(columns[i] + splitStr);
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
	 * RetGridScalar数据结构格式化
	 * @param ret 格点二维数据
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException {
		StringBuilder buf = new StringBuilder("");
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
							//sb.deleteCharAt(sb.length() - 1);
							sb.append(datas[index + j]).append("\r\n");
						} else {
							sb.append(datas[index + j]).append(splitStr);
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
								//sb.deleteCharAt(sb.length() - 1);
								sb.append(datas[index + j]).append("\r\n");
							} else {
								sb.append(datas[index + j]).append(splitStr);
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
									//sb.deleteCharAt(sb.length() - 1);
									sb.append(datas[index + j]).append("\r\n");
								} else {
									sb.append(datas[index + j]).append(splitStr);
								}
							}
						}
					}
				}
			}			

			buf.append(sb.toString());
		} else {
			return SerializedStringException.getTEXTError(ret.getRequestInfo()); // 异常时，输出字符
		}
		return buf.toString();
	}	
}

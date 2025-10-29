package com.zhwy.zhongchuang.dataformat;

import com.zhwy.zhongchuang.base.*;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;

import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;


/**
 * 数据结构结果格式化为xml字符串
 * 
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class XmlWriterServiceImpl implements DataWriterService {
	boolean ifCode2Chn = false; //是否转换为中文
	private String chnColumms; //中文列名字符串
	private String units; //单位字符串

	/**
	 * 构造函数
	 * @param ifcode2chn 是否转换为中文
	 * @param colummsChn 中文列名字符串
	 * @param units 单位字符串
	 */
	public XmlWriterServiceImpl(boolean ifcode2chn, String colummsChn, String units) {
		ifCode2Chn = ifcode2chn;
		chnColumms = colummsChn;
		this.units = units;
	}

	/**
	 * 生成RetArray2D数据结构XML格式字符串
	 * @param retArray2D 二维数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
		Document document = DocumentHelper.createDocument();
		Element root = document.addElement("DS");
		RequestInfo requestInfo = retArray2D.getRequestInfo();
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getXMLError(requestInfo); // 异常情况
		} else {
			generateRetArray2DBody(retArray2D.getDatas(), columnNames, root);
			generateRetArray2DHeader(columnNames, root, requestInfo);
		}
		return changXMLToString(document);
	}

	/**
	 * 生成RetGridArray2D数据结构XML格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
		// 封装返回数据
		Document document = DocumentHelper.createDocument(); // 创建文档
		Element ds = document.addElement("DS");
		ds.addAttribute("returnCode", String.valueOf(ret.getRequestInfo().getErrorCode()));
		ds.addAttribute("returnMessage", ret.getRequestInfo().getErrorMessage());
		ds.addAttribute("startLat", String.valueOf(ret.getStartLat()));
		ds.addAttribute("startLon", String.valueOf(ret.getStartLon()));
		ds.addAttribute("endLat", String.valueOf(ret.getEndLat()));
		ds.addAttribute("endLon", String.valueOf(ret.getEndLon()));
		ds.addAttribute("latCount", String.valueOf(ret.getLatCount()));
		ds.addAttribute("lonCount", String.valueOf(ret.getLonCount()));
		ds.addAttribute("latStep", String.valueOf(ret.getLatStep()));
		ds.addAttribute("lonStep", String.valueOf(ret.getLonStep()));
		ds.addAttribute("requestParams", ret.getRequestInfo().getRequestParams());
		ds.addAttribute("requestTime", String.valueOf(ret.getRequestInfo().getRequestTime()));
		ds.addAttribute("responseTime", String.valueOf(ret.getRequestInfo().getResponseTime()));
		ds.addAttribute("takeTime", CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()));
		if (this.ifCode2Chn) {
			ds.addAttribute("fieldNames", this.chnColumms);
			ds.addAttribute("fieldUnits", this.units);
		} else {
			ds.addAttribute("fieldNames", columnNames);
		}

		if (ret.getRequestInfo().getErrorCode() == 0) {
			List<float[]> datas = ret.getDatas();
			Element row = null;
			float[] colValue = null;
			for (int j = 0; j < datas.size(); j++) {
				colValue = datas.get(j);
				row = ds.addElement("R");
				row.addAttribute("lat", String.valueOf(ret.getStartLat() + j * ret.getLatStep()));
				StringBuffer buf = new StringBuffer();
				for (int i = 0, len = colValue.length; i < len; i++) {
					if (i != colValue.length - 1) {
						buf.append(String.valueOf(colValue[i]) + ",");
					} else {
						buf.append(String.valueOf(colValue[i]));
					}	
				}
				row.setText(buf.toString());
			}
		}
		return document.asXML();
	}

	/**
	 * 生成RetFilesInfo数据结构XML格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
		Document document = DocumentHelper.createDocument();
		Element root = document.addElement("DS");
		RequestInfo requestInfo = retFiles.getRequestInfo();
		Object[] columAttrs = CommonHelper.getFileInfoHeader(columnNames);
		String columns = (String) columAttrs[0];
		ArrayList<Integer> indexes = (ArrayList<Integer>) columAttrs[1];
		if (requestInfo.getErrorCode() != 0) {
			return SerializedStringException.getXMLError(requestInfo); // 异常情况
		} else {
			generateRetFileBody(retFiles.getFileInfos(), columns, indexes, root);
			generateRetFileHeader(columns, root, requestInfo);
		}
		return changXMLToString(document);
	}

	/**
	 * 根据RetArray2D生成返回XML数据的Header部分
	 * @param columnNames 列名字符串
	 * @param root xml根元素
	 * @param requestInfo 请求信息
	 * @throws ApiException
	 */
	private void generateRetArray2DHeader(String columnNames, Element root, RequestInfo requestInfo)
			throws ApiException {
		if (root != null) {
			String[] titleCN = new String[2];
			if (this.ifCode2Chn) {
				titleCN[0] = this.chnColumms;
				titleCN[1] = this.units;
			} else {
				titleCN[0] = columnNames;
				titleCN[1] = "-";
			}
			requestInfo.setResponseTime(System.currentTimeMillis());
			root.addAttribute("returnCode", String.valueOf(requestInfo.getErrorCode()))
					.addAttribute("returnMessage", requestInfo.getErrorMessage())
					.addAttribute("rowCount", String.valueOf(requestInfo.getRowCount()))
					.addAttribute("colCount", String.valueOf(requestInfo.getColCount()))
					.addAttribute("requestParams", requestInfo.getRequestParams())
					.addAttribute("requestTime", CommonHelper.timeStringFormat(requestInfo.getRequestTime()))
					.addAttribute("responseTime", CommonHelper.timeStringFormat(requestInfo.getResponseTime()))
					.addAttribute("takeTime", CommonHelper.getTakeTime(requestInfo.getTakeTime()))
					.addAttribute("fieldNames", titleCN[0]).addAttribute("fieldUnits", titleCN[1]);
		}
	}

	/**
	 * 根据RetFilesInfo生成返回XML数据的Header部分
	 * @param columnNames 列名字符串
	 * @param root xml根元素
	 * @param requestInfo 请求信息
	 * @throws ApiException
	 */
	private void generateRetFileHeader(String columnNames, Element root, RequestInfo requestInfo) throws ApiException {
		if (root != null) {
			String[] titleCN = new String[2];
			if (this.ifCode2Chn) {
				titleCN[0] = this.chnColumms;
				titleCN[1] = this.units;
			} else {
				titleCN[0] = columnNames;
				titleCN[1] = "-";
			}
			requestInfo.setResponseTime(System.currentTimeMillis());
			root.addAttribute("returnCode", String.valueOf(requestInfo.getErrorCode()))
					.addAttribute("returnMessage", requestInfo.getErrorMessage())
					.addAttribute("fileCount", String.valueOf(requestInfo.getRowCount()))
					.addAttribute("colCount", String.valueOf(requestInfo.getColCount()))
					.addAttribute("requestParams", requestInfo.getRequestParams())
					.addAttribute("requestTime", CommonHelper.timeStringFormat(requestInfo.getRequestTime()))
					.addAttribute("responseTime", CommonHelper.timeStringFormat(requestInfo.getResponseTime()))
					.addAttribute("takeTime", CommonHelper.getTakeTime(requestInfo.getTakeTime()))
					.addAttribute("fieldNames", titleCN[0]).addAttribute("fieldUnits", titleCN[1]);
		}
	}

	/**
	 * 根据RetArray2D生成返回XML数据的Body部分
	 * @param datas 二维数据
	 * @param columnNames 列名字符串
	 * @param root xml根元素
	 * @throws ApiException
	 */
	private void generateRetArray2DBody(ArrayList<String[]> datas, String columnNames, Element root)
			throws ApiException {
		if (datas != null && datas.size() > 0) {
			String[] columns = CommonHelper.getColumnNames(columnNames);
			for (int i = 0; i < datas.size(); i++) {
				String[] row = datas.get(i);
				Element element = root.addElement("R");
				for (int j = 0; j < row.length; j++) {
					element.addAttribute(columns[j], CommonHelper.getQueryData(row[j]));
				}
			}
		}
	}

	/**
	 * 根据RetFilesInfo生成返回XML数据的Body部分
	 * @param datas 二维数据
	 * @param columnNames 列名字符串
	 * @param root xml根元素
	 * @throws ApiException
	 */
	private void generateRetFileBody(ArrayList<FileInfo> datas, String colomunNames, ArrayList<Integer> indexes,
									 Element root) throws ApiException {
		if (datas != null && datas.size() > 0) {
			String[] columns = colomunNames.split(",");
			for (int i = 0; i < datas.size(); i++) {
				FileInfo row = datas.get(i);
				row.createXmlContent(columns, indexes, root);
			}
		}
	}

	/**
	 * 转换xml对象为字符串
	 * @param doc xml文档对象
	 * @return
	 * @throws ApiException
	 */
	private String changXMLToString(Document doc) throws ApiException {
		org.dom4j.io.XMLWriter xmlWriter = null;
		StringWriter out = new StringWriter(1024);
		OutputFormat format = OutputFormat.createPrettyPrint();
		// 取消头部信息空行
		format.setNewLineAfterDeclaration(false);
		format.setEncoding("UTF-8");
		xmlWriter = new org.dom4j.io.XMLWriter(out, format);
		try {
			xmlWriter.write(doc);
		} catch (IOException e) {
			throw new ApiException(ErrorMessageDef.err_service_exception, "cannot chang xml to String");
		}
		return out.toString();
	}
	
	/**
	 * 生成RetGridScalar数据结构XML格式字符串
	 * @param ret 格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException {
		// 封装返回数据
		Document document = DocumentHelper.createDocument(); // 创建文档
		Element ds = document.addElement("DS");
		ds.addAttribute("returnCode", String.valueOf(ret.getRequestInfo().getErrorCode()));
		ds.addAttribute("returnMessage", ret.getRequestInfo().getErrorMessage());
		ds.addAttribute("startLat", String.valueOf(ret.getStartLat()));
		ds.addAttribute("startLon", String.valueOf(ret.getStartLon()));
		ds.addAttribute("endLat", String.valueOf(ret.getEndLat()));
		ds.addAttribute("endLon", String.valueOf(ret.getEndLon()));
		ds.addAttribute("latCount", String.valueOf(ret.getLatCount()));
		ds.addAttribute("lonCount", String.valueOf(ret.getLonCount()));
		ds.addAttribute("latStep", String.valueOf(ret.getLatStep()));
		ds.addAttribute("lonStep", String.valueOf(ret.getLonStep()));
		ds.addAttribute("requestParams", ret.getRequestInfo().getRequestParams());
		ds.addAttribute("requestTime", String.valueOf(ret.getRequestInfo().getRequestTime()));
		ds.addAttribute("responseTime", String.valueOf(ret.getRequestInfo().getResponseTime()));
		ds.addAttribute("takeTime", CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()));
		if (this.ifCode2Chn) {
			ds.addAttribute("fieldNames", this.chnColumms);
			ds.addAttribute("fieldUnits", this.units);
		} else {
			ds.addAttribute("fieldNames", columnNames);
		}
		if(ret.getTimes() != null) { //预报时效
			String validTimeStr = "";
			float [] validTime = ret.getTimes();
			for (int i = 0; i < validTime.length; i++) {
				if (i == validTime.length-1) {
					validTimeStr += String.valueOf(validTime[i]);
				} else {
					validTimeStr += String.valueOf(validTime[i]) + ",";
				}
			}
			ds.addAttribute("validTime", validTimeStr);
		}
		if(ret.getLevels() != null) { //层次
			String levelStr = "";
			float [] levels = ret.getLevels();
			for (int i = 0; i < levels.length; i++) {
				if (i == levels.length-1) {
					levelStr += String.valueOf(levels[i]);
				} else {
					levelStr += String.valueOf(levels[i]) + ",";
				}
			}
			ds.addAttribute("levels", levelStr);
		}
		if(ret.getShape() != null) {
			String shapeStr = "";
			int [] shape = ret.getShape();
			for (int i = 0; i < shape.length; i++) {
				if (i== shape.length-1) {
					shapeStr += String.valueOf(shape[i]);
				} else {
					shapeStr += String.valueOf(shape[i]) + ",";
				}
			}
			ds.addAttribute("shape", shapeStr);
		}

		if (ret.getRequestInfo().getErrorCode() == 0) {
			float [] datas = ret.getDatas();
			Element row = null;
			int [] shape = ret.getShape();
			int rank = shape.length;
			float [] lats = ret.getLats();
			if(2 == rank) {
				for (int i = 0; i < shape[0]; i++) {
					row = ds.addElement("R");
					row.addAttribute("lat", String.valueOf(lats[i]));
					StringBuffer sb = new StringBuffer();
					int index = i * shape[1];
					for(int j = 0; j < shape[1]; j++) {
						if (j == (shape[1] - 1)) {
							sb.append(datas[index + j]);
						} else {
							sb.append(datas[index + j] + ",");
						}
					}
					row.setText(sb.toString());
				}
			} else if(3 == rank) {
				String attrName = "level";
				float [] attrVals = null;
				if(ret.getLevels() != null) {
					attrName = "level";
					attrVals = ret.getLevels();
				}
				if (ret.getTimes() != null) {
					attrName = "validTime";
					attrVals = ret.getTimes();
				}
				//多个平面数据
				for (int m = 0; m < shape[0]; m++) {
					int offset1 = m * shape[1] * shape[2];
					//一个平面数据
					for(int i = 0; i < shape[1]; i++) {
						int index = offset1 + i * shape[2];
						row = ds.addElement("R");
						row.addAttribute(attrName, String.valueOf(attrVals[m]));
						row.addAttribute("lat", String.valueOf(lats[i]));
						StringBuffer sb = new StringBuffer();
						//一行数据
						for (int j = 0; j < shape[2]; j++) {
							if (j == (shape[2] - 1)) {
								sb.append(datas[index + j]);
							} else {
								sb.append(datas[index + j] + ",");
							}
						}
						row.setText(sb.toString());
					}
				}
			} else if(4 == rank) {
				float [] timeAttrVals = ret.getTimes();
				float [] levelattrVals = ret.getLevels();
				for (int n = 0; n < shape[0]; n++) {
					int offset1 = n * shape[1] * shape[2] * shape[3];
					//多个平面数据
					for (int m = 0; m < shape[1]; m++) {
						int offset2 = m * shape[2] * shape[3];
						//一个平面数据
						for(int i = 0; i < shape[2]; i++) {
							int index = offset1 + offset2 + i * shape[3];
							row = ds.addElement("R");
							row.addAttribute("validTime", String.valueOf(timeAttrVals[n]));
							row.addAttribute("level", String.valueOf(levelattrVals[m]));
							row.addAttribute("lat", String.valueOf(lats[i]));
							StringBuffer sb = new StringBuffer();
							//一行数据
							for (int j = 0; j < shape[3]; j++) {
								if (j == (shape[3] - 1)) {
									sb.append(datas[index + j]);
								} else {
									sb.append(datas[index + j] + ",");
								}
							}
							row.setText(sb.toString());
						}
					}
				}
			}
		}
		return document.asXML();
	}
}

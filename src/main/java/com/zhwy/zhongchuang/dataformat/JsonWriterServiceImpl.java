package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.*;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;
import com.zhwy.zhongchuang.util.DataBaseColsEnum;

import java.util.ArrayList;
import java.util.List;


/**
 * 数据结构结果格式化为Json字符串
 *
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class JsonWriterServiceImpl implements DataWriterService {
    boolean ifCode2Chn = false; //是否转换为中文
    private String chnColumms; //中文列名字符串
    private String units; //单位字符串

    /**
     * @param ifcode2chn
     * @param colummsChn
     * @param units
     */
    public JsonWriterServiceImpl(boolean ifcode2chn, String colummsChn, String units) {
        ifCode2Chn = ifcode2chn;
        chnColumms = colummsChn;
        this.units = units;
    }

    /**
     * 生成RetArray2D数据结构json格式字符串
     *
     * @param retArray2D  二维数据结果
     * @param columnNames 列名字符串
     */
    public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
        StringBuffer buffer = new StringBuffer();
        RequestInfo requestInfo = retArray2D.getRequestInfo();
        if (requestInfo.getErrorCode() != 0) {
            return SerializedStringException.getJSONError(requestInfo); // 异常情况
        } else {
            generateRetArray2DBody(retArray2D.getDatas(), columnNames, buffer);
            generateEnd(buffer);
            generateRetArray2DHeader(columnNames, buffer, requestInfo);
        }
        return buffer.toString();
    }

    /**
     * 生成RetGridArray2D数据结构json格式字符串
     *
     * @param ret         二维格点数据结果
     * @param columnNames 列名字符串
     */
    public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
        // 封装返回数据
        String[] titleCN = new String[2];
        if (ifCode2Chn) {
            titleCN[0] = chnColumms;
            titleCN[1] = units;
        } else {
            titleCN[0] = columnNames;
            titleCN[1] = "-";
        }
        StringBuilder buf = new StringBuilder("{");
        buf.append("\"returnCode\":").append("\"" + ret.getRequestInfo().getErrorCode() + "\"").append(",");
        buf.append("\"returnMessage\":").append("\"" + ret.getRequestInfo().getErrorMessage() + "\"").append(",");
        buf.append("\"startLat\":").append("" + ret.getStartLat() + "").append(",");
        buf.append("\"startLon\":").append("" + ret.getStartLon() + "").append(",");
        buf.append("\"endLat\":").append("" + ret.getEndLat() + "").append(",");
        buf.append("\"endLon\":").append("" + ret.getEndLon() + "").append(",");
        buf.append("\"latCount\":").append("" + ret.getLatCount() + "").append(",");
        buf.append("\"lonCount\":").append("" + ret.getLonCount() + "").append(",");
        buf.append("\"latStep\":").append("" + ret.getLatStep() + "").append(",");
        buf.append("\"lonStep\":").append("" + ret.getLonStep() + "").append(",");
        buf.append("\"requestParams\":").append("\"" + ret.getRequestInfo().getRequestParams() + "\"").append(",");
        buf.append("\"requestTime\":").append("\"" + CommonHelper.timeStringFormat(ret.getRequestInfo().getRequestTime()) + "\"").append(",");
        buf.append("\"responseTime\":")
                .append("\"" + CommonHelper.timeStringFormat(ret.getRequestInfo().getResponseTime()) + "\"").append(",");
        buf.append("\"takeTime\":").append("\"" + CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()) + "\"").append(",");
        buf.append("\"fieldNames\":").append("\"" + titleCN[0] + "\"").append(",");
        buf.append("\"fieldUnits\":").append("\"" + titleCN[1] + "\"").append(",");
        buf.append("\"DS\":").append("[");
        if (ret.getRequestInfo().getErrorCode() == 0) {
            List<float[]> datas = ret.getDatas();
            for (int i = 0, row = datas.size(); i < row; i++) {
                float[] colunms = datas.get(i);
                buf.append("[");
                for (int j = 0, cloumn = colunms.length; j < cloumn; j++) {
                    if (j == (cloumn - 1)) {
                        buf.append(colunms[j]);
                    } else {
                        buf.append(colunms[j]).append(",");
                    }
                }
                if (i == (row - 1)) {// 最后一行
                    buf.append("]");
                } else {
                    buf.append("],");
                }
            }
        }
        buf.append("]");
        buf.append("}");
        return buf.toString();
    }

    /**
     * 生成RetFilesInfo数据结构json格式字符串
     *
     * @param retFiles    文件信息数据结果
     * @param columnNames 列名字符串
     */
    public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
        StringBuffer buffer = new StringBuffer();
        RequestInfo requestInfo = retFiles.getRequestInfo();
        Object[] columAttrs = CommonHelper.getFileInfoHeader(columnNames);
        String columns = (String) columAttrs[0];
        ArrayList<Integer> indexes = (ArrayList<Integer>) columAttrs[1];
        if (requestInfo.getErrorCode() != 0) {
            return SerializedStringException.getJSONError(requestInfo); // 异常情况
        } else {
            generateRetFileBody(retFiles.getFileInfos(), columns, indexes, buffer);
            generateEnd(buffer);
            generateRetFileHeader(columns, buffer, requestInfo);
        }
        return buffer.toString();
    }

    /**
     * 根据RetArray2D生成返回JSON数据的Header部分
     *
     * @param columnNames 列名字符串
     * @param buffer      字符串缓存
     * @param requestInfo 请求信息
     * @throws ApiException
     */
    protected void generateRetArray2DHeader(String columnNames, StringBuffer buffer, RequestInfo requestInfo)
            throws ApiException {
        if (buffer != null) {
            String[] titleCN = new String[2];
            if (this.ifCode2Chn) {
                titleCN[0] = chnColumms;
                titleCN[1] = units;
            } else {
                titleCN[0] = columnNames;
                titleCN[1] = "null";
            }
            StringBuilder stringBuilder = new StringBuilder();
            String[] split = columnNames.split(",");
            for (String str : split) {
                DataBaseColsEnum dataBaseColsEnum = DataBaseColsEnum.valueOf(str);
                if (null != dataBaseColsEnum) {
                    String paramsName = dataBaseColsEnum.getParamsName();
                    stringBuilder.append(paramsName + ",");
                }
            }
            stringBuilder = stringBuilder.deleteCharAt(stringBuilder.lastIndexOf(","));
            requestInfo.setResponseTime(System.currentTimeMillis());
            buffer.insert(0, "{\"returnCode\":\"" + requestInfo.getErrorCode() + "\",\"returnMessage\":\""
                    + requestInfo.getErrorMessage() + "\",\"rowCount\":\"" + requestInfo.getRowCount()
                    + "\",\"colCount\":\"" + requestInfo.getColCount() + "\",\"requestParams\":\""
                    + requestInfo.getRequestParams() + "\",\"requestTime\":\""
                    + CommonHelper.timeStringFormat(requestInfo.getRequestTime()) + "\",\"responseTime\":\""
                    + CommonHelper.timeStringFormat(requestInfo.getResponseTime()) + "\",\"takeTime\":\""
                    + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\",\"fieldNames\":\"" + stringBuilder
                    + "\",\"fieldUnits\":\"" + titleCN[1] + "\",");
        }
    }

    /**
     * 根据RetFilesInfo生成返回JSON数据的Header部分
     *
     * @param columnNames 列名字符串
     * @param buffer      字符串缓存
     * @param requestInfo 请求信息
     * @throws ApiException
     */
    protected void generateRetFileHeader(String columnNames, StringBuffer buffer, RequestInfo requestInfo)
            throws ApiException {
        if (buffer != null) {
            String[] titleCN = new String[2];
            if (this.ifCode2Chn) {
                titleCN[0] = this.chnColumms;
                titleCN[1] = this.units;
            } else {
                titleCN[0] = columnNames;
                titleCN[1] = "-";
            }
            requestInfo.setResponseTime(System.currentTimeMillis());
            buffer.insert(0, "{\"returnCode\":\"" + requestInfo.getErrorCode() + "\",\"returnMessage\":\""
                    + requestInfo.getErrorMessage() + "\",\"fileCount\":\""
                    + requestInfo.getRowCount() + "\",\"colCount\":\"" + requestInfo.getColCount()
                    + "\",\"requestParams\":\"" + requestInfo.getRequestParams() + "\",\"requestTime\":\""
                    + CommonHelper.timeStringFormat(requestInfo.getRequestTime()) + "\",\"responseTime\":\""
                    + CommonHelper.timeStringFormat(requestInfo.getResponseTime()) + "\",\"takeTime\":\""
                    + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\",\"fieldNames\":\"" + titleCN[0]
                    + "\",\"fieldUnits\":\"" + titleCN[1] + "\",");
            /*
             * + requestInfo.getRowCount() + "\",colCount=\"" +
             * requestInfo.getColCount() + "\",requestParams=\"" +
             * requestInfo.getRequestParams() + "\",requestTime=\"" +
             * CommonHelper.timeStringFormat(requestInfo .getRequestTime()) +
             * "\",responseTime=\"" + CommonHelper.timeStringFormat(requestInfo
             * .getResponseTime()) + "\",takeTime=\"" +
             * CommonHelper.getTakeTime(requestInfo .getTakeTime()) +
             * "\",\"fieldNames\":\"" + titleCN[0] + "\",\"fieldUnits\":\"" +
             * titleCN[1] + "\",");
             */
        }

    }

    /**
     * 根据RetArray2D生成返回JSON数据的Body部分
     *
     * @param datas       二维数据
     * @param columnNames 列名字符串
     * @param buffer      字符串缓存
     * @throws ApiException
     */
    protected void generateRetArray2DBody(ArrayList<String[]> datas, String columnNames, StringBuffer buffer)
            throws ApiException {
        String[] columns = CommonHelper.getColumnNames(columnNames);
        if (datas != null && datas.size() > 0) {
            buffer.append("\"DS\":[");
            for (int i = 0; i < datas.size(); i++) {
                buffer.append("{");
                String[] row = datas.get(i);
                for (int j = 0; j < row.length; j++) {
                    buffer.append("\"" + columns[j] + "\":\"" + CommonHelper.getQueryData(row[j]) + "\",");
                }
                buffer.deleteCharAt(buffer.length() - 1);
                buffer.append("},");
            }
            buffer.deleteCharAt(buffer.length() - 1);
            buffer.append("]");
        } else {
            buffer.append("\"DS\":[]");
        }
    }

    /**
     * 根据RetFilesInfo生成返回JSON数据的Body部分
     *
     * @param datas       文件信息数据
     * @param columnNames 列名字符串
     * @param indexes     字段值位置索引
     * @param buffer      字符串缓存
     * @throws ApiException
     */
    protected void generateRetFileBody(ArrayList<FileInfo> datas, String columnNames, ArrayList<Integer> indexes,
                                       StringBuffer buffer) throws ApiException {
        if (datas != null && datas.size() > 0) {
            String[] columns = CommonHelper.getColumnNames(columnNames);
            buffer.append("\"DS\":[");
            for (int i = 0; i < datas.size(); i++) {
                FileInfo row = datas.get(i);
                row.createJsonContent(columns, indexes, buffer);
            }
            buffer.deleteCharAt(buffer.length() - 1);
            buffer.append("]");
        } else {
            buffer.append("\"DS\":[]");
        }
    }

    /**
     * 生成所有数据格式返回的结尾部分
     */
    protected void generateEnd(StringBuffer buffer) {
        buffer.append("}");
    }

    /**
     * 生成RetGridScalar数据结构json格式字符串
     *
     * @param ret         多维格点数据结果
     * @param columnNames 列名字符串
     */
    public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException {
        // 封装返回数据
        String[] titleCN = new String[2];
        if (ifCode2Chn) {
            titleCN[0] = chnColumms;
            titleCN[1] = units;
        } else {
            titleCN[0] = columnNames;
            titleCN[1] = "-";
        }
        StringBuilder buf = new StringBuilder("{");
        buf.append("\"returnCode\":").append("\"" + ret.getRequestInfo().getErrorCode() + "\"").append(",");
        buf.append("\"returnMessage\":").append("\"" + ret.getRequestInfo().getErrorMessage() + "\"").append(",");
        buf.append("\"startLat\":").append("" + ret.getStartLat() + "").append(",");
        buf.append("\"startLon\":").append("" + ret.getStartLon() + "").append(",");
        buf.append("\"endLat\":").append("" + ret.getEndLat() + "").append(",");
        buf.append("\"endLon\":").append("" + ret.getEndLon() + "").append(",");
        buf.append("\"latCount\":").append("" + ret.getLatCount() + "").append(",");
        buf.append("\"lonCount\":").append("" + ret.getLonCount() + "").append(",");
        buf.append("\"latStep\":").append("" + ret.getLatStep() + "").append(",");
        buf.append("\"lonStep\":").append("" + ret.getLonStep() + "").append(",");
        buf.append("\"requestParams\":").append("\"" + ret.getRequestInfo().getRequestParams() + "\"").append(",");
        buf.append("\"requestTime\":").append("\"" + CommonHelper.timeStringFormat(ret.getRequestInfo().getRequestTime()) + "\"").append(",");
        buf.append("\"responseTime\":")
                .append("\"" + CommonHelper.timeStringFormat(ret.getRequestInfo().getResponseTime()) + "\"").append(",");
        buf.append("\"takeTime\":").append("\"" + CommonHelper.getTakeTime(ret.getRequestInfo().getTakeTime()) + "\"").append(",");
        buf.append("\"fieldNames\":").append("\"" + titleCN[0] + "\"").append(",");
        buf.append("\"fieldUnits\":").append("\"" + titleCN[1] + "\"").append(",");
        if (ret.getTimes() != null) { //预报时效
            float[] validTime = ret.getTimes();
            buf.append("\"validTime\":\"");
            for (int i = 0; i < validTime.length; i++) {
                if (i == validTime.length - 1) {
                    buf.append(String.valueOf(validTime[i]));
                } else {
                    buf.append(String.valueOf(validTime[i])).append(",");
                }
            }
            buf.append("\",");
        }
        if (ret.getLevels() != null) { //层次
            float[] levels = ret.getLevels();
            buf.append("\"levels\":\"");
            for (int i = 0; i < levels.length; i++) {
                if (i == levels.length - 1) {
                    buf.append(String.valueOf(levels[i]));
                } else {
                    buf.append(String.valueOf(levels[i])).append(",");
                }
            }
            buf.append("\",");
        }
        if (ret.getShape() != null) {
            int[] shape = ret.getShape();
            buf.append("\"shape\":\"");
            for (int i = 0; i < shape.length; i++) {
                if (i == shape.length - 1) {
                    buf.append(String.valueOf(shape[i]));
                } else {
                    buf.append(String.valueOf(shape[i])).append(",");
                }
            }
            buf.append("\",");
        }
        buf.append("\"DS\":").append("[");
        if (ret.getRequestInfo().getErrorCode() == 0) {
            float[] datas = ret.getDatas();
            int[] shape = ret.getShape();
            int rank = shape.length;
            if (2 == rank) {
                for (int i = 0; i < shape[0]; i++) {
                    buf.append("[");
                    int index = i * shape[1];
                    for (int j = 0; j < shape[1]; j++) {
                        if (j == (shape[1] - 1)) {
                            buf.append(datas[index + j]);
                        } else {
                            buf.append(datas[index + j]).append(",");
                        }
                    }
                    buf.append("],");
                }
                if (buf.length() > 0) {
                    buf.deleteCharAt(buf.length() - 1);
                }
            } else if (3 == rank) {
                //多个平面数据
                for (int m = 0; m < shape[0]; m++) {
                    int offset1 = m * shape[1] * shape[2];
                    //一个平面数据
                    for (int i = 0; i < shape[1]; i++) {
                        buf.append("[");
                        int index = offset1 + i * shape[2];
                        //一行数据
                        for (int j = 0; j < shape[2]; j++) {
                            if (j == (shape[2] - 1)) {
                                buf.append(datas[index + j]);
                            } else {
                                buf.append(datas[index + j]).append(",");
                            }
                        }
                        buf.append("],");
                    }
                }
                if (buf.length() > 0) {
                    buf.deleteCharAt(buf.length() - 1);
                }
            } else if (4 == rank) {
                for (int n = 0; n < shape[0]; n++) {
                    int offset1 = n * shape[1] * shape[2] * shape[3];
                    //多个平面数据
                    for (int m = 0; m < shape[1]; m++) {
                        int offset2 = m * shape[2] * shape[3];
                        //一个平面数据
                        for (int i = 0; i < shape[2]; i++) {
                            buf.append("[");
                            int index = offset1 + offset2 + i * shape[3];
                            //一行数据
                            for (int j = 0; j < shape[3]; j++) {
                                if (j == (shape[3] - 1)) {
                                    buf.append(datas[index + j]);
                                } else {
                                    buf.append(datas[index + j]).append(",");
                                }
                            }
                            buf.append("],");
                        }
                    }
                }
                if (buf.length() > 0) {
                    buf.deleteCharAt(buf.length() - 1);
                }
            }
        }
        buf.append("]");
        buf.append("}");
        return buf.toString();
    }
}

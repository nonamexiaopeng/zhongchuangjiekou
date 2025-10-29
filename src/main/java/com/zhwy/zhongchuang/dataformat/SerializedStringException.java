package com.zhwy.zhongchuang.dataformat;

import com.zhwy.zhongchuang.base.RequestInfo;
import com.zhwy.zhongchuang.helper.CommonHelper;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;

import java.io.IOException;
import java.io.StringWriter;

public class SerializedStringException {


    /**
     * 获取错误信息字符串
     * @param requestInfo 请求信息
     * @param dataFormat 异常信息输出格式
     * @return
     */
    public static String getStrError(RequestInfo requestInfo, String dataFormat) {
        if (dataFormat.equalsIgnoreCase("html")) {
            return getHtmlError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("json")) {
            return getJSONError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("text") || dataFormat.equalsIgnoreCase("spacetext") ||dataFormat.equalsIgnoreCase("commatext")) {
            return getTEXTError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("music")) {
            return getTEXTError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("csv")) {
            return getTEXTError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("xml")) {
            return getXMLError(requestInfo);
        }
        if (dataFormat.equalsIgnoreCase("jsonp")) {
            return getJSONPError(requestInfo);
        }
        if ("kml-l".equalsIgnoreCase(dataFormat)) {// 点
            return getXMLError(requestInfo);
        }
        if ("kml-p".equalsIgnoreCase(dataFormat)) {// 线
            return getXMLError(requestInfo);
        }
        if ("kml-s".equalsIgnoreCase(dataFormat)) {// 面
            return getXMLError(requestInfo);
        }
        if ("img-l".equalsIgnoreCase(dataFormat)) {// 点
            return getXMLError(requestInfo);
        }
        if ("img-p".equalsIgnoreCase(dataFormat)) {// 线
            return getXMLError(requestInfo);
        }
        if ("img-s".equalsIgnoreCase(dataFormat)) {// 面
            return getXMLError(requestInfo);
        }
        return "no dataformat type:" + dataFormat;
    }

    /**
     * 获取Json格式错误信息字符串
     * @param requestInfo 请求信息
     * @return
     */
    public static String getJSONError(RequestInfo requestInfo) {
        StringBuffer sb = new StringBuffer();
        sb.append("{\"returnCode\":\"" + requestInfo.getErrorCode() + "\",\"returnMessage\":\""
                + requestInfo.getErrorMessage() + "\",\"rowCount\":\"" + requestInfo.getRowCount()
                + "\",\"colCount\":\"" + requestInfo.getColCount() + "\",\"requestParams\":\""
                + requestInfo.getRequestParams() + "\",\"requestTime\":\""
                + CommonHelper.timeStringFormat(requestInfo.getRequestTime()) + "\",\"responseTime\":\""
                + CommonHelper.timeStringFormat(requestInfo.getResponseTime()) + "\",\"takeTime\":\""
                + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\"}");
        return sb.toString();
    }

    /**
     * 获取Jsonp格式错误信息字符串
     * @param requestInfo 请求信息
     * @return
     */
    public static String getJSONPError(RequestInfo requestInfo) {
        return requestInfo.getCallbackName() + "(" + getJSONError(requestInfo) + ")";
    }

    /**
     * 获取TEXT格式错误信息字符串
     * @param requestInfo 请求信息
     * @return
     */
    public static String getTEXTError(RequestInfo requestInfo) {
        StringBuffer sb = new StringBuffer();
        sb.append("returnCode=\"" + requestInfo.getErrorCode() + "\" returnMessage=\"" + requestInfo.getErrorMessage()
                + "\" rowCount=\"" + requestInfo.getRowCount() + "\" colCount=\"" + requestInfo.getColCount()
                + "\" requestParams=\"" + requestInfo.getRequestParams() + "\" requestTime=\""
                + CommonHelper.timeStringFormat(requestInfo.getRequestTime()) + "\" responseTime=\""
                + CommonHelper.timeStringFormat(requestInfo.getResponseTime()) + "\" takeTime=\""
                + CommonHelper.getTakeTime(requestInfo.getTakeTime()) + "\"\n");
        return sb.toString();
    }

    /**
     * 获取XML格式错误信息字符串
     * @param requestInfo 请求信息
     * @return
     */
    public static String getXMLError(RequestInfo requestInfo) {
        Document document = DocumentHelper.createDocument();
        Element root = document.addElement("DS");
        root.addAttribute("returnCode", String.valueOf(requestInfo.getErrorCode()))
                .addAttribute("returnMessage", requestInfo.getErrorMessage())
                .addAttribute("rowCount", String.valueOf(requestInfo.getRowCount()))
                .addAttribute("colCount", String.valueOf(requestInfo.getColCount()))
                .addAttribute("requestParams", requestInfo.getRequestParams())
                .addAttribute("requestTime", CommonHelper.timeStringFormat(requestInfo.getRequestTime()))
                .addAttribute("responseTime", CommonHelper.timeStringFormat(requestInfo.getResponseTime()))
                .addAttribute("takeTime", CommonHelper.getTakeTime(requestInfo.getTakeTime()));
        org.dom4j.io.XMLWriter xmlWriter = null;
        StringWriter out = new StringWriter(1024);
        OutputFormat format = OutputFormat.createPrettyPrint();
        format.setEncoding("UTF-8");
        xmlWriter = new org.dom4j.io.XMLWriter(out, format);
        try {
            xmlWriter.write(document);
        } catch (IOException ioe) {

        }
        return out.toString();
    }

    /**
     * 获取html格式错误信息字符串
     * @param requestInfo 请求信息
     * @return
     */
    public static String getHtmlError(RequestInfo requestInfo) {
        StringBuffer sb = new StringBuffer();
        sb.append("<table border=\"1\"><thead><tr><td>ReturnCode</td><td>ReturnMessage</td></tr></thead><tbody><tr><td>");
        sb.append(requestInfo.getErrorCode());
        sb.append("</td><td>");
        sb.append(requestInfo.getErrorMessage());
        sb.append("</td></tr></tbody></table>");
        return sb.toString();
    }
}

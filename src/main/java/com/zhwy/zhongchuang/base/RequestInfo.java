package com.zhwy.zhongchuang.base;

import java.io.Serializable;

public class RequestInfo implements Serializable {

    private static final long serialVersionUID = -8839699498275137665L;
    /** 错误编码 */
    int errorCode = 0;
    /** 错误信息 */
    String errorMessage = "";
    /** 请求参数 */
    String requestParams = "";
    /** 请求要素 */
    String requestElems = "";
    /** 回调方法名 */
    String callbackName = "";
    /** 请求时间 */
    long requestTime = 0;
    /** 响应时间 */
    long responseTime = 0;
    /** 耗时 */
    int takeTime = 0;
    /** 返回行数 */
    int rowCount = 0;
    /** 返回列数 */
    int colCount = 0;
    /** 返回大小 */
    long returnSize = 0;

    public RequestInfo() {
        requestTime = System.currentTimeMillis();
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        if (errorMessage == null) {
            errorMessage = "";
        }
        if (errorMessage.contains("\"")) { //json含"
            errorMessage = errorMessage.replace("\"", "");
        }
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getRequestParams() {
        if (requestParams == null) {
            requestParams = "";
        }
        return requestParams;
    }

    public void setRequestParams(String requestParams) {
        this.requestParams = requestParams;
    }

    public String getRequestElems() {
        if (requestElems == null) {
            requestElems = "";
        }
        return requestElems;
    }

    public void setRequestElems(String requestElems) {
        this.requestElems = requestElems;
    }

    public long getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(long requestTime) {
        this.requestTime = requestTime;
    }

    public long getResponseTime() {
        if (responseTime == 0) {
            responseTime = System.currentTimeMillis();
        }
        return responseTime;
    }

    public void setResponseTime(long responseTime) {
        this.responseTime = responseTime;
    }

    public int getTakeTime() {
        if ((responseTime == 0) || (responseTime <= requestTime)) {
            responseTime = System.currentTimeMillis();
        }
        setTakeTime(new Long(responseTime - requestTime).intValue());
        return takeTime;
    }

    public void setTakeTime(int takeTime) {
        this.takeTime = takeTime;
    }

    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(int rowCount) {
        this.rowCount = rowCount;
    }

    public int getColCount() {
        return colCount;
    }

    public void setColCount(int colCount) {
        this.colCount = colCount;
    }

    public long getReturnSize() {
        if ((returnSize == 0) && (rowCount > 0)) {
            returnSize = rowCount * colCount * 4;
        }
        return returnSize;
    }

    public void setReturnSize(long returnSize) {
        this.returnSize = returnSize;
    }

    public String getCallbackName() {
        if (callbackName == null) {
            callbackName = "callbackName";
        }
        return callbackName;
    }

    public void setCallbackName(String callbackName) {
        this.callbackName = callbackName;
    }
}

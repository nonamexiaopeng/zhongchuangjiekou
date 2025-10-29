package com.zhwy.zhongchuang.util;

import com.zhwy.zhongchuang.base.ErrorMessageDef;

public class ApiException extends Exception {


    private static final long serialVersionUID = 10000L;
    /** 异常代码 */
    private int code;
    /** 异常详细信息 */
    private String detail;
    /** 检查参数 */
    private String checkParam = "";

    public ApiException(int code) {
        this.code = code;
    }

    public ApiException(int code, String detailMsg) {
        this.code = code;
        this.detail = ". detail: " + detailMsg;
    }

    public ApiException(int code, String detailMsg, String checkParam) {
        this.code = code;
        this.detail = ". detail: " + detailMsg;
        this.checkParam = checkParam;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getCheckParam() {
        return checkParam;
    }

    public void setCheckParam(String checkParam) {
        this.checkParam = checkParam;
    }

    /**
     * 获取异常信息
     */
    public String getMessage() {
        String errorMessage = ErrorMessageDef.getMsg(this.code);
        if (checkParam.length() > 0) {
            checkParam = " Input [" + checkParam + "]";
        }

        return errorMessage + checkParam + detail;
    }
}

package com.zhwy.zhongchuang.controller;

import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.base.MusicServiceBase;
import com.zhwy.zhongchuang.base.RequestInfo;
import com.zhwy.zhongchuang.dataformat.SerializedStringException;
import com.zhwy.zhongchuang.helper.BaseServletHelperUtil;
import com.zhwy.zhongchuang.util.ApiException;
import com.zhwy.zhongchuang.util.PropUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;


@RestController
public class ApiController {

    @Resource
    private ApplicationContext applicationContext;


    /**
     * 其他错误
     */
    int otherException = ErrorMessageDef.err_service_exception;

    @GetMapping("/api")
    public void get(HttpServletRequest request, HttpServletResponse response) {

        long startTime = System.currentTimeMillis();
        String interfaceId = request.getParameter("interfaceId");
        // 支持dataFormat: html,json,text,spacetext,tabtext,csv,xml,jsonp
        String dataFormat = request.getParameter("dataFormat");
        String serviceNodeId = request.getParameter("serviceNodeId");
        String userId = request.getParameter("userId");
        // 处理参数
        HashMap<String, String> params = new HashMap<>();
        request.getParameterMap().forEach((key, values) -> {
            params.put(key, values == null || values.length == 0 ? null : values[0]);
        });
        // 返回编码
        int code = 0;
        String msg = "success";
        // 返回字符串
        String result = "";
        try {
            // 获取接口对应的service
            String serviceName = PropUtil.getProperty(interfaceId);
            Object bean = applicationContext.getBean(serviceName);
            // service为MusicServiceBase的子类
            MusicServiceBase musicService = (MusicServiceBase) bean;
            result = musicService.callAPI_to_serializedStr(params, dataFormat);
            BaseServletHelperUtil.sendData(request, response, result);
        } catch (Exception e) {
//            logger.error("异常：", e);
            e.printStackTrace();
            RequestInfo requestInfo = initRequestInfo(e, startTime);
            result = SerializedStringException.getStrError(requestInfo, dataFormat);
//            code = requestInfo.getErrorCode();
//            msg = requestInfo.getErrorMessage();
            try {
                BaseServletHelperUtil.sendData(request, response, result);
            } catch (Exception ex) {
//                logger.error("异常：", e);
            }
        }
//        } finally {
//            ApiLogInfo log = new ApiLogInfo();
//            log.setApiInterfaceId(interfaceId);
//            log.setCallStartTime(startTime);
//            log.setCallEndTime(System.currentTimeMillis());
//            log.setReturnCode(code);
//            log.setReturnMessage(msg);
//            log.setSysClientIp(BaseServletHelperUtil.getIP(request));
//            log.setSysServerIp(BaseServletHelperUtil.getLocalIP());
//            log.setSysUserId(userId);
//            log.setServiceNodeId(serviceNodeId);
//            try {
//                log.setDataSize(result.getBytes("UTF-8").length);
//            } catch (UnsupportedEncodingException e) {
//                logger.error("字符串->byte[]异常：", e);
//            }
//
//            logUtil.sendLog(log);
//        }

    }

    /**
     * 出现异常时设置RequestInfo
     *
     * @param
     * @param e
     */
    protected RequestInfo initRequestInfo(Exception e, long startTime) {
        RequestInfo requestInfo = new RequestInfo();
        requestInfo.setRequestTime(startTime);
        requestInfo.setErrorCode(e instanceof ApiException ? ((ApiException) e).getCode() : otherException);
        requestInfo.setErrorMessage(e.getMessage());
        requestInfo.setResponseTime(System.currentTimeMillis());
        return requestInfo;
    }
}

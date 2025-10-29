package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.RetArray2D;
import com.zhwy.zhongchuang.base.RetFilesInfo;
import com.zhwy.zhongchuang.base.RetGridArray2D;
import com.zhwy.zhongchuang.util.ApiException;

/**
 * 解决JSON数据跨域调用的问题
 *
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public class JsonpWriterServiceImpl extends JsonWriterServiceImpl {

    // 用户定义的回调函数名称
    private String callbackName;

    public JsonpWriterServiceImpl(String callBackName, boolean ifcode2chn, String colummsChn, String units) {
        super(ifcode2chn, colummsChn, units);
        this.callbackName = callBackName;
        // 不存在callbackName给其赋默认值
        if (callBackName == null || callBackName.isEmpty()) {
            this.callbackName = "callBackName";
        }
    }

    /**
     * 根据RetArray2D生成相应的JSON数据
     */
    @Override
    public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException {
        String retstr = generateRetArray2D(retArray2D, columnNames);
        return callbackName + "(" + retstr + ")";
    }

    /**
     * 根据RetGridArray2D生成相应的JSONP数据
     */
    @Override
    public String generateRetGrid2D(RetGridArray2D ret, String columnNames) throws ApiException {
        String retstr = generateRetGrid2D(ret, columnNames);
        return callbackName + "(" + retstr + ")";
    }

    /**
     * 根据RetFilesInfo生成相应的JSONP数据
     */
    @Override
    public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException {
        String retstr = generateRetFile(retFiles, columnNames);
        return callbackName + "(" + retstr + ")";
    }
}

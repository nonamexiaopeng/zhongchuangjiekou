package com.zhwy.zhongchuang.base;

import java.util.HashMap;

public abstract class MusicServiceBase {


    public RequestInfo requestInfo = new RequestInfo();

    public MusicServiceBase(){
        requestInfo.setErrorCode(ErrorMessageDef.err_generalapi_init);
        requestInfo.setErrorMessage("The method is not extends,please call the Service provisioner  ");
        requestInfo.setReturnSize(0);
        requestInfo.setRowCount(0);
        requestInfo.setColCount(0);
    }


    /**
     * 获取二维数据方法

     * @param params 接口参数
     * @return
     */
    public RetArray2D callAPI_to_array2D(
            HashMap<String, String> params) {
        RetArray2D retValue = new RetArray2D();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取格点场数据结构
     * @param params 接口参数
     * @return
     */
    public RetGridArray2D callAPI_to_gridArray2D(
            HashMap<String, String> params) {
        RetGridArray2D retValue = new RetGridArray2D();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取格点场标量数据结构
     * @param params 接口参数
     * @return
     */
    public RetGridScalar2D callAPI_to_gridScalar2D(
            HashMap<String, String> params) {
        RetGridScalar2D retValue = new RetGridScalar2D();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     *
     * @param params
     * @return
     */
    public RetGridScalar callAPI_to_gridScalar(
            HashMap<String, String> params) {
        RetGridScalar retValue = new RetGridScalar();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取格点场矢量数据结构
     * @param params 接口参数
     * @return
     */
    public RetGridVector2D callAPI_to_gridVector2D(
            HashMap<String, String> params) {
        RetGridVector2D retValue = new RetGridVector2D();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }


    /**
     * 获取文件列表信息
     * @param params 接口参数
     * @return
     */
    public RetFilesInfo callAPI_to_fileList(
            HashMap<String, String> params) {
        RetFilesInfo retValue = new RetFilesInfo();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取检索结果，并另存为文件格式

     * @param params 接口参数
     * @param savePath 保存路径,文件路径+文件名
     * @param dataFormat 文件格式
     * @return
     */
    public RetFilesInfo callAPI_to_saveAsFile(String userId, String pwd,String interfaceId,
                                              HashMap<String, String> params, String savePath, String dataFormat) {
        RetFilesInfo retValue = new RetFilesInfo();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 下载文件列表,与callAPI_to_fileList一样,获取文件列表信息,下载操作在客户端实现
     * @param params 接口参数
     * @param saveDir 保存路径
     * @return
     */
    public RetFilesInfo callAPI_to_downFile(
            HashMap<String, String> params, String saveDir) {
        RetFilesInfo retValue = new RetFilesInfo();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取结构字符串数据格式（rest模式所有的检索该方法实现）
     * @param params 接口参数
     * @param dataFormat 文件格式
     * @return
     */
    public String callAPI_to_serializedStr(
            HashMap<String, String> params, String dataFormat)  throws Exception {
        String str = "";
        return str;
    }

    /**
     * 写入二维数据
     * @param params 接口参数
     * @param inArray2D 写入的二维数据
     * @return
     */
    public RequestInfo callAPI_to_storeArray2D(
            HashMap<String, String> params, String[][] inArray2D) {
        return requestInfo;
    }

    /**
     * 写入文件列表
     * @param params 接口参数
     * @param inArray2D 写入文件的索引信息
     * @param ftpfiles 写入的文件名数组
     * @return
     */
    public RequestInfo callAPI_to_storeFile(
            HashMap<String, String> params, String[][] inArray2D, String[] ftpfiles) {
        return requestInfo;
    }

    /**
     * 写入ftp上传的文件列表
     * @param params 接口参数
     * @param inArray2D 写入文件的索引信息
     * @param ftpfiles 写入的文件名数组
     * @return
     */
    public RequestInfo callAPI_to_storeFileByFtp(
            HashMap<String, String> params, String[][] inArray2D, String[] ftpfiles) {
        return requestInfo;
    }

    /**
     * 写入序列化字符串
     * @param params 接口参数
     * @param inString 写入字符串
     * @return
     */
    public int callAPI_to_storeSerializedStr(
            HashMap<String, String> params, String inString) {
        return 0;
    }

    /**
     * 写入格点数据

     * @param params 接口参数
     * @param inArray2D 网格数据
     * @return
     */
    public RequestInfo callAPI_to_storeGridArray2D(
            HashMap<String, String> params, float[][] inArray2D) {
        return requestInfo;
    }

    /**
     * 写入格点数据

     * @param params 接口参数
     * @param attributes 格点数据属性信息
     * @param pointFlag 点标识 0-连续 1-离散点
     * @param lats 纬度列表
     * @param lons 经度列表
     * @param gridDatas 写入格点数据
     * @return
     */
    public RequestInfo callAPI_to_storeGridData(
            HashMap<String, String> params, String[] attributes, int pointFlag, float[] lats, float[] lons,
            float[] gridDatas) {
        return requestInfo;
    }

    /**
     * 写入数据块

     * @param params 接口参数
     * @param attributes 数据块属性信息
     * @param byteDatas 数据块
     * @return
     */
    public RequestInfo callAPI_to_storeBlockData(
            HashMap<String, String> params, String[] attributes, byte[] byteDatas) {
        return requestInfo;
    }

    /**
     * 服务状态信息，用于监视，检查servlet是否正常运行
     * @param dbName 数据库名
     * @return
     */
    public int callAPI_to_checkStatus(String dbName) {
        return 0;
    }

    /**
     * 数据库连接重置函数，用于数据库连接信息修改后重连
     * @param dbName
     * @return
     */
    public int callAPI_to_dbReset(String dbName) {
        return 0;
    }

    /**
     * 文件下载服务
     * @param fileUrl 文件下载url
     * @return 下载文件信息 key为文件名,value为文件内容
     */
    public HashMap<String, byte[]> callAPI_to_downLoadFileBytes(String fileUrl) {
        return null;
    }

    /**
     * 获取数据块

     * @param params 接口参数
     * @return
     */
    public RetDataBlock callAPI_to_dataBlock(
            HashMap<String, String> params) {
        RetDataBlock retValue = new RetDataBlock();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }

    /**
     * 获取站级数据块

     * @param params 接口参数
     * @return
     */
    public RetDataBlock callAPI_to_StatDataBlock(String usrId, String passwd, String interfaceId,
                                                 HashMap<String, String> params) {
        RetDataBlock retValue = new RetDataBlock();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }


    /**
     * 获取二维数组(用于webservice)

     * @param params 接口参数
     * @return
     */
    public String[][] callAPI_to_array( HashMap<String, String> params) {
        return new String[0][0];
    }

    /*------------------------------------------------新增-------------------------------------------------*/
    /**
     * 获取站点二维数据并转换为格点数据
     * @param params
     * @return
     */
    public RetArray2D callAPI_to_array2DTogridArray(
            HashMap<String, String> params) {
        RetArray2D retValue = new RetArray2D();
        retValue.setRequestInfo(requestInfo);
        return retValue;
    }
}

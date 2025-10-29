package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.RetArray2D;
import com.zhwy.zhongchuang.base.RetFilesInfo;
import com.zhwy.zhongchuang.base.RetGridArray2D;
import com.zhwy.zhongchuang.base.RetGridScalar;
import com.zhwy.zhongchuang.util.ApiException;
import com.zhwy.zhongchuang.util.GzipUtil;
import com.zhwy.zhongchuang.util.ProtostuffUtil;
import org.apache.commons.codec.binary.Base64;


public class MusicWriterServiceImpl implements DataWriterService {

    final static String StructDataFlag = "music:";

    @Override
    public String generateRetArray2D(RetArray2D retArray2D, String columnNames)
            throws ApiException {
        String strValue = StructDataFlag;
        //序列化为二进制
        //byte[] data=SerializeUtil.serialize(retArray2D);
        byte[] data = ProtostuffUtil.serializer(retArray2D);
        try {
            //gzip 压缩
            data = GzipUtil.compress(data);
            //字符"remote:"与Base64编码为字符串组合
            strValue = strValue + Base64.encodeBase64URLSafeString(data);//new String(Base64..encodeBase64(data));
            //strValue =strValue+ new String(data);
            ////System.out.println("len:"+strValue.length());
        } catch (Exception e) {
            strValue = "Other Exception in remote server:" + e.getMessage();
        }
        return strValue;
        /**
         * 远程收到后，需要先判断是否为Error，如果不为Error,则进行，
         * data=Base64.decodeBase64(strValue);
         * data=gzip.decompress(data);
         * SerializeUtil.unserialize(data);
         *
         */
    }

    @Override
    public String generateRetGrid2D(RetGridArray2D retGrid2D, String columnNames)
            throws ApiException {
        String strValue = StructDataFlag;
        //序列化为二进制
        //byte[] data=SerializeUtil.serialize(retGrid2D);
        byte[] data = ProtostuffUtil.serializer(retGrid2D);
        try {
            //gzip 压缩
            data = GzipUtil.compress(data);
            //字符"remote:"与Base64编码为字符串组合
            strValue = strValue + new String(Base64.encodeBase64(data));
        } catch (Exception e) {
            strValue = "Other Exception in remote server:" + e.getMessage();
        }
        return strValue;
    }

    @Override
    public String generateRetFile(RetFilesInfo retFiles, String columnNames)
            throws ApiException {
        String strValue = StructDataFlag;
        //序列化为二进制
        //byte[] data=SerializeUtil.serialize(retFiles);
        byte[] data = ProtostuffUtil.serializer(retFiles);
        try {
            //gzip 压缩
            data = GzipUtil.compress(data);
            //字符"remote:"与Base64编码为字符串组合
            strValue = strValue + new String(Base64.encodeBase64(data));
        } catch (Exception e) {
            strValue = "Other Exception in remote server:" + e.getMessage();
        }
        return strValue;
    }

    @Override
    public String generateRetGrid3D(RetGridScalar ret, String columnNames)
            throws ApiException {
        String strValue = StructDataFlag;
        //序列化为二进制
        //byte[] data=SerializeUtil.serialize(retGrid2D);
        byte[] data = ProtostuffUtil.serializer(ret);
        try {
            //gzip 压缩
            data = GzipUtil.compress(data);
            //字符"remote:"与Base64编码为字符串组合
            strValue = strValue + new String(Base64.encodeBase64(data));
        } catch (Exception e) {
            strValue = "Other Exception in remote server:" + e.getMessage();
        }
        return strValue;
    }

}

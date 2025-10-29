package com.zhwy.zhongchuang.bean;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class Cma {
    private final String SERVICE_NODE_ID = "NMIC_MUSIC_CMADAAS";
    private final String DATA_FORMAT = "json";
    private final String restIP = "10.48.90.120";
    private String userId;
    private String password;
    private String serviceNodeId;
    private String dataFormat;

    public Cma(String userId, String password) {
        this.userId = userId;
        this.password = password;
        this.serviceNodeId = "NMIC_MUSIC_CMADAAS";
        this.dataFormat = "json";
    }

    public String getRestUrl(Map<String, String> orgParam) {
        Map<String, String> param = new HashMap<String, String>();
        for (Map.Entry<String, String> entry : orgParam.entrySet()){
            param.put(entry.getKey(),entry.getValue());
        }
        if (!param.containsKey("serviceNodeId")) {
            param.put("serviceNodeId", this.serviceNodeId);
        }

        if (!param.containsKey("userId")) {
            param.put("userId", this.userId);
        }

        if (!param.containsKey("dataFormat")) {
            param.put("dataFormat", this.dataFormat);
        }

        if (!param.containsKey("timestamp")) {
            String timestamp = this.getTimestamp();
            param.put("timestamp", timestamp);
        }

        if (!param.containsKey("nonce")) {
            String nonce = UUID.randomUUID().toString();
            param.put("nonce", nonce);
        }

        param.put("pwd", this.password);
        String sign = getSign(param);
        param.put("sign", sign);
        param.remove("pwd");
        String apiAddress = String.format("http://%s/music-ws/api", this.restIP);
        StringBuffer sbUrl = new StringBuffer();
        sbUrl.append(apiAddress).append("?");
        Set<Map.Entry<String, String>> entrySet = param.entrySet();
        Iterator var6 = entrySet.iterator();

        while(var6.hasNext()) {
            Map.Entry<String, String> entry = (Map.Entry)var6.next();
            sbUrl.append((String)entry.getKey()).append("=").append((String)entry.getValue()).append("&");
        }

        if (entrySet.size() > 0) {
            sbUrl = sbUrl.deleteCharAt(sbUrl.length() - 1);
        }
        return sbUrl.toString();
    }

    public String getTimestamp() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        return timestamp;
    }

    public String getSign(Map<String, String> signMap) {
        String sign = "";
        String paramString = "";
        //业务请求参数拼接
        Collection<String> keyset= signMap.keySet();
        List<String> list = new ArrayList<String>(keyset);
        Collections.sort(list);//对key键值按字典升序排序
        String key = "";
        for (int i = 0; i < list.size(); i++) {
            key = list.get(i);
            if(key!=null && !key.trim().equalsIgnoreCase("")) {
                if(key.equalsIgnoreCase("params")) {
                    paramString += signMap.get(key).trim();
                    paramString += "&";
                } else {
                    paramString += key.trim() + "=" + signMap.get(key).trim();
                    paramString += "&";
                }
            }
        }
        if (!paramString.equals("")) {
            paramString = paramString.substring(0, paramString.length()-1);
        }
        //进行MD5运算
        MessageDigest md5;
        try {
            md5 = MessageDigest.getInstance("MD5");
            md5.reset();
            byte[] byteArray = md5.digest(paramString.getBytes("utf-8"));

            StringBuffer md5StrBuff = new StringBuffer();
            //将加密后的byte数组转换为十六进制的字符串,否则的话生成的字符串会乱码
            for (int i = 0; i < byteArray.length; i++) {
                if (Integer.toHexString(0xFF & byteArray[i]).length() == 1){
                    md5StrBuff.append("0").append(Integer.toHexString(0xFF & byteArray[i]));
                } else {
                    md5StrBuff.append(Integer.toHexString(0xFF & byteArray[i]));
                }
            }
            sign = md5StrBuff.toString().toUpperCase();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return sign;
    }

    public  String getresultdata(String url)throws Exception{
        String result="";

        URL serverUrl = new URL(url);

        HttpURLConnection connection = (HttpURLConnection)serverUrl.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(40*1000);//30秒是建立连接的超时时间；
        connection.setReadTimeout(40*1000);//30秒是传递数据的超时时间
        try (BufferedReader responseBuffer = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), "UTF-8"))) { // 确保使用UTF-8编码
            String output;
            while ((output = responseBuffer.readLine()) != null) {
                result=result+output;
            }
        } finally {
            connection.disconnect();
        }

        String resultString = result.toString();
        if (!resultString.isEmpty()) {
            resultString = resultString.replace("][", ",");
        }

        return resultString;
    }
}

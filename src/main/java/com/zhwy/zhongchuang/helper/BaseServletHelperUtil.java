package com.zhwy.zhongchuang.helper;


import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.util.ApiException;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import javax.management.Query;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

public class BaseServletHelperUtil {

//    private static Logger logger = LoggerFactory.getLogger(BaseServletHelperUtil.class.getName());
    /** 文件下载Url */
    private static String fileDownloadUrl = "/music-ws/file/?url=";
    /** 文件上传临时目录 */
    private static String uploadTempDir = null;
    /** 本机IP地址 */
    private static String localIP = null; //获取本机IP
    /** tomcat运行端口 */
    private static String tomcatPort = null;
    /** 日志服务地址 */
    String logServerUrl = "";
    /** 网关服务地址 */
    String gateWayUrl = "";

    /**
     * 获取本机服务地址,部署后为服务端地址
     */
    public static String getLocalIP() {
        if (localIP != null) {
            return localIP;
        }
        String ip = "127.0.0.1";
//		try {
//			localIP = ConfigHelper.getProperty("server.ip");
//			if ((localIP == null) || (localIP.isEmpty())) {
//				localIP = InetAddress.getLocalHost().getHostAddress();
//			}
//		} catch (UnknownHostException e) {
//			logger.error("get local IP error:" + e.getMessage());
//			e.printStackTrace();
//			localIP = ip;
//		}

        // 直接获取IP地址，如果在10网段或者172网段，直接返回
        try {
            localIP = InetAddress.getLocalHost().getHostAddress();
            if ((localIP != null) && (localIP.startsWith("10"))) {
                return localIP;
            }
            // IP地址在10 172网段之外，可能存在多个网卡，逐个遍历
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface ni = interfaces.nextElement();
                Enumeration<InetAddress> addrList = ni.getInetAddresses();
                if (!addrList.hasMoreElements()) {
                    continue;
                }
                while (addrList.hasMoreElements()) {
                    localIP = addrList.nextElement().getHostAddress();
                    if (localIP == null || localIP.length() > 16) {
                        continue;
                    } else if (localIP.startsWith("10")) {
                        return localIP;
                    }
                }
            }

            // 所有网卡地址都不在10 172网段之内 则取主机名
            localIP = InetAddress.getLocalHost().getHostName();
            if (localIP != null && localIP.length() > 16) {
                localIP = localIP.substring(0, 16);
            } else {
                localIP = ip;
            }
        } catch (SocketException e) {
//            logger.error("can not get server IP:" + e.getMessage());
            localIP = ip;
        } catch (UnknownHostException e) {
//            logger.error("can not get server IP:" + e.getMessage());
            localIP = ip;
        }

        return localIP;
    }

    /**
     * 获取请求客户端地址
     * @param request 服务请求
     * @return
     */
    public static String getIP(HttpServletRequest request) {
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.substring(0, ip.indexOf(',')); // 因为有时中间代理太多，获取到的IP不止一个，这里取第一个
        }
        if (ip == null) {
            return "unknown";
        }

        return ip;
    }

    /**
     * 获取tomcat运行端口
     * @param request 服务请求
     * @return
     */
    public static String getTomcatPort(/*HttpServletRequest request*/) {
        if ((tomcatPort != null) && (!tomcatPort.equals("-1"))) {
            return tomcatPort;
        }

        try {
            //tomcatPort = String.valueOf(request.getServerPort());
            MBeanServer beanServer = ManagementFactory.getPlatformMBeanServer();
            Set<ObjectName> objectNames = beanServer.queryNames(new ObjectName("*:type=Connector,*"),
                    Query.match(Query.attr("protocol"), Query.value("org.apache.coyote.http11.Http11NioProtocol")));
            tomcatPort = objectNames.iterator().next().getKeyProperty("port");
        }catch (MalformedObjectNameException e) {
//            logger.error("can not get run port:" + e.getMessage());
            tomcatPort = "-1";
        } catch (Exception e) {
//            logger.error("can not get run port:" + e.getMessage());
            tomcatPort = "-1";
        }

        return tomcatPort;
    }



    public static void doBinaryStream(HttpServletResponse response, byte[] data, String interfaceId) throws IOException {
        testFileName(interfaceId);
        OutputStream output = response.getOutputStream();// 得到输出流
        BufferedOutputStream bos = new BufferedOutputStream(output);// 输出缓冲流
        response.setCharacterEncoding("UTF-8");
        response.setContentType("bin");
        response.setHeader("Content-Disposition", "attachment;filename=\"" + interfaceId + "\"");
        // 在浏览器中输入url，会默认加载保存的文件名
        int writeBytes = 0; //已输出的字节数
        int writePerTime = 10240; //
        int length = data.length; //剩余待输出的数据长度
        if (length < writePerTime) {
            writePerTime = length;
        }
        try {
            while (length > 0) {
                bos.write(data, writeBytes, writePerTime);
                writeBytes += writePerTime;
                length -= writePerTime;
                if (length < writePerTime) {
                    writePerTime = length;
                }
            }
        } catch (Exception e) {
//            logger.error("Exception data.length=" + data.length + ", writeBytes =" + writeBytes);
            e.printStackTrace();
        }
        bos.flush();
        bos.close();
        output.close();
        output = null;
        return;
    }

    /**
     * 2021-05-26 clq 字节流下载文件
     * @param response
     * @param fileUrl 文件路径
     * @param filename 文件名
     * @throws IOException
     */
    public static Long doBinaryStream(HttpServletResponse response, String fileUrl) throws Exception {
        OutputStream output = null;
        BufferedOutputStream bos = null;// 输出缓冲流
        response.setCharacterEncoding("UTF-8");
        File file = null;
        Long dataSize = 0L;
        long fileExistsTime = 0;
        long readTime = 0;
        long writeTime = 0;
        try {
            long stime = System.currentTimeMillis();
            String filepath = URLEncrypt.getDescryptString(fileUrl);
            WriteFileHelper.testFilepath(filepath);
            long newFileTime = System.currentTimeMillis();
            file = new File(filepath);
            if (file.exists()) {
                fileExistsTime = System.currentTimeMillis() - newFileTime;
//				dataSize = file.length();
                output = response.getOutputStream();// 得到输出流
                bos = new BufferedOutputStream(output);// 输出缓冲流
                String filename = file.getName();
                response.setContentType("bin");
                response.setHeader("Content-Disposition", "attachment;filename=\"" + filename + "\"");
                FileInputStream fileInputStream = null;
                BufferedInputStream inputStreamBuffer = null;
                try {
                    fileInputStream = new FileInputStream(file);
                    inputStreamBuffer = new BufferedInputStream(fileInputStream);
                    byte[] bytes = new byte[10240];
                    int len = 0;
                    if (inputStreamBuffer != null) {
                        while (len != -1) {
                            long readStart = System.currentTimeMillis();
                            len = inputStreamBuffer.read(bytes);
                            readTime += (System.currentTimeMillis() - readStart);
                            if (len < 0) {
                                continue;
                            }
                            dataSize += len;
                            long writeStart = System.currentTimeMillis();
                            bos.write(bytes, 0, len);
                            writeTime += (System.currentTimeMillis() - writeStart);
                        }
                    }
//					byte[] bytes = new byte[10240];
//					int len;
//					if (inputStreamBuffer != null) {
//						while ((len = inputStreamBuffer.read(bytes)) != -1) {
//							dataSize += len;
//							long httpIoStartTime = System.currentTimeMillis();
//							bos.write(bytes, 0, len);
//							httpIoTime += System.currentTimeMillis() - httpIoStartTime;
//						}
//					}
                } finally {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (inputStreamBuffer != null) {
                        inputStreamBuffer.close();
                    }
                    if(bos != null) {
                        bos.flush();
                        bos.close();
                    }
                    if(output != null) {
                        output.close();
                        output = null;
                    }
                }
            } else {
                fileExistsTime = System.currentTimeMillis() - newFileTime;
                response.getWriter().println("get data is empty!");
//                logger.error("get data is empty, url=" + fileUrl);
                throw new ApiException(ErrorMessageDef.err_file_notexist, "file not found in disk,filename is " + fileUrl);
            }
            long eTime = System.currentTimeMillis();
            if(eTime-stime > 1000) {
//                logger.error(filepath + ": newFileTime=" + (newFileTime-stime) + "  downloadTime=" + (eTime-stime));
            } else {
//                logger.info(filepath + ": newFileTime=" + (newFileTime-stime) + "  downloadTime=" + (eTime-stime));
            }
        } catch (ApiException e) {
            throw e;
        } catch (IOException ex) {

            System.out.println("Can not open the file:");
            ex.printStackTrace();
            throw new ApiException(ErrorMessageDef.err_service_exception, ex.getMessage());
        } catch(Exception e) {
//            logger.error("Exception:doBinaryStream:" + e.toString());
            throw new ApiException(ErrorMessageDef.err_service_exception, e.getMessage());
        }
        return dataSize;
    }

    /**
     * 发送REST请求结果，如果为压缩，则进行数据压缩
     *
     * @param request
     * @param response
     * @param datas
     * @throws IOException
     */
    public static void sendData(HttpServletRequest request, HttpServletResponse response, String datas) throws IOException {
        ByteArrayOutputStream bout = null;
        GZIPOutputStream gzipOut = null;
        PrintWriter out = null;
        try {
            response.setCharacterEncoding("utf-8");
            out = response.getWriter();
            out.println(datas);
//			String acceptEncoding = request.getHeader("Accept-Encoding");
//			if ((acceptEncoding != null) && (acceptEncoding.toLowerCase().contains("gzip"))) { // 数据gzip压缩
//				bout = new ByteArrayOutputStream();
//				gzipOut = new GZIPOutputStream(bout); // buffer
//				gzipOut.write(datas.getBytes("UTF-8"));
//				gzipOut.close();
//				gzipOut = null;
//				// 得到压缩后的数据
//				byte[] gzipDatas = bout.toByteArray();
//
//				// 浏览器一般支持gzip、deflate等压缩方式，其中gzip最广泛使用;
//				// 没有设置此句的话浏览器访问时会直接弹出保存.gz文件的对话框，设置后浏览器会解压缩并显示
//				response.setHeader("Content-Encoding", "gzip");
//				response.setHeader("Content-Encoding", "utf-8");
//				// 此可以不设，不管有没有启用压缩，浏览器始终会根据内容大小自动设置Content-Length header
//				response.setHeader("Content-Length", gzipDatas.length + "");
//				response.getOutputStream().write(datas);
//			} else {
//				out = response.getWriter();
//				out.println(datas);
//			}
        } catch (IOException e) {
//            logger.error("send response result error:" + e.getMessage());
            throw e;
        } finally {
            try {
                if (gzipOut != null) {
                    gzipOut.close();
                }
                if (bout != null) {
                    bout.close();
                }
                if (out != null) {
                    out.close();
                }
            } catch (IOException e) {
            }
        }
    }

    public static String[] getMinMaxTime(HashMap<String, String> params) {
        String minTime = ""; //检索最小时间
        String maxTime = ""; //检索最大时间
        if (params.containsKey("time")) { //时间点,最大最小相等
            minTime = params.get("time");
            maxTime = minTime;
        }
        if (params.containsKey("times")) { //离散时间
            String times = params.get("times");
            String [] timeArray = times.split(",");
            minTime = timeArray[0];
            maxTime = timeArray[0];
            for (int i = 1; i < timeArray.length; i++) { //比较获取最大最小值
                if (timeArray[i].compareTo(minTime) < 0) {
                    minTime = timeArray[i];
                }
                if (timeArray[i].compareTo(maxTime) > 0) {
                    maxTime = timeArray[i];
                }
            }
        }
        if (params.containsKey("timerange")) { //时间段
            String timeRange = params.get("timerange");
            timeRange = timeRange.substring(1,timeRange.length()-1);
            String[] timeRangeArray = timeRange.split(",");
            minTime = timeRangeArray[0];
            maxTime = timeRangeArray[1];
        }
        if (params.containsKey("latesttime")) {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.HOUR_OF_DAY, 0-Integer.parseInt(params.get("latesttime")));
            minTime = CommonHelper.getDateByFmt(cal.getTime(), "yyyyMMddHHmmss");
        }
        return new String[]{minTime,maxTime};
    }


    public static void testFileName(String filename) {
        if (!Pattern.matches("^[\\u4e00-\\u9fa5_a-zA-Z0-9.]+$", filename)) {
            throw new RuntimeException("文件名非法!"+filename);
        }
    }
}

package com.zhwy.zhongchuang.util;

import com.zhwy.zhongchuang.base.ErrorMessageDef;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;
import java.util.regex.Pattern;

/**
 * @Title:  ConfigHelper.java   
 * @Package cma.music.utils.config   
 * @Description:(读取redis配置文件)
 * 
 * @author xuyj
 * @CreateTime 2019-03-21 
 */
public class ConfigHelper {
//	private static Logger logger = LoggerFactory.getLogger(ConfigHelper.class.getName());
	
	/** 配置属性 */
	private static Properties props = null;
	/** 时间格式正则表达式 */
	private static Pattern pregx = null;

	/**
	 * 初始化属性
	 * @throws ApiException
	 */
	public synchronized static void initProperties() throws ApiException {
		if (props == null) {
			props = new Properties();
			InputStream in = null;
			in = Thread.currentThread().getContextClassLoader().getResourceAsStream("config.properties");
			load(in);
		}
	}

	/**
	 * @Description:(获取属性的值)
	 * @param propName 属性名称 
	 * @return
	 */
	public static String getProperty(String propName) {
		if (props == null) {
			try {
				initProperties();
			} catch (ApiException e) {
				e.printStackTrace();
//				logger.error("init properties error:" + e.getMessage());
				return "";
			}
		}
		String value = null;
		try {
			value = props.getProperty(propName);
		} catch(Exception e) {
//			logger.error("get property: " + propName + " error:" + e.getMessage());
		}
		if(value == null) { //未获取到属性
			value = "";
		}

		return value.trim();
	}

	/**
	 * 加载配置文件
	 * @param in 文件输入流
	 * @throws ApiException
	 */
	private static void load(InputStream in) throws ApiException {
		String line = null;
		String key = null;
		StringBuilder values = new StringBuilder(20);
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));
			while ((line = reader.readLine()) != null) {
				String str = line.trim();
				if (str.startsWith("#")) { // 注释行
					continue;
				}
				if (str.startsWith("[") && str.endsWith("]")) {
					if (key != null) { // save last key/value
						props.put(key, values.toString().trim());
					}
					key = str.substring(1, str.length() - 1).trim();
					values.setLength(0);
				} else {
					values.append(str).append(" ");
				}
			}
		} catch (IOException e) {
			props = null;
//			logger.error("load config file error" + e.getMessage());
			throw new ApiException(ErrorMessageDef.err_file_notexist,"load config file error");
		} finally {
			if (in != null) {
				try {
					in.close();
					in = null;
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		if (key != null) { // save last key/value
			props.put(key, values.toString());
		}
	}

	/**
	 * 获取时间格式正则表达式
	 * @return
	 * @throws ApiException
	 */
	public static Pattern getTimePattern() {
		if (pregx == null) {
			pregx = Pattern.compile(getProperty("time.format.regix"));
		}
		return pregx;
	}
	
	/**
	 * 获取整型属性
	 * @param property
	 * @return
	 */
	public static int getIntProperty(String property) {
		if (props == null) {
			try {
				initProperties();
			} catch (ApiException e) {
				e.printStackTrace();
//				logger.error("init properties error:" + e.getMessage());
			}
		}
		return Integer.parseInt(props.getProperty(property).trim());
	}

//	public static void main(String[] args) {
//		String cluster=ConfigHelper.getProperty("redis.cluster");
//	}
}

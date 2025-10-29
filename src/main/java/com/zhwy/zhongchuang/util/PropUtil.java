package com.zhwy.zhongchuang.util;

import com.zhwy.zhongchuang.base.ErrorMessageDef;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

public class PropUtil {
//	private static Logger logger = LoggerFactory.getLogger(ConfigHelper.class.getName());
	
	/** 配置属性 */
	private static Properties props = null;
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
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));
			while ((line = reader.readLine()) != null) {
				String str = line.trim();
				if (str.startsWith("#")) { // 注释行
					continue;
				}
				String[] arr = line.split("=");
				props.put(arr[0].trim(), arr.length < 2 || arr[1] == null ? "" : arr[1].trim());
				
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
		
	}
}

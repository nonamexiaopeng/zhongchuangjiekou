package com.zhwy.zhongchuang.helper;

import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.util.ApiException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Title: CommonHelper.java
 * @Package cma.music.api.commons
 * @Description:(公共辅助类定义)
 * 
 * @author xuyj
 * @CreateTime 2019-04-08
 */
public class CommonHelper {
	private final static String format = "yyyy-MM-dd HH:mm:ss";
	private final static String ymdFmt = "yyyyMMdd";
	private final static String ymdhmisFmt = "yyyyMMddHHmmss";
	private final static String ymdhmismsFmt = "yyyyMMddHHmmssSSS";
	private final static String dhmisFmt = "ddHHmmss";
	/** 锁对象 */
	private static final Object lockObj = new Object();

	/** 存放不同的日期模板格式的sdf的Map */
	private static Map<String, ThreadLocal<SimpleDateFormat>> sdfMap = new HashMap<String, ThreadLocal<SimpleDateFormat>>();

	private static Map<String, ThreadLocal<SimpleDateFormat>> utcsdfMap = new HashMap<String, ThreadLocal<SimpleDateFormat>>();

	
	public static SimpleDateFormat getSdf(final String pattern) {
		ThreadLocal<SimpleDateFormat> thrdLocal = sdfMap.get(pattern);
		// 此处的双重判断和同步是为了防止sdfMap这个单例被多次put重复的sdf
		if (thrdLocal == null) {
			synchronized (lockObj) {
				thrdLocal = sdfMap.get(pattern);
				if (thrdLocal == null) {
					thrdLocal = new ThreadLocal<SimpleDateFormat>() {
						@Override
						protected SimpleDateFormat initialValue() {
							return new SimpleDateFormat(pattern);
						}
					};
					sdfMap.put(pattern, thrdLocal);
				}
			}
		}

		return thrdLocal.get();
	}

	public static SimpleDateFormat getUtcSdf(final String pattern) {
		ThreadLocal<SimpleDateFormat> thrdLocal = utcsdfMap.get(pattern);
		// 此处的双重判断和同步是为了防止sdfMap这个单例被多次put重复的sdf
		if (thrdLocal == null) {
			synchronized (lockObj) {
				thrdLocal = utcsdfMap.get(pattern);
				if (thrdLocal == null) {
					thrdLocal = new ThreadLocal<SimpleDateFormat>() {
						@Override
						protected SimpleDateFormat initialValue() {
							SimpleDateFormat utcFormat = new SimpleDateFormat(pattern);
							utcFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
							return utcFormat;
						}
					};
					utcsdfMap.put(pattern, thrdLocal);
				}
			}
		}

		return thrdLocal.get();
	}

	/**
	 * 将时间转换为yyyy-MM-dd HH:mm:ss格式字符串
	 * @param time 时间
	 * @return
	 */
	public static String timeStringFormat(long time) {
		if (time > 0) {
			return getSdf(format).format(new Date(time));
		} else {
			return "";
		}
	}

	/**
	 * 返回耗用时间
	 * 
	 * @param time 耗时,单位毫秒
	 * @return 耗时字符串 单位秒
	 */
	public static String getTakeTime(int time) {
		return String.valueOf((float) time / 1000);
	}

	/**
	 * 获取列名数组
	 * @param columnNames 列名字符串，逗号分隔
	 * @return
	 */
	public static String[] getColumnNames(String columnNames) {
		String[] columns = null;
		if (columnNames != null && columnNames.length() > 0) {
			columnNames = columnNames.trim();
			columns = columnNames.split(",");
		}
		return columns;
	}

	/**
	 * 
	 * @param period 时间周期
	 * @param type 时间单位  D-天 M-月
	 * @return
	 */
	public static String getRealBaseDate(String period, String type) {
		String realdate = "";
		if (period != null) {
			int days = Integer.valueOf(period.trim());
			Date pretime = null;
			if (type.equalsIgnoreCase("D")) {
				pretime = new Date(System.currentTimeMillis() - (long) 24 * 60 * 60 * 1000 * days);
			}
			if (type.equalsIgnoreCase("M")) {

			}
			realdate = getSdf(ymdFmt).format(pretime) + "000000";
		}
		return realdate;
	}

	/**
	 * 获取时间跨度
	 * @param miniTime
	 * @param maxTime
	 * @return 时间跨度，单位为秒
	 * @throws ApiException
	 */
	public static long getTimeScale(String miniTime, String maxTime) throws ApiException {
		long scale = 0;
		try {
			Date maxDate = getSdf(ymdhmisFmt).parse(maxTime);
			Date miniDate = getSdf(ymdhmisFmt).parse(miniTime);
			scale = (maxDate.getTime() - miniDate.getTime()) / 1000;
		} catch (ParseException e) {
			throw new ApiException(ErrorMessageDef.err_service_exception, "Failed to get the time scale!");
		}
		return scale;
	}

	/**
	 * 检查值是否null
	 * @param value 待检查的值
	 * @return
	 */
	public static String checkValueNull(String value) {
		if (value == null) {
			return "";
		} else {
			return value.trim();
		}
	}

//	public static String ifStringNull(String content) {
//		if (content == null)
//			return "";
//		else
//			return content;
//	}
	
	/**
	 * 获取时间格式为yyyyMMddHHmmssSSS的时间字符串
	 * @param time 时间
	 * @return
	 */
	public static String getLogTime(long time) {
		return getSdf(ymdhmismsFmt).format(new Date(time));
	}

	public static String getFormatTime(long time) {
		return getSdf(ymdhmisFmt).format(new Date(time));
	}
	
	/**
	 * 将HashMap格式的参数转换为字符串
	 * 
	 * @param params 参数
	 * @return
	 */
	public static String getStringFromMap(HashMap<String, String> params) {
		StringBuffer paramList = new StringBuffer(100);
		if (params != null) {
			Iterator<Map.Entry<String, String>> iter = params.entrySet().iterator();
			while (iter.hasNext()) {
				Map.Entry<String, String> entry = iter.next();
				paramList.append(entry.getKey() + "=" + entry.getValue() + "&");
			}
			if (paramList.length() > 1) {
				paramList.deleteCharAt(paramList.length() - 1);
			}	
		}
		return paramList.toString();
	}

	/**
	 * 检查时间字符串格式
	 * @param errorCode 错误码
	 * @param param 参数名
	 * @param time 时间字符串
	 * @return
	 * @throws ApiException
	 */
	public static boolean checkTimeFormat(int errorCode, String param, String time) throws ApiException {
		Matcher m = Pattern.compile(
						"(([0-9]{3}[1-9]|[0-9]{2}[1-9][0-9]{1}|[0-9]{1}[1-9][0-9]{2}|[1-9][0-9]{3})(((0[13578]|1[02])(0[1-9]|[12][0-9]|3[01]))|((0[469]|11)(0[1-9]|[12][0-9]|30))|(02(0[1-9]|[1][0-9]|2[0-8])))([0-1][0-9]|2[0-3])([0-5][0-9])([0-5][0-9]))|((([0-9]{2})(0[48]|[2468][048]|[13579][26])|((0[48]|[2468][048]|[3579][26])00))0229([0-1][0-9]|2[0-3])([0-5][0-9])([0-5][0-9]))")
				.matcher(time.trim());
		if (m.matches()) {
			return true;
		} else {
			throw new ApiException(errorCode, param + " format invalid! The error format time is:" + time);
		}
	}

	/**
	 * 将检索数据进行格式转换，小数点前补齐0和双引号替换为空
	 * @param querydata 待转换的数据
	 * @return
	 */
	public static String getQueryData(String querydata) {
		String result = "";
		if (querydata != null) {
			result = querydata;
			if (querydata.startsWith(".")) {
				result = "0" + querydata;
			}
			if (querydata.startsWith("-.")) {
				result = querydata.replaceFirst("-.", "-0.");
			}
			if (querydata.contains("\"")) {
				result = querydata.replace("\"", "");
			}
		}
		return result;
	}

	/**
	 * 获取异常代码行号
	 * @param thread
	 * @return
	 */
	public static String getLineNo(Thread thread) {
		return "[" + thread.getStackTrace()[2].getClassName() + ":" + thread.getStackTrace()[2].getLineNumber() + "]";
	}
	
	/**
	 * 转换指定格式(yyyyMMddHHmmss)时间字符串为Date时间
	 * @param time 时间字符串
	 * @return
	 * @throws ApiException
	 */
	public static Date getDate(String time) throws ApiException {
		Date date = null;
		try {
			date = getSdf(ymdhmisFmt).parse(time);
		} catch (ParseException e) {
			throw new ApiException(ErrorMessageDef.err_service_exception,
					"Cannot change time from string to date!" + time);
		}
		return date;
	}

	/**
	 * 判断某个参数是否是不需要检查的参数
	 * 
	 * @return
	 */
	public static boolean ifParamExcept(String exceptKey, String value) {
		int index = exceptKey.indexOf(value);
		if (index >= 0) {
			return true;
		} else {
			return false;
		}	
	}

	/**
	 * 将固定参数添加到keyValues中
	 * 
	 * @param kvParams
	 * @param fixedValues
	 */
	public static void addFixedValue(HashMap<String, String> kvParams, Map<String, String> fixedValues) {
		if (fixedValues != null && fixedValues.size() > 0) {
			Iterator<Map.Entry<String, String>> iter = fixedValues.entrySet().iterator();
			while (iter.hasNext()) {
				Map.Entry<String, String> entry = iter.next();
				String key = entry.getKey().toUpperCase();
				String value = entry.getValue();
				kvParams.put(key, value);
			}
		}
	}

	/**
	 * 根据输入的columnNames,将用户输入的字段中与默认字段FILE_NAME,FORMAT,FILE_SIZE,FILE_URL相重复的去除
	 * 并且把序号存入一个list中
	 * 
	 * @param columnNames
	 * @return
	 */
	public static Object[] getFileInfoHeader(String columnNames) {
		int L_N = 4;
		Object[] objects = new Object[2];
		String[] splits = columnNames.split(",");
		String header = "FILE_NAME,FORMAT,FILE_SIZE,FILE_URL";
		ArrayList<Integer> indexes = new ArrayList<Integer>();
		for (int i = 4; i < splits.length; i++) {
			//2021-06-24 clq 去掉过滤相同要素的数据 
			header = header + "," + splits[i];
			indexes.add((i - L_N));
//			if (header.indexOf(splits[i].toUpperCase()) >= 0) {
//				continue;
//			} else {
//				header = header + "," + splits[i];
//				indexes.add((i - L_N));
//			}
		}
		objects[0] = header;
		objects[1] = indexes;
		return objects;
	}

	/**
	 * 模式资料检索式，如果遇到输入要素为CPE0001，需要将其转换成CPE* 和 0001两个字段
	 * 
	 * @param fsctele
	 * @return
	 */
	public static String[] getFscteleTransForm(String fsctele) {
		String[] fscteles = null;
		if (Character.isDigit(fsctele.charAt(fsctele.length() - 1))) {
			fscteles = new String[2];
			int index = fsctele.length() - 2;
			while (Character.isDigit(fsctele.charAt(index))) {
				index--;
			}
			fscteles[0] = fsctele.substring(0, index + 1) + "*";
			fscteles[1] = fsctele.substring(index + 1);
		}
		return fscteles;
	}

	/**
	 * 规范化路径
	 * 
	 * @param path 待规范化路径
	 * @return
	 */
	public static String normalizePath(String path) {
		// 将"\"替换为"/"，将连续多个"/"替换为一个"/"，将一个或空格替换"_",为去掉尾部的"/"
		if (path == null) { // 健壮性
			return "";
		}
		path = path.replaceAll("\\\\+", "/");// 将一个或多个\替换为一个/
		path = path.replaceAll("/{2,}", "/");// 将2个或2个以上的/替换为一个/
		path = path.replaceAll("\\s+", "_");// 将1个或多个空格替换为下划线
		if (path.endsWith(".")) { // 如果结尾是"."，则去掉，因为File.getParentFile().getAbsolutePath()以"."结尾
			path = path.substring(0, path.length() - 1);// 去掉字符串结尾的"/"
		}
		if (path.endsWith("/")) {// 如果结尾是"/"，执行至此只可能有一个结尾/
			path = path.substring(0, path.length() - 1);// 去掉字符串结尾的"/"
		}
		return path;
	}

	/**
	 * 如果文件路径中包含系统环境变量，替换为相应的值
	 * 
	 * @param path
	 * @return
	 */
	public static String getFilePath(String path) {
		String result = "";
		if (path != null && path.length() > 0) {
			int index = path.indexOf("{");
			// 如果路径中包含{API_HOM},表示环境变量取值
			if (index >= 0) {
				int end = path.indexOf("}");
				String sysParam = path.substring(index + 1, end);
				result = normalizePath(path.replace("{" + sysParam + "}", normalizePath(System.getenv(sysParam))));
			} else {
				result = normalizePath(path);
			}
		}
		return result;
	}

	public static String generateSessionId(String userId, long requestTime) {
		return userId + getSdf(dhmisFmt).format(new Date(requestTime));
	}

	/**
	 * 获取时间字符串
	 * 
	 * @param dateFmt YYYYMMddHHmmss
	 * @param times
	 * @return
	 */
	public static String getTimeString(String dateFmt, long times) {
		return getSdf(dateFmt).format(new Date(times));
	}

	/**
	 * 获取指定时间的字符格式
	 * 
	 * @param dateFormat 时间格式 yyyyMMddHHmmss,yyMMddHH
	 * @return
	 */
	public static String getDateByFmt(Date date, String dateFormat) {
		return getSdf(dateFormat).format(date);
	}

	/**
	 * 
	 * @param dateFormat 时间格式 yyyyMMddHHmmss
	 * @return
	 */
	public static String getSysDate(String dateFormat) {
		return getSdf(dateFormat).format(new Date());
	}

	/**
	 * 
	 * @param time 时间，必须为yyyymmddhhmmss
	 * @param type C 字符，N数字，D日期
	 * @param format D、N不用填
	 * @return
	 * @throws ApiException
	 */
	public static String timesFormat(String time, String type, String format) {
		String result = time;
		Date date;
		try {
			date = CommonHelper.getDate(time);
		} catch (ApiException e) {
			e.printStackTrace();
			date = new Date();
		}
		if (type.equalsIgnoreCase("C")) {
			result = "'" + CommonHelper.getDateByFmt(date, format) + "'";
		} else if (type.equalsIgnoreCase("N")) {
			result = time;
		} else if (type.equalsIgnoreCase("D")) {
			result = "'" + CommonHelper.getDateByFmt(date, "yyyy-MM-dd HH:mm:ss") + "'";
		}

		return result;
	}

	/**
	 * 得到第二天00时00分00秒的long times
	 * 
	 * @return
	 */
	public static long getTomorrowTime() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, 1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE,0);
		cal.set(Calendar.SECOND,0);
		cal.set(Calendar.MILLISECOND, 0);
		return cal.getTimeInMillis();
	}

	/**
	 * 获取输入时间到当前时间相差的天数
	 * @param date 输入时间，格式yyyyMMddHHmmss
	 * @return
	 * @throws ApiException
	 */
	public static long getDiffDays(String date) throws ApiException {
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
		Date sdate = null;
		long day=0;
		try {
			sdate = df.parse(date);
			Date now = new Date();
			long timeInterval = now.getTime() - sdate.getTime();
			day = timeInterval / (24 * 60 * 60 * 1000);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return day;
	}

	/**
	 * 获取开始结束时间的时间间隔，单位毫秒
	 * @param startDate 开始时间
	 * @param endDate 结束时间
	 * @return
	 * @throws ApiException
	 */
	public static long getDiffDays(String startDate, String endDate) throws ApiException {
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
		Date sdate = null;
		Date edate = null;
		try {
			sdate = df.parse(startDate);
			edate = df.parse(endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		long timeInterval = edate.getTime() - sdate.getTime();
		return timeInterval;
	}

//	public static void main(String[] args) throws ApiException {
//
//	}
}

package com.zhwy.zhongchuang.helper;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

//import sun.misc.BASE64Decoder;
//import sun.misc.BASE64Encoder;

public class URLEncrypt {

	/**
	 * 加密String明文输入,String密文输出
	 */
	public static String getEncryptString(String strContent) {
		List<String> pathlist = new ArrayList<>();
		pathlist.add(strContent);
		WriteFileHelper.testFilepath(pathlist);
		byte[] byteMing = null;
		String strMi = "";
		//BASE64Encoder base64en = new BASE64Encoder();
		try {
			byteMing = strContent.getBytes("UTF-8");
			strMi = new String(Base64.getEncoder().encode(byteMing));
//			strMi = base64en.encode(byteMing);
//			strMi = URLEncoder.encode(strMi, "UTF-8");
		} catch (Exception e) {
			throw new RuntimeException("Error encrypt String. Cause: " + e);
		} finally {
			//base64en = null;
			byteMing = null;
		}
		return strMi;
	}

	/**
	 * 解密 以String密文输入,String明文输出
	 * 
	 * @param strMi
	 * @return
	 */
	public static String getDescryptString(String strMi) {
		//BASE64Decoder base64De = new BASE64Decoder();
		byte[] byteMing = null;
		String strMing = "";
		try {
			// strMi = URLDecoder.decode(strMi, "UTF-8");
			//byteMing = base64De.decodeBuffer(strMi);
			byteMing = Base64.getDecoder().decode(strMi.getBytes());
			strMing = new String(byteMing, "UTF-8");
		} catch (Exception e) {
			throw new RuntimeException("Error descrypt string. Cause: " + e);
		} finally {
			//base64De = null;
			byteMing = null;
		}
		return strMing;
	}

	/**
	 * 解密 以String密文输入,String明文输出
	 * 
	 * @param strMi
	 * @return
	 */
	public static String getDescryptURLString(String strMi) {
		//BASE64Decoder base64De = new BASE64Decoder();
		byte[] byteMing = null;
		String strMing = "";
		try {
			strMi = URLDecoder.decode(strMi, "UTF-8");
			//byteMing = base64De.decodeBuffer(strMi);
			byteMing = Base64.getDecoder().decode(strMi.getBytes());
			strMing = new String(byteMing, "UTF-8");
		} catch (Exception e) {
			throw new RuntimeException("Error descrypt string. Cause: " + e);
		} finally {
			//base64De = null;
			byteMing = null;
		}
		return strMing;
	}

//	public static void main(String args[]) throws UnsupportedEncodingException {
//		String str1 = "L3NwYWNlL2NpbWlzc19CQUJKL2RhdGEvbWV0ZGIvcmFkYTIvRE9SX0wyX1VGTVQvMjAxNDEwMTAv%0AWjkwMTAvUkFEQV9DSE5fRE9SX0wyX08tWjkwMTAtU0EtQ0FQLTIwMTQxMDEwMDAwMDAwLmJpbi5i%0AejI%3D";
//		str1 = "MTIzcXdlUVdFIUAjIW11c2lj";
//		// String str2 = URLEncrypt.getEncryptString(str1);
//		String deStr = URLEncrypt.getDescryptURLString(str1);
//		// //System.out.println("密文:" + str2);
//		// DES解密
//		System.out.println("明文:" + deStr);
//
//	}
}

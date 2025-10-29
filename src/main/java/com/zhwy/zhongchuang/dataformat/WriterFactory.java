package com.zhwy.zhongchuang.dataformat;


import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.helper.CommonHelper;
import com.zhwy.zhongchuang.util.ApiException;

public class WriterFactory {

	/**
	 * 
	 * @param dataFormat 格式html,json,text,spacetext,tabtext,csv,xml,jsonp
	 * @param callback 回调方法名
	 * @param ifcode2chn 是否转换为中文
	 * @param colummsChn 列中文名
	 * @param units 单位
	 * @return
	 * @throws ApiException
	 */
	public static DataWriterService getWriter(String dataFormat, String callback, boolean ifcode2chn, String colummsChn,
			String units) throws ApiException {
		if ((dataFormat != null) && (dataFormat.length() > 0)) {
			if (dataFormat.equalsIgnoreCase("html")) {
				return new HtmlWriterServiceImpl(ifcode2chn, colummsChn, units);
			}
			if (dataFormat.equalsIgnoreCase("json")) {
				return new JsonWriterServiceImpl(ifcode2chn, colummsChn, units);
			}
			if (dataFormat.equalsIgnoreCase("text") || dataFormat.equalsIgnoreCase("spacetext")) {
				return new TextWriterServiceImpl(" ");
			}
			if (dataFormat.equalsIgnoreCase("tabtext")) {
				return new TextWriterServiceImpl("	");
			}
			if (dataFormat.equalsIgnoreCase("commatext")) {
				return new TextWriterServiceImpl(",");
			}
			if (dataFormat.equalsIgnoreCase("xml")) {
				return new XmlWriterServiceImpl(ifcode2chn, colummsChn, units);
			}
			if ("jsonp".equalsIgnoreCase(dataFormat)) {
				return new JsonpWriterServiceImpl(callback, ifcode2chn, colummsChn, units);
			}
			if (dataFormat.equalsIgnoreCase("csv")) {
				return new CsvWriterServiceImpl();
			}
			if (dataFormat.equalsIgnoreCase("music")) {
				return new MusicWriterServiceImpl();
			}
			throw new ApiException(ErrorMessageDef.err_invalid_parameter, "no data format type:" + dataFormat,
					CommonHelper.getLineNo(Thread.currentThread()));
		} else {
			throw new ApiException(ErrorMessageDef.err_missing_parameter, "no data format type:" + dataFormat,
					CommonHelper.getLineNo(Thread.currentThread()));
		}
	}
}

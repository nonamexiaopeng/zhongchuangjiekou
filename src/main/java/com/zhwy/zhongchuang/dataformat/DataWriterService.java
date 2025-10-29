package com.zhwy.zhongchuang.dataformat;

import com.zhwy.zhongchuang.base.RetArray2D;
import com.zhwy.zhongchuang.base.RetFilesInfo;
import com.zhwy.zhongchuang.base.RetGridArray2D;
import com.zhwy.zhongchuang.base.RetGridScalar;
import com.zhwy.zhongchuang.util.ApiException;

/**
 * 数据结构结果格式化服务
 * 
 * @author xuyj
 * @CreateTime 2016-04-08
 */
public interface DataWriterService {

	/**
	 * 二维数据对象字符串格式化方法
	 * 
	 * @param retArray2D
	 * @param columnNames 要素名列表，不同之间用逗号分开
	 * @return
	 * @throws ApiException
	 */
	public String generateRetArray2D(RetArray2D retArray2D, String columnNames) throws ApiException;

	/**
	 * 网格数据对象字符串格式化方法
	 * 
	 * @param retGrid2D 网格数据
	 * @param columnNames 要素名列表，不同之间用逗号分开
	 * @return
	 * @throws ApiException
	 */
	public String generateRetGrid2D(RetGridArray2D retGrid2D, String columnNames) throws ApiException;

	/**
	 * 文件信息对象字符串格式化方法
	 * 
	 * @param retFiles 文件列表结果
	 * @param columnNames 要素名列表，不同之间用逗号分开
	 * @return 字符串
	 * @throws ApiException
	 */
	public String generateRetFile(RetFilesInfo retFiles, String columnNames) throws ApiException;
	
	/**
	 * 多维网格数据对象字符串格式化方法
	 * @param ret 多维格点数据结果
	 * @param columnNames 列名字符串
	 */
	public String generateRetGrid3D(RetGridScalar ret, String columnNames) throws ApiException;
}

package com.zhwy.zhongchuang.helper;

import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.base.FileInfo;
import com.zhwy.zhongchuang.util.ApiException;
import com.zhwy.zhongchuang.util.ConfigHelper;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WriteFileHelper {
//	private static Logger logger = LoggerFactory.getLogger(WriteFileHelper.class.getName());
	private final static String TEMP_FILE = ConfigHelper.getProperty("api.file.temp");
	/* save as fileurl */
	private final static String SAVEAS_URL_CONTENT = ConfigHelper.getProperty("meta.tempurl.prefix").trim();
	// 20160117 xuyj
	private final static String URL_CONTENT_FMT = ConfigHelper.getProperty("meta.fileurl.prefix").trim();

	private final static String SYSTEM_SEPERATOR = System.getProperty("file.separator");
	
	/**
	 * 写数据文件，并拼写URL
	 * 
	 * @param subDir 用户名作为子目录
	 * @param downloadServer 服务地址
	 * @param savePath 存储路径+文件名
	 * @param content 文件内容
	 * @return
	 * @throws ApiException
	 */
	public static FileInfo writeDataToFile2(String subDir, String savePath, String content) throws ApiException {
		String serverURL = "";
		String fileName = "";
		String suffix = "";
		int index = savePath.lastIndexOf("/");
		FileInfo fileinfo = new FileInfo();
		if (index >= 0) {
			fileName = savePath.substring(index + 1).trim();
		} else {
			index = savePath.lastIndexOf("\\");
			if (index >= 0)
				fileName = savePath.substring(index + 1).trim();
			else
				fileName = savePath.trim();
		}
		index = fileName.indexOf(".");
		if (index > 0) {
			suffix = fileName.substring(index + 1);
		}
		fileinfo.setFileName(fileName);
		fileinfo.setSavePath(savePath);
		// fileinfo.setFileUrl(ConfigHelper.getProperty("meta.tempurl.prefix")
		// + "/" + subDir + "/" + fileName);
		serverURL = SAVEAS_URL_CONTENT;

		long timeflag = System.currentTimeMillis();
		// 添加一个文件标识号
//		fileinfo.setFileUrl(serverURL// URL_CONTENT
//				+ URLEncrypt.getEncryptString(
//						TEMP_FILE + SYSTEM_SEPERATOR + subDir + SYSTEM_SEPERATOR + fileName + "." + timeflag)
//				+ "&userId=" + session.getUserId() + "&pwd=" + session.getPwd() + "&serviceNodeId="
//				+ session.getServiceNodeId());
		//获取sign
		String encryptFileName = URLEncrypt.getEncryptString(
				TEMP_FILE + SYSTEM_SEPERATOR + subDir + SYSTEM_SEPERATOR + fileName + "." + timeflag);
		

		String fileUrl = serverURL + encryptFileName;
		fileinfo.setFileUrl(fileUrl);
		fileinfo.setSize(content.getBytes().length);
		fileinfo.setSuffix(suffix);
		// 保存带时间标签的文件名
		saveFile(subDir, fileName + "." + timeflag, content);
		return fileinfo;
	}
	
	private static void saveFile(String subDir, String fileName, String content) throws ApiException {
		File file = createFile(subDir, fileName);
		// PrintWriter out = null;
		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter(file));
			bw.write(content);
			bw.flush();
			bw.close();
			// out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
			// out.print(content);
			// out.flush();
			// out.close();
		} catch (IOException e) {
			//  Auto-generated catch block
//			logger.info("Writer file content error!:" + file.getPath() + e.getMessage());
			throw new ApiException(ErrorMessageDef.err_file_notexist, "Writer file content error!:" + file.getPath());
		}
	}
	
	private static File createFile(String subDir, String fileName) throws ApiException {
		File file = null;
		String path = TEMP_FILE + SYSTEM_SEPERATOR + subDir;
		List<String> pathlist = new ArrayList<>();
		pathlist.add(path);
		testFilepath(pathlist);
		File f = new File(path);
		if (!f.exists()) {
			f.mkdirs();
		}
		// String fullname=path+SYSTEM_SEPERATOR+fileName;
		file = new File(f, fileName);
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException e) {
				//  Auto-generated catch block
				// e.printStackTrace();
//				logger.info("Can not make file:!" + path + SYSTEM_SEPERATOR + fileName);
				throw new ApiException(ErrorMessageDef.err_file_notexist,
						"Can not make file:!" + path + SYSTEM_SEPERATOR + fileName);

			}
		}
		return file;
	}
	
	public static int writeBytesToFile(String filename, byte[] content) {
		int ret = -1;
		CreatePath(filename);
		File f = new File(filename);
		BufferedOutputStream out = null;
		try {
			out = new BufferedOutputStream(new FileOutputStream(f));
			out.write(content, 0, content.length);
			out.flush();
			ret = 0;
		} catch (FileNotFoundException e) {
			//  自动生成的 catch 块
			e.printStackTrace();
			ret = -1;
		} catch (IOException e) {
			//  自动生成的 catch 块
			e.printStackTrace();
			ret = -1;
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (Exception e) {
					//  handle exception
					e.printStackTrace();
				}
			}
		}
		return ret;

	}

	/**
	 * 重命名文件
	 * 
	 * @param sourcename
	 *            原始文件,包含路径
	 * @param targetname
	 *            目标文件
	 * @return
	 */
	public static int renameFile(String sourcename, String targetname) {
		int ret = 0;
		// //路径+app_upload+临时文件名
		// String temp_path=TEMP_FILE;
		// if(temp_path.endsWith("app01")||temp_path.endsWith("app02")||temp_path.endsWith("app03")||temp_path.endsWith("app04"))
		// {
		// temp_path=temp_path.substring(0, temp_path.length()-5);
		// }
		List<String> pathlist = new ArrayList<>();
		pathlist.add(targetname);
		pathlist.add(sourcename);
		String sourceFullname = sourcename;
//		logger.info(sourceFullname);
		testFilepath(pathlist);
		File f = new File(sourceFullname);
		File f2 = new File(targetname);
		String dir = CreatePath(targetname);
		try {
			// 复制文件
			if (copyFile(f, f2)) {
				ret = 0;
				// 删除元文件
				f.delete();
			} else
				ret = -1;
		} catch (Exception e) {
//			logger.error("rename file exception detail:" + e.getMessage());
			// e.printStackTrace();
			// 复制文件失败，返回-1，记录回滚
			ret = -1;
		}
		return ret;
	}
	/**
	 * 校验文件路径
	 * @param strarry
	 */
	public static void testFilepath(List<String> strarry) {
    	String nametest = "[\\\\:*<>?|]";
    	Pattern pattern = Pattern.compile(nametest);
    	for (String string : strarry) {
    		Matcher matcher = pattern.matcher(string);
    		if(matcher.find()) {
        		throw new RuntimeException("文件路径非法!"+string);
        	}
    		if(string.contains("..")||string.contains("./")) {
    			throw new RuntimeException("文件路径非法!"+string);
    		}
		}
    }
	
	public static void testFilepath(String filename) {
		String nametest = "[\\\\:*<>?|]";
    	Pattern pattern = Pattern.compile(nametest);
    		Matcher matcher = pattern.matcher(filename);
    		if(matcher.find()) {
        		throw new RuntimeException("文件路径非法!"+filename);
        	}
    		if(filename.contains("..")||filename.contains("./")) {
    			throw new RuntimeException("文件路径非法!"+filename);
    		}
	}

	private static String CreatePath(String filename) {
		List<String> pathlist = new ArrayList<>();
		pathlist.add(filename);
		testFilepath(pathlist);
		String dir = "";
		File f = new File(filename);
		String path = filename;
		if (filename.endsWith("/") || filename.endsWith("\\")) {
			dir = filename;
		} else {
			path = f.getParent();
			dir = path;
		}

		File f2 = new File(path);
		if (!(f2.exists())) {
			f2.mkdirs();
		} else {
			//// System.out.println(filename + "not exists");
		}
		return dir;

	}

	private static boolean copyFile(File sfile, File tfile) throws Exception {
		boolean ret = false;
		long time1 = System.currentTimeMillis();
		int length = 2097152;
		List<String> pathlist = new ArrayList<>();
		FileInputStream in = new FileInputStream(sfile);
		FileOutputStream out = new FileOutputStream(tfile);
		FileChannel inC = in.getChannel();
		FileChannel outC = out.getChannel();
		ByteBuffer b = null;
		while (true) {
			if (inC.position() == inC.size()) {
				inC.close();
				outC.close();
				ret = true;
				break;
			}
			if ((inC.size() - inC.position()) < length) {
				length = (int) (inC.size() - inC.position());
			} else
				length = 2097152;
			b = ByteBuffer.allocateDirect(length);
			inC.read(b);
			b.flip();
			outC.write(b);
			outC.force(false);
		}
		in.close();
		out.close();
		long time2 = System.currentTimeMillis();
//		logger.info("copy file cost:" + (time2 - time1) + "ms");
		return ret;

	}

	/**
	 * 删除文件
	 * 
	 * @param filename
	 * @return
	 */
	public static boolean deleteFile(String filename) {
		List<String> pathlist = new ArrayList<>();
		pathlist.add(filename);
		testFilepath(pathlist);
		boolean b = false;
		File f = new File(filename);

		if (f != null) {
			b = f.delete();
		}
		return b;
	}

	public static void writeBlod(String filename, InputStream bis) throws IOException {
		testFilepath(filename);
		// 这是操作Clob、Blob等对象的第二种方法，也是最自然的用法
		OutputStream os = new FileOutputStream(filename);
		// 用于将数据库中的Blob存放到目前目录的filename文件中
		int b = bis.read(); // 以下就是象操作其它java字节流一样操作了
		while (b != -1) {
			os.write((char) b);
			b = bis.read();
		}
		os.flush();
		os.close();
		bis.close();
	}

	

	
}

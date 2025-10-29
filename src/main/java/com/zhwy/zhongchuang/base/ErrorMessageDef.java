package com.zhwy.zhongchuang.base;

public class ErrorMessageDef {

	/*	返回码类型	中文描述
	1	0	成功
	2	1	用户验证失败
	3	2	接口与资料不匹配
	4	3	参数错误
	5	4	没有访问权限
	6	5	单次请求范围过大
	7	6	数据库连接错误
	8	7	数据库操作错误
	9	8	文件错误
	10	9	服务端处理异常
	11	10	其他错误
	*/

    /** 调用成功 */
    public static final int query_success = 0;
    /** 没有获取到数据（数据库中无数据）*/
    public static final int query_success_no_record = -1;
    /** 没有获取到数据,发送归档回取请求*/
    public static final int query_success_do_retrive = -2;

    /** 用户名缺失 */
    public static final int err_missing_user = -1001;
    /** 用户名不正确 */
    public static final int err_invalid_user = -1002;
    /** 密码缺失 */
    public static final int err_missing_password = -1003;
    /** 密码错误 */
    public static final int err_invalid_password = -1004;
    /** 用户有效期过期 */
    public static final int err_out_userexpire_control = -1005;
    /** 用户未通过认证 */
    public static final int err_failed_audit_user = -1006;
    /** apiKey不存在 */
    public static final int err_missing_apikey = -1007;
    /** 用户单位未配置*/
    public static final int err_user_deptment_not_configured = -1008;
    /** 用户业务类型未配置*/
    public static final int err_user_application_type_not_configured = -1009;

    /** 接口名不正确 */
    public static final int err_interfaceid = -2001; //接口错误
    /** 资料代码不正确 */
    public  static final int err_datacode = -2002; //datacode错误


    /** 参数赋值错误[包含要素值不存在，要素赋值错误] */
    public  static final int err_invalid_parameter = -3001; //参数无效
    /** 参数缺失[接口中需要该参数但是，用户未输入] */
    public  static final int err_missing_parameter = -3002; //参数缺失
    /** 参数多余或未定义[接口中不需要该参数，但用户输入] */
    public static final int err_unallowed_parameter = -3003; //参数禁止

    /** 没有访问该数据的权限 */
    public static final int err_no_access_control = -4001; //不能访问该资料
    /** 没有访问历史数据的权限  */
    public static final int err_no_history_control = -4002;//不能访问历史资料
    /** 超出数据访问时间范围 */
    public static final int err_extend_availabe_time_control = -4003;
    /** 用户IP不合法 */
    public static final int err_ip_refused = -4004;
    /** 用户IP不合法 */
    public static final int err_application_pool_not_config = -4005;
    /** 服务类型错误 */
    public static final int err_service_type = -4007;
    /** 台站不在范围内 */
    public static final int err_out_station_control = -4008;
    /** 要素不在范围内 */
    public static final int err_out_element_control = -4009;
    /** 要素不在范围内 */
    public static final int err_out_adminCode_control = -4010;
    /** 未开通省际访问权限*/
    public static final int err_remote_server_share = -4011;

//	/** 日访问数超上限 */
//	public static final int err_out_dayaccess_control = -4006;
//	/** 超出日期限制  */
//	public static final int err_no_datadate_control = -4007;



    /** 检索时间跨度超过范围 */
    public static final int err_time_exceed_range = -5001;
    /** 检索的时间离散点个数超出限制 */
    public static final int err_time_exceed_count = -5002;
    /** 分钟检索次数超过阈值 */
    public static final int err_traffic_minutes_outofrange = -5003;
    /** 每小时检索次数超过阈值 */
    public static final int err_traffic_hour_outofrange = -5004;
    /** 每日检索次数超过阈值 */
    public static final int err_traffic_day_outofrange = -5005;
    /** 服务类型受限 */
    public static final int err_service_type_limit = -5007;
    /** 提交数据记录超过限制 */
    public static final int err_records_exceed_count = -5008;

    //数据库相关异常
    /** 数据库连接失败,服务器无法连接 */
    public static final int err_connect_refused = -6001;
    /** 数据库SQL操作错误 */
    public static final int err_sqloperation_exception = -7001;

    /** 没有检索到数据 */
    public static final int err_not_indb_exception = -8001;
    /** 文件不存在 */
    public static final int err_file_notexist = -8002;
    /** 格点写入数据类型不正确 */
    public static final int err_grid_write_datatype = -8003;
    /** 写入指定格点数据时，数据数组、下标数组、格点数3个参数值不一致 */
    public static final int err_grid_write_array_size = -8004;
    /** 格点数据格式化实现类初始化失败 */
    public static final int err_grid_dataformat_class_init = -8005;
    //	public static final int err_grid_array_size = -8003;// :"需要写入的Data数组长度与模式所定义的长度不吻合，无法写入。";
//	public static final int err_grid_write_array_size = -8004;// :"写入指定格点数据时，数据数组、下标数组、格点数3个参数值不一致";
//	public static final int err_grid_netcdf_not_config = -8005;// NetCDF模式没有配置在
    public static final int err_file_is_locked = -8006; // 文件锁住
    public static final int err_file_cannot_read = -8007; // 文件不能读
    public static final int err_file_cannot_write = -8008; // 文件不能写
    public static final int err_file_read_err = -8009; // 读取格点文件出错
    public static final int err_file_write_err = -8010; // 写入格点文件出错
    public static final int err_redundant_ncfile_exist = -8011; // NetCDF模式写入时查找多个文件，不能确定写哪个
    /** 站点不存在 */
    public static final int err_station_notexist = -8012;


    public static final int err_grid_nwp_client_load = -9001; // "加载参数文件NWP_Client.xml失败。";
    public static final int err_grid_parse_msg = -9002;// 解析用户指令错误
    public static final int err_grid_socket_read = -9003;// :"读取socket数据出错。";
    public static final int err_grid_socket_write = -9004;// "写入socket数据出错。";
    public static final int err_grid_data_Numerical = -9005;//
    //	public static final int err_grid_data_default_value = -9005;// "所需要的数据全为缺测值-999.9。";
    public static final int err_generalapi_init = -9006; // 通用接口初始化失败
    public static final int err_keyvalue_init = -9007; // 服务端参数处理逻辑失败
    public static final int err_pool_hasnot_serviceable_server = -9008;  //应用池中没有可服务的服务器

    // 服务端其他异常
    public static final int err_other_exception = -10001;
    public static final int err_service_exception = -10002;
    //重现期算法异常
    public static final int err_service_returnperiod_notInt= -20001;
    public static final int err_service_returnperiod_tianQingErr= -20002;
    public static final int err_service_returnperiod_dataSizeErr= -20003;

    /**
     * 获得错误代码的详细说明信息
     * @param errCode
     * @return
     */
    public static String getMsg(int errCode)
    {
        String retStr = "";
        switch (errCode) {
            case ErrorMessageDef.query_success:
                retStr = "";
                break;
            case ErrorMessageDef.query_success_no_record:
                retStr = "query success , but no record in database";
                break;
            default:
                retStr = "";
        }
        return retStr;
    }
}

package com.zhwy.zhongchuang.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.zhwy.zhongchuang.base.ErrorMessageDef;
import com.zhwy.zhongchuang.base.MusicServiceBase;
import com.zhwy.zhongchuang.base.RequestInfo;
import com.zhwy.zhongchuang.base.RetArray2D;
import com.zhwy.zhongchuang.bean.Cma;
import com.zhwy.zhongchuang.dataformat.WriterFactory;
import com.zhwy.zhongchuang.util.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;


//重现期
@Service("statResearchMaxSurfReturnPeriod")
public class statResearchMaxSurfReturnPeriodImpl extends MusicServiceBase {
    @Value("${config.tianQing.userName}")
    String userName;
    @Value("${config.tianQing.passWord}")
    String passWord;
    /**
     * 查询数据，并根据指定格式返回参数
     */
    public String callAPI_to_serializedStr(HashMap<String, String> params, String dataFormat) throws Exception {
        String result = null;
        String staIds = params.get("staIds");//站号
        String element = params.get("element");//统计要素
        String startYear = params.get("startYear");//开始年
        String endYear = params.get("endYear");//结束年
        String cxq = params.get("cxq");//重现期


        if (null == element || null == staIds || null == endYear || null == startYear || null == cxq) {
            return "请检查参数！";
        }

        String requestParams = "staIds=" + staIds + "&" +
                "element=" + element + "&" +
                "startDate=" + endYear + "&" +
                "startYear=" + startYear + "&" +
                "endDate=" + cxq + "&";
        RetArray2D ret = null;
        //数据处理
        List<Map<String, Object>> resultData = new ArrayList<>();
        String[] elementsSplit = element.split(",");
        //        // 获取开始时间
        Long startTime = System.currentTimeMillis();
        Cma cmadaasManager = new Cma(userName, passWord);
        int cxqInt = 0;
        try {
            //如果重现值不为整数返回999999
            cxqInt = Integer.parseInt(cxq);
            //如果重现值小于等于1，赋值为2，因为重现期不能为 1 年。重现期表示事件在多少年内发生一次，因此最小值应为 2 年或更大
            if (cxqInt <= 1) {
                cxqInt = 2;
            }
        } catch (Exception e) {
            throw new ApiException(ErrorMessageDef.err_service_returnperiod_notInt,"重现值应为整数!");
        }
        //请求天擎接口
        JSONArray jsonArray = getJsonArray(cmadaasManager, staIds, startYear, endYear, element);
        if (jsonArray.size() == 0) {
            throw new ApiException(ErrorMessageDef.err_service_returnperiod_tianQingErr,"调取天擎年值数据失败!");
        }
        // 过滤出大于5000的值(缺测)并收集到一个List中
        JSONArray filteredJsonArray = new JSONArray();
        filteredJsonArray.addAll(
                jsonArray.stream()
                        .map(k -> (JSONObject) k)
                        .filter(k1 -> {
                            double v = Double.parseDouble(k1.getString(element));
                            return v < 5000;
                        })
                        .collect(Collectors.toList())
        );
        if (filteredJsonArray.size() < 30) {
            throw new ApiException(ErrorMessageDef.err_service_returnperiod_dataSizeErr,"选择年限范围过少，或含有较多缺测值，导致样本数量过少，最低要求30个样本!");
        } else {
            //按照年份 从小到大排序
            sortByYearASC(filteredJsonArray);
            List<Map<String, Object>> listMap = new ArrayList<>();
            for (int i = 0; i < filteredJsonArray.size(); i++) {
                JSONObject jsonObject = filteredJsonArray.getJSONObject(i);
                Map<String, Object> map = new HashMap<>();
                map.put("时间", jsonObject.getString("Year"));
                String value = jsonObject.getString(element);
                map.put("年值", value);
                map.put("要素", element);
                listMap.add(map);
            }
            //耿贝尔分布法
            double chongXianQiForgumbel = getChongXianQiForgumbel(listMap, cxqInt);
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("chongXianQiForgumbel", chongXianQiForgumbel);
            resultData.add(map);
        }
        String elementsChinese = "chongXianQiForgumbel";
        /* 将结果封装成转换格式所需的RetArray2D对象，
         * 其中，
         * RequestInfo为code等，
         * eElementNames是查询的字段，
         * datas是查询到的数据，查询的每一行数据封装成数组
         */
        //----------------------------
        ArrayList<String[]> datas = new ArrayList<>();
        resultData.forEach(map -> {
            Set<String> keySet = map.keySet();
            List<String> list = new ArrayList<>();
            keySet.forEach(str -> {
                Object mStr = map.get(str);
                String s = "";
                if (mStr != null) {
                    s = mStr.toString();
                }
                list.add(s);
            });
            // 将每行转成数组
            datas.add(list.toArray(new String[list.size()]));
        });

//        log.info("分装RetArray2D对象");
        ret = new RetArray2D();
        //设置返回编码
        RequestInfo info = new RequestInfo();
        // 设置code
        info.setErrorCode(0);
        // 设置message
        info.setErrorMessage("success");
        info.setRowCount(datas.size());
        info.setColCount(elementsSplit.length);
        info.setRequestParams(requestParams);
        // 设置请求开始时间
        info.setRequestTime(startTime);
        // 设置请求结束时间
        info.setResponseTime(System.currentTimeMillis());
        ret.setRequestInfo(info);
        // 查询字段
        ret.setElementNames(new String[]{"1", "V04003", "Q13305"});
        // 查询数据
        ret.setDatas(datas);
        // 字段个数
        ret.setCol(2);
        // 数据行数
        ret.setRow(resultData.size());
//        log.info("分装RetArray2D对象:{}", ret);
        result = WriterFactory.getWriter(dataFormat, null, false, null, null).generateRetArray2D(ret, elementsChinese);
//        log.info("返回转换后的字符串:{}", result);
        return result;
    }

    private static JSONArray getJsonArray(Cma cmadaasManager, String stationId, String startYear, String endYear, String obsv) throws Exception {
        Map<String, String> param = new HashMap<String, String>();
        param.put("dataCode", "SURF_CHN_MUL_YER");
        param.put("elements", "Year," + obsv);
        param.put("timeRange", "[" + startYear + "0101000000," + endYear + "0101000000]");
        param.put("staIds", stationId);
        param.put("interfaceId", "getSurfEleByTimeRangeAndStaID");//根据时间和站号
//        param.put("eleValueRanges","TEM_Max:(,9999);TEM_Min:(,9999)");
        param.put("orderBy", "Year:ASC");
        param.put("dataFormat", "json");
        String maxtemresulturl = cmadaasManager.getRestUrl(param);
        String jsonTemp = cmadaasManager.getresultdata(maxtemresulturl);
        JSONObject maxobject = JSON.parseObject(jsonTemp);
        JSONArray jsonArray = new JSONArray();
        if (maxobject.getString("DS") != null && !maxobject.getString("DS").equals("[]")) {
            jsonArray = JSONArray.parseArray(maxobject.getString("DS"));
        }
        return jsonArray;
    }

    private static void sortByYearASC(JSONArray jsonArray) {
        List<JSONObject> jsonList = new ArrayList<>();
        for (int i = 0; i < jsonArray.size(); i++) {
            jsonList.add(jsonArray.getJSONObject(i));
        }
        Collections.sort(jsonList, new Comparator<JSONObject>() {
            @Override
            public int compare(JSONObject o1, JSONObject o2) {
                return o1.getString("Year").compareTo(o2.getString("Year"));
            }
        });
    }

    //耿贝尔
    public static double getChongXianQiForgumbel(List<Map<String, Object>> listmap, int chongXianQi) {
        double[] li = new double[listmap.size()];
        double[] M = new double[listmap.size()];

        // 将年值转换为 double
        for (int i = 0; i < listmap.size(); i++) {
            li[i] = Double.parseDouble(listmap.get(i).get("年值").toString());
            M[i] = i + 1;
        }
        BigDecimal bg;

        // 使用传入的重现期计算 Gumbel 分布参数
        double[] x = li;
        double[] temp = BubbleSort(x, "asc");
        int N = li.length;
        double[] x_temp = new double[M.length];
        double[] y_temp = new double[M.length];
        double[] y = new double[M.length];

        for (int i = 0; i < M.length; i++) {
            x_temp[i] = -Math.log(-Math.log((M[i] / (N + 1))));
            y[i] = -Math.log(-Math.log(1 - M[i] / (N + 1)));
            y_temp[i] = x_temp[i];
        }

        // 计算均值和方差
        double ave_x = GetAvgValue(temp);
        double dVar = 0;
        for (int i = 0; i < x.length; i++) {
            dVar += (x[i] - ave_x) * (x[i] - ave_x);
        }
        double s_x = Math.sqrt(dVar / x.length);

        double ysum = 0.00;
        for (int i = 0; i < y.length; i++) {
            ysum += y[i];
        }
        double ave_y = ysum / y.length;

        double y_dVar = 0;
        for (int i = 0; i < y.length; i++) {
            y_dVar += (y[i] - ave_y) * (y[i] - ave_y);
        }
        double s_y = Math.sqrt(y_dVar / y.length);

        // 计算 Gumbel 分布的参数 a 和 u
        double a = s_x / s_y;
        double u = ave_x - s_x / s_y * ave_y;

        // 根据传入的概率值计算重现期对应的值
        double xp = u - a * Math.log(-Math.log(1.0 / chongXianQi));
        bg = new BigDecimal(xp);
        xp = bg.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue(); // 保留两位小数
        return xp;
    }

    /// <summary>
    /// 求数组的平均值
    /// </summary>
    /// <param name="arrValue"></param>
    /// <returns></returns>
    public static double GetAvgValue(double[] arrValue) {
        double sum = 0;
        double num = 0;
        double avg = 0;
        if (arrValue != null && arrValue.length > 0) {
            for (int i = 0; i < arrValue.length; i++) {
                if (null != String.valueOf(arrValue[i])) {
                    sum = sum + arrValue[i];
                    num = num + 1;
                }
            }
            if (num > 0) {
                avg = sum * 1.0 / num;
            }
        }
        return avg;
    }

    public static double[] BubbleSort(double[] array, String order) {

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (order.equals("asc")) {
                    if (array[j] > array[j + 1]) {
                        double temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                } else if (order.equals("desc")) {
                    if (array[j] < array[j + 1]) {
                        double temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                }
            }
        }

        return array;
    }
}

package com.zhwy.zhongchuang.util;

import lombok.Getter;

@Getter
public enum DataBaseColsEnum {
    Station_Id_C("区站号(字符)", "V01300"),
    TEM_Avg("平均气温", "V12001_701"),
    TEM_Max("最高气温", "V12011"),
    TEM_Min("最低气温", "V12012"),
    WIN_S_2mi_Avg("平均2分钟风速", "V11291_701"),
    WIN_S_Inst_Max("极大风速", "V11046"),
    Datetime("资料时间", "D_DATETIME"),
    PRE_Time_2020("降水量20-20", "V13305"),
    SSH("日照时数(直接辐射计算值)", "V14032"),
    PRE_Max_1h("一小时最大降水量", "V13302_01"),
    Rain("雨", "V20302_060"),
    GaWIN("大风", "V20302_015"),
    Hail("冰雹", "V20302_089"),
    Fog("雾", "V20302_042"),
    Snow("雪", "V20302_070"),
    FlDu("浮尘", "V20302_006"),
    SaSt("沙尘暴", "V20302_031"),
    FlSa("扬沙", "V20302_007"),
    Mist("轻雾", "V20302_010"),
    Haze("霾", "V20302_005"),
    GSS("积雪", "V20302_016"),
    Year("年", "V04001"),
    Month("月", "V04002"),
    Day("日", "V04003"),
    大于("(", ">"),
    小于(")", "<"),
    大于等于("[", ">="),
    小于等于("]", "<="),


    RainstormStand("暴雨发生站点数", ""),
    RainstormDay("暴雨发生站日数", ""),
    HazeStand("霾发生站点数", ""),
    HazeDay("霾发生日数", ""),
    SandDustDay("沙尘发生日数", ""),
    SandDustStand("沙尘发生站点数", ""),
    FogDay("大雾发生日数", ""),
    FogStand("大雾发生站点数", ""),
    BigWinDay("大风发生日数", ""),
    BigWinStand("大风发生站点数", ""),
    HailDay("冰雹发生日数", ""),
    HailStand("冰雹发生站点数", ""),
    SnowDay("雪发生日数", ""),
    SnowStand("雪发生站点数", ""),
    MaxNoSSHDay("最长连续无日照日数", ""),
    MaxRainDay("最长连续降水日数", ""),
    MaxNoRainDay("最长连续无降水日数", ""),
    MaxHighTempDay("最长连续高温日数", ""),
    HighTempDay("高温发生日数", ""),
    HighTempStand("高温发生站点数", ""),
    CurrentYearDate("当年日值", ""),
    TheEarliestHistoryDate("历史最早日值", ""),
    HistoryIsTheLatestDate("历史最晚日值", ""),

    Station_Id_Count("站数", ""),
    ExtremeCoiledRainDay("极端连续日数", ""),
    HistoryExtremeCoiledRainDay("历史极端连续降水日数", ""),
    HistoryExtremeCoiledRainBeginDay("历史极端连续降水日数开始日期", ""),
    ExtremeCoiledDiWenDay("极端连续低温日数", ""),
    HistoryExtremeCoiledDiWenDay("历史极端连续低温日数", ""),
    HistoryExtremeCoiledDiWenBeginDay("历史极端连续低温日数开始日期", ""),
    YuZhi("阈值", ""),
    ExtremeGrade("极端等级", ""),
    FirstSnowDay("初雪日", ""),
    HistoryMinFirstSnowDay("历史最早初雪日", ""),
    HistoryMaxFirstSnowDay("历史最晚初雪日", ""),
    ExtremeRainDay("极端降水天数", ""),
    FirstExtremeDate("第一次极端降水/低温/高温日期", ""),
    HistoryExtremeRainDay("历史第一次极端降水日期", ""),
    HistoryFirstExtremeDate("历史第一次极端降水日期", ""),
    DayExtremeRain("日降水量极值", ""),
    ChongXianQi("重现期", ""),
    HistoryMaxExtremeRain("历史最高日降水量极值", ""),
    HistoryMaxExtremeRainDate("历史最高日降水量出现日期", ""),
    Date("日期", ""),
    Day3ExtremeRain("3日降水量极值", ""),
    HistoryDay3ExtremeRain("历史3日降水量极值", ""),
    HistoryDay3ExtremeRainDate("历史3日降水量极值日期", ""),
    DayExtremeCoiledRain("极端连续降水量", ""),
    HistoryDayDayExtremeCoiledRain("历史极端连续降水量", ""),
    HistoryDay3DayExtremeCoiledRainDate("历史极端连续降水量日期", ""),
    AvgHistoryFirstSnowDay("历年平均降雪初日", ""),
    AvgHistoryLastSnowDay("历年平均降雪终日", ""),
    RiXu("日序", ""),
    Perennial("常年值", ""),
    ExtremeDiWenDay("极端低温天数", ""),
    HistoryExtremeDiWenDay("历史第一次极端低温日期", ""),
    HistoryMinExtremeDiWen("历史最低气温极值", ""),
    HistoryMinExtremeDiWenDate("历史最低气温极值日期", ""),
    ExtremeGaoWenDay("极端高温", ""),
    HistoryMinExtremeGaoWen("历史最高气温极值", ""),
    HistoryMinExtremeGaoWenDate("历史最高气温极值日期", ""),
    ProcessNum("过程数", ""),
    AvgProcessStrength("平均过程强度", ""),
    MaxProcessMaxTemp("过程极端高温", ""),
    AvgProcessZ("平均过程综合强度", ""),
    ExtremeCoiledGaoWenDay("极端连续高温日数", ""),
    HistoryExtremeCoiledGaoWenDay("极端连续高温日数", ""),
    HistoryExtremeCoiledGaoWenDate("极端连续高温开始日期", ""),
    ExtremeCoiledYanReDay("极端连续炎热日数", ""),
    HistoryExtremeCoiledYanReDay("极端连续炎热日数", ""),
    HistoryExtremeCoiledYanReDate("极端连续炎热开始日期", ""),
    ExtremeCoiledKuReDay("极端连续酷热日数", ""),
    HistoryExtremeCoiledKuReDay("极端连续酷热日数", ""),
    HistoryExtremeCoiledKuReDate("极端连续酷热开始日期", ""),
    MaxTemp30("30年高温极值", ""),
    MinTemp30("30年低温极值", ""),
    Rain30("30年降水极值", ""),
    HistoryMaxTemp("历史高温极值", ""),
    HistoryMinTemp("历史低温极值", ""),
    HistoryRain("历史降水极值", ""),
    LongCoiledGaoWenDay("最长连续高温日数", ""),
    PerennialValue("常年值", ""),
    LongCoiledGaoWenDayAnomaly("最长连续高温日数距平", ""),
    SumTempMax("高温总和", ""),
    Station_Id_C_S("统计站号数量", ""),
    SumRain("总暴雨量", ""),
    StationNumber("站数", ""),
    ObserveDate("时间", ""),

    Value("要素当年值", ""),
    NearTenValue("近十年平均值", ""),
    ThirtyValue("常年值", ""),
    QueryData("查询当年值", ""),
    FirstInHistory("排位一数值", ""),
    FirstInHistoryDate("排位一数值出现时间", ""),
    SecondInHistory("排位二数值", ""),
    SecondInHistoryDate("排位二数值出现时间", ""),
    HistoricalRanking("历史排位", ""),
    EleYearDayAvg("平均发生日数", ""),
    AnomalyValue("距平值", ""),
    ExtremeData("极值实况", ""),
    ExtremeDataDate("极值实况日期", ""),
    HistoryExtremeData("历史极值", ""),
    HistoryExtremeDataDate("历史极值出现日期", ""),
    ExtremeLiveDay("实况极端日数", ""),
    ExtremeExtremeFirstDate("实况第一次出现极端日期", ""),
    HistoryExtremeDay("历史极端日数", ""),
    HistoryExtremeFirstDate("历史第一次出现极端日期", ""),

    ExtremeCoiledDays("最长极端连续日数", ""),
    HistoryExtremeCoiledDays("历史最长极端连续日数", ""),
    HistoryExtremeCoiledDate("历史最长极端连续日数日期", ""),

    HistoryDayExtremeCoiledRain("历史第一次出现极端日期", ""),
    HistoryDayExtremeCoiledRainDate("历史第一次出现极端日期", ""),

    Ratio("比率", ""),
    History_Station_Id_Count("历史总站次", ""),

    AverageSnowfallDays("历年平均降雪日", ""),
    SumValue("和值", ""),
    chongXianQiForgumbel("重现值","")




    ;
    private final String paramsName;
    private final String dataBaseName;

    DataBaseColsEnum(String paramsName, String dataBaseName) {
        this.paramsName = paramsName;
        this.dataBaseName = dataBaseName;
    }

    public static String getDataBaseNameByParamsName(String paramsName) {
        for (DataBaseColsEnum value : DataBaseColsEnum.values()) {
            if (value.paramsName.equals(paramsName)) {
                return value.dataBaseName;
            }
        }
        return null;
    }

    public static String getParamsNameByDataBaseName(String DataBaseName) {
        for (DataBaseColsEnum value : DataBaseColsEnum.values()) {
            if (value.dataBaseName.equals(DataBaseName)) {
                return value.paramsName;
            }
        }
        return null;
    }
}

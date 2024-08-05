package com.sn.platform.framework.common.util.echarts;

import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.echarts.*;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public class EchartsUtils {

    private static SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static final String SERIES_TYPE = "bar";
    //01
    public static final String[] MONTH = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
    //11
    public static final String[] FEB_COM_DAY = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28"};
    //12
    public static final String[] FEB_LEAP_DAY = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29"};
    //13
    public static final String[] SMALL_DAY = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30"};
    //14
    public static final String[] BIG_DAY = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
    //21
    public static final String[] HOUR = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    public static Echarts createMonth(List<Map<String, Object>> list) {
        try {
            String[] month = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(month));
            Double[] data = new Double[12];
            for (int i = 0; i < 12; i++) {
                data[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
                BigDecimal bignum = new BigDecimal(total);
                bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
                total = bignum.doubleValue();
                data[num - 1] = total;
            }
            List<Series> series = Lists.newArrayList();
            Series serie = new Series();
            serie.setType("bar");
            serie.setData(Arrays.asList(data));
            series.add(serie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Echarts createWeek(List<Map<String, Object>> list) {
        try {
            String[] month = new String[]{"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(month));
            Double[] data = new Double[7];
            for (int i = 0; i < 7; i++) {
                data[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
                BigDecimal bignum = new BigDecimal(total);
                bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
                total = bignum.doubleValue();
                data[num] = total;
            }
            List<Series> series = Lists.newArrayList();
            Series serie = new Series();
            serie.setType("bar");
            serie.setData(Arrays.asList(data));
            series.add(serie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Echarts createDay(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            Calendar instand = Calendar.getInstance();
            instand.setTime(sf.parse(String.valueOf(param.get("startTime"))));
            int maxDay = instand.getMaximum(Calendar.DAY_OF_MONTH);
            String[] month = new String[maxDay];
            for (int i = 1; i <= maxDay; i++) {
                if (i < 10) {
                    month[i - 1] = "0" + i;
                } else {
                    month[i - 1] = i + "";
                }
            }
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(month));
            Double[] data = new Double[maxDay];
            for (int i = 0; i < maxDay; i++) {
                data[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
                data[num - 1] = total;
            }
            List<Series> series = Lists.newArrayList();
            Series serie = new Series();
            serie.setType("bar");
            serie.setData(Arrays.asList(data));
            series.add(serie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Echarts createHour(List<Map<String, Object>> list) {
        try {
            String[] month = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
                    "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(month));
            Double[] data = new Double[24];
            for (int i = 0; i < 24; i++) {
                data[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
                BigDecimal bignum = new BigDecimal(total);
                bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
                data[num] = bignum.doubleValue();
            }
            List<Series> series = Lists.newArrayList();
            Series serie = new Series();
            serie.setType("bar");
            serie.setData(Arrays.asList(data));
            series.add(serie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object createHxDay(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 31;
            String[] months = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    months[i - 1] = "0" + i;
                } else {
                    months[i - 1] = i + "";
                }
            }
            String last = String.valueOf(param.get("last"));
            String current = String.valueOf(param.get("current"));
            Echarts echarts = new Echarts();
            Legend legend = new Legend();
            List<String> legendDataList = Lists.newArrayList();
            legendDataList.add(last);
            legendDataList.add(current);
            legend.setData(legendDataList);
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(months));
            Double[] lastData = new Double[max];
            Double[] currentData = new Double[max];
            for (int i = 0; i < max; i++) {
                lastData[i] = 0.0;
                currentData[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
            }
            List<Series> series = Lists.newArrayList();
            Series lastSerie = new Series();
            lastSerie.setName(last);
            lastSerie.setType("bar");
            lastSerie.setData(Arrays.asList(lastData));
            Series currentSerie = new Series();
            currentSerie.setName(current);
            currentSerie.setType("bar");
            currentSerie.setData(Arrays.asList(currentData));
            series.add(lastSerie);
            series.add(currentSerie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            echarts.setLegend(legend);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 季度查询 比如1-3月  4-6月
     * 或者 1-6月 这种不完整年份的月份查询
     *
     * @param param 开始以及结束月份
     * @param list  数据
     * @return
     */
    public static Echarts createHxMonth(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            Integer start = Integer.parseInt(String.valueOf(param.get("start")));
            Integer last = Integer.parseInt(String.valueOf(param.get("last")));
            String[] months = new String[(last - start + 1)];
            for (int i = start; i <= last; i++) {
                if (i < 10) {
                    months[i - start] = "0" + i;
                } else {
                    months[i - start] = i + "";
                }
            }
            int max = last - start + 1;
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(months));
            Double[] data = new Double[max];
            for (int i = 0; i < max; i++) {
                data[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double total = Double.valueOf(String.valueOf(row.get("total")));
                Integer num = Integer.valueOf(String.valueOf(row.get("data")));
                BigDecimal bignum = new BigDecimal(total);
                bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
                total = bignum.doubleValue();
                data[num - start] = total;
            }
            List<Series> series = Lists.newArrayList();
            Series serie = new Series();
            serie.setType("bar");
            serie.setData(Arrays.asList(data));
            series.add(serie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static Object createHBHour(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 24;
            String[] months = new String[max];
            for (int i = 0; i < max; i++) {
                if (i < 10) {
                    months[i] = "0" + i;
                } else {
                    months[i] = i + "";
                }
            }
            String last = String.valueOf(param.get("last"));
            String current = String.valueOf(param.get("current"));
            Echarts echarts = new Echarts();
            Legend legend = new Legend();
            List<String> legendDataList = Lists.newArrayList();
            legendDataList.add(last);
            legendDataList.add(current);
            legend.setData(legendDataList);
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(months));
            Double[] lastData = new Double[max];
            Double[] currentData = new Double[max];
            for (int i = 0; i < max; i++) {
                lastData[i] = 0.0;
                currentData[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double value = Double.valueOf(String.valueOf(row.get("value")));
                Integer day = Integer.valueOf(String.valueOf(row.get("day")));
                Integer hour = Integer.valueOf(String.valueOf(row.get("hour")));
                BigDecimal bignum = new BigDecimal(value);
                bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
                value = bignum.doubleValue();
                if (String.valueOf(day).equals(last)) {
                    lastData[hour] = value;
                } else {
                    currentData[hour] = value;
                }

            }
            List<Series> series = Lists.newArrayList();
            Series lastSerie = new Series();
            lastSerie.setName(last);
            lastSerie.setType("bar");
            lastSerie.setData(Arrays.asList(lastData));
            Series currentSerie = new Series();
            currentSerie.setName(current);
            currentSerie.setType("bar");
            currentSerie.setData(Arrays.asList(currentData));
            series.add(lastSerie);
            series.add(currentSerie);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            echarts.setLegend(legend);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /**
     * 人员通行分析,月份数据补0,构造eChart
     *
     * @param param
     * @param list
     * @return
     */
    public static Object createMonthForTraffic(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 12;
            String[] months = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    months[i - 1] = "0" + i;
                } else {
                    months[i - 1] = i + "";
                }
            }
            return ctorECart(param, list, max, months);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /**
     * 人员通行分析,天数数据补0,构造eChart
     *
     * @param param
     * @param list
     * @return
     */
    public static Object createDayForTraffic(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 31;
            String[] months = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    months[i - 1] = "0" + i;
                } else {
                    months[i - 1] = i + "";
                }
            }
            return ctorECart(param, list, max, months);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 近三十天,天数数据补0,构造eChart
     *
     * @param param
     * @param list
     * @return
     */
    public static Object createDayForTrafficPastThirtyDays(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            LocalDateTime now = LocalDateTime.now();
            int max = 30;
            String[] months = new String[max];
            for (int i = 0; i < max; i++) {
                months[i] = String.valueOf(now.minusDays(i).getDayOfMonth());
            }
            return ctorECart(param, list, max, months);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /**
     * 人员通行分析,每周数据补0,构造eChart
     *
     * @param param
     * @param list
     * @return
     */
    public static Object createWeekForTraffic(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 7;
            String[] xData = new String[]{"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
            //获取进出参数
            String in = String.valueOf(param.get("IN"));
            String out = String.valueOf(param.get("OUT"));
            //实例化echarts
            Echarts echarts = new Echarts();
            //legend,设置图例上显示的文字信息
            Legend legend = new Legend();
            List<String> legendDataList = Lists.newArrayList();
            legendDataList.add(in);
            legendDataList.add(out);
            legend.setData(legendDataList);
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(xData));
            Double[] inData = new Double[max];
            Double[] outData = new Double[max];
            for (int i = 0; i < max; i++) {
                inData[i] = 0.0;
                outData[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double inValue = Double.valueOf(String.valueOf(row.get("进门")));
                Double outValue = Double.valueOf(String.valueOf(row.get("出门")));
                Integer week = Integer.valueOf(String.valueOf(row.get("xData")));
                inData[week] = inValue;
                outData[week] = outValue;
            }
            List<Series> series = Lists.newArrayList();
            Series inSeries = new Series();
            inSeries.setName(in);
            inSeries.setType("bar");
            inSeries.setData(Arrays.asList(inData));
            Series outSeries = new Series();
            outSeries.setName(out);
            outSeries.setType("bar");
            outSeries.setData(Arrays.asList(outData));
            series.add(inSeries);
            series.add(outSeries);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            echarts.setLegend(legend);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /**
     * 人员通行分析,每小时数据补0,构造eChart
     *
     * @param param
     * @param list
     * @return
     */
    public static Object createHourForTraffic(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int max = 24;
//            String[] xData = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
//                    "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
            List<String> xData = new ArrayList<>();
            String in = String.valueOf(param.get("IN"));
            String out = String.valueOf(param.get("OUT"));
            Echarts echarts = new Echarts();
            Legend legend = new Legend();
            List<String> legendDataList = Lists.newArrayList();
            legendDataList.add(in);
            legendDataList.add(out);
            legend.setData(legendDataList);
            XAxis xAxis = new XAxis();
            xAxis.setType("category");

            Double[] inData = new Double[max];
            Double[] outData = new Double[max];
            for (int i = 0; i < max; i++) {
                inData[i] = 0.0;
                outData[i] = 0.0;
            }
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Double inValue = Double.valueOf(String.valueOf(row.get("入园")));
                Double outValue = Double.valueOf(String.valueOf(row.get("出园")));
                String x = String.valueOf(row.get("xData"));
                inData[i] = inValue;
                outData[i] = outValue;
                xData.add(x);
            }
            xAxis.setData(xData);
            List<Series> series = Lists.newArrayList();
            Series inSeries = new Series();
            inSeries.setName(in);
            inSeries.setType("bar");
            inSeries.setData(Arrays.asList(inData));
            Series outSeries = new Series();
            outSeries.setName(out);
            outSeries.setType("bar");
            outSeries.setData(Arrays.asList(outData));
            series.add(inSeries);
            series.add(outSeries);
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            echarts.setLegend(legend);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    //
    @NotNull
    private static Object ctorECart(Map<String, Object> param, List<Map<String, Object>> list, int max, String[] months) {
        String in = String.valueOf(param.get("IN"));
        String out = String.valueOf(param.get("OUT"));
        Echarts echarts = new Echarts();
        Legend legend = new Legend();
        List<String> legendDataList = Lists.newArrayList();
        legendDataList.add(in);
        legendDataList.add(out);
        legend.setData(legendDataList);
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(months));
        Double[] inData = new Double[max];
        Double[] outData = new Double[max];
        for (int i = 0; i < max; i++) {
            inData[i] = 0.0;
            outData[i] = 0.0;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> row = list.get(i);
            Double inValue = Double.valueOf(String.valueOf(row.get("进门")));
            Double outValue = Double.valueOf(String.valueOf(row.get("出门")));
            Integer month = Integer.valueOf(String.valueOf(row.get("xData")));
            inData[month - 1] = inValue;
            outData[month - 1] = outValue;
        }
        List<Series> series = Lists.newArrayList();
        Series inSeries = new Series();
        inSeries.setName(in);
        inSeries.setType("bar");
        inSeries.setData(Arrays.asList(inData));
        Series outSeries = new Series();
        outSeries.setName(out);
        outSeries.setType("bar");
        outSeries.setData(Arrays.asList(outData));
        series.add(inSeries);
        series.add(outSeries);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(series);
        echarts.setLegend(legend);
        return echarts;
    }


    /**
     * 车辆通行分析,月份数据补0,构造eChart
     *
     * @param param
     * @param entranceList
     * @param departureList
     * @return
     */
    public static Echarts createMonthForCarTraffic(Map<String, Object> param, List<Map<String, Object>> entranceList, List<Map<String, Object>> departureList) throws Exception {
        try {
            //一年12个月
            int max = 12;
            //构造月份
            String[] xData = new String[max];
            for (int i = 1; i <= max; i++) {
                xData[i - 1] = i + "月";
            }
            return ctorECharts(param, entranceList, departureList, max, xData, "bar");
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 车辆通行分析,天数补0,构造eChart
     *
     * @param param
     * @param entranceList  进场数据
     * @param departureList 出场数据
     * @return
     */
    public static Echarts createDayForCarTraffic(Map<String, Object> param, List<Map<String, Object>> entranceList, List<Map<String, Object>> departureList) throws Exception {
        try {
            int max = 31;
            String[] xData = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    xData[i - 1] = "0" + i;
                } else {
                    xData[i - 1] = i + "";
                }
            }
            return ctorECharts(param, entranceList, departureList, max, xData, "bar");
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 车辆通行分析,每周数据补0,构造eChart
     *
     * @param param
     * @param entranceList  进场数据
     * @param departureList 出场数据
     * @return
     */
    public static Echarts createWeekForCarTraffic(Map<String, Object> param, List<Map<String, Object>> entranceList, List<Map<String, Object>> departureList) throws Exception {
        try {
            int max = 7;
            //构建一周
            String[] xData = new String[]{"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
            return ctorECharts(param, entranceList, departureList, max, xData, "bar");
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 车辆通行分析,每小时数据补0,构造eChart -柱状图
     *
     * @param param
     * @param entranceList
     * @param departureList
     * @return
     */
    public static Echarts createHourForCarTraffic(Map<String, Object> param, List<Map<String, Object>> entranceList, List<Map<String, Object>> departureList) throws Exception {
        try {
            int max = 24;
            String[] xData = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
                    "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
            return ctorECharts(param, entranceList, departureList, max, xData, "bar");
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }

    /**
     * 车辆通行分析,每小时数据补0,构造eChart -折线图
     *
     * @param param
     * @param entranceList
     * @param departureList
     * @return
     */
    public static Echarts createHourForCarTrafficLine(Map<String, Object> param, List<Map<String, Object>> entranceList, List<Map<String, Object>> departureList) throws Exception {
        try {
            int max = 24;
            String[] xData = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
                    "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
            return ctorECharts(param, entranceList, departureList, max, xData, "line");
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 车辆通行分析，周或小时数据补0方法,构造EChart
     *
     * @param param         进出参数
     * @param entranceList  进场数据
     * @param departureList 离场数据
     * @param max           x轴最大值
     * @param xData         xAxisData
     * @return
     */
    @NotNull
    public static Echarts ctorECharts(Map<String, Object> param,
                                      List<Map<String, Object>> entranceList,
                                      List<Map<String, Object>> departureList,
                                      int max,
                                      String[] xData,
                                      String echartsType) {
        //获取进出参数
        String in = String.valueOf(param.get("IN"));
        String out = String.valueOf(param.get("OUT"));
        //实例化echarts
        Echarts echarts = new Echarts();
        //legend,设置图例上显示的文字信息
        Legend legend = new Legend();
        List<String> legendDataList = Lists.newArrayList();
        legendDataList.add(in);
        legendDataList.add(out);
        legend.setData(legendDataList);
        //设置XAxis
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(xData).subList(0,max-1));
        //给y轴数据补0
        Double[] inData = new Double[max];
        Double[] outData = new Double[max];
        for (int i = 0; i < max; i++) {
            inData[i] = 0.0;
            outData[i] = 0.0;
        }
        Double inValue = null;
        Double outValue = null;
        Integer month = null;
        //判断如果是构建的是周或者小时补0
        if (max == 7 || max == 24) {
            //先拿进场数据
            for (int i = 0; i < entranceList.size(); i++) {
                Map<String, Object> row = entranceList.get(i);
                inValue = Double.valueOf(String.valueOf(row.get("total")));
                month = Integer.valueOf(String.valueOf(row.get("time")));
                inData[month] = inValue;
            }
            //再拿出场数据
            for (int i = 0; i < departureList.size(); i++) {
                Map<String, Object> row = departureList.get(i);
                outValue = Double.valueOf(String.valueOf(row.get("total")));
                month = Integer.valueOf(String.valueOf(row.get("time")));
                outData[month] = outValue;
            }
        } else if (max == 12 || max == 31) {
            //构建的是月或者天补0
            //先拿进场数据
            for (int i = 0; i < entranceList.size(); i++) {
                Map<String, Object> row = entranceList.get(i);
                inValue = Double.valueOf(String.valueOf(row.get("total")));
                month = Integer.valueOf(String.valueOf(row.get("time")));
                inData[month - 1] = inValue;
            }
            //再拿出场数据
            for (int i = 0; i < departureList.size(); i++) {
                Map<String, Object> row = departureList.get(i);
                outValue = Double.valueOf(String.valueOf(row.get("total")));
                month = Integer.valueOf(String.valueOf(row.get("time")));
                outData[month - 1] = outValue;
            }
        }
        List<Series> series = Lists.newArrayList();
        //设置进场的数据
        Series inSeries = new Series();
        inSeries.setName(in);
        inSeries.setType(echartsType);
        inSeries.setData(Arrays.asList(inData));
        //设置出场的数据
        Series outSeries = new Series();
        outSeries.setName(out);
        outSeries.setType(echartsType);
        outSeries.setData(Arrays.asList(outData));
        series.add(inSeries);
        series.add(outSeries);
        //设置YAxis
        YAxis yAxis = new YAxis();
        yAxis.setType("value");

        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(series);
        echarts.setLegend(legend);
        return echarts;
    }


    /**
     * 按年统计停车收益 封装echarts
     *
     * @param list
     */
    public static Echarts incomeStatisticsByYear(List<Map<String, Object>> list) throws Exception {
        try {
            //构建12个月
            int max = 12;
            String[] months = new String[max];
            for (int i = 1; i <= max; i++) {
				/*if (i < 10) {
					months[i - 1] = "0" + i;
				} else {
					months[i - 1] = i + "";
				}*/
                months[i - 1] = i + "月";
            }

            //设x轴数据
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(months));

            //值补0
            Double[] data = new Double[12];
            for (int i = 0; i < 12; i++) {
                data[i] = 0.0;
            }
            //取值
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> map = list.get(i);
                //月份
                Integer time = (Integer) map.get("month");
                //收益总数
                Double sum = (Double) map.get("sum");
                data[time - 1] = sum;
            }
            //设series
            List<Series> seriesList = new ArrayList<>();
            Series series = new Series();
            series.setType("bar");
            series.setData(Arrays.asList(data));
            seriesList.add(series);
            //设y
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            //封装EChart
            Echarts echarts = new Echarts();
            echarts.setxAxis(xAxis);
            echarts.setyAxis(yAxis);
            echarts.setSeries(seriesList);
            return echarts;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 按季度统计停车收益 封装echarts
     *
     * @param list
     */
    public static Echarts incomeStatisticsByQuarter(List<Map<String, Object>> list) throws Exception {
        try {
            //构建4个季度
            int max = 4;
            String[] months = new String[max];
            for (int i = 1; i <= max; i++) {
                months[i - 1] = "第" + i + "季度";
            }

            //设x轴数据
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(months));

            //值补0
            Double[] data = new Double[4];
            for (int i = 0; i < 4; i++) {
                data[i] = 0.0;
            }
            //取值
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> map = list.get(i);
                //季度
                Integer time = (Integer) map.get("quarter");
                //收益总数
                Double sum = (Double) map.get("sum");
                data[time - 1] = sum;
            }
            //设series
            List<Series> seriesList = new ArrayList<>();
            Series series = new Series();
            series.setType("bar");
            series.setData(Arrays.asList(data));
            seriesList.add(series);
            //设y
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            //封装EChart
            Echarts echarts = new Echarts();
            echarts.setxAxis(xAxis);
            echarts.setyAxis(yAxis);
            echarts.setSeries(seriesList);
            return echarts;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }

    /**
     * 按月统计停车收益 封装echarts
     *
     * @param list
     */
    public static Echarts incomeStatisticsByMonth(List<Map<String, Object>> list) throws Exception {
        try {
            //构建31天
            int max = 31;
            String[] day = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    day[i - 1] = "0" + i;
                } else {
                    day[i - 1] = i + "";
                }
            }

            //设x轴数据
            XAxis xAxis = new XAxis();
            xAxis.setType("category");
            xAxis.setData(Arrays.asList(day));

            //值补0
            Double[] data = new Double[31];
            for (int i = 0; i < 31; i++) {
                data[i] = 0.0;
            }
            //取值
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> map = list.get(i);
                //天
                Integer time = (Integer) map.get("day");
                //收益总数
                Double sum = (Double) map.get("sum");
                data[time - 1] = sum;
            }
            //设series
            List<Series> seriesList = new ArrayList<>();
            Series series = new Series();
            series.setType("bar");
            series.setData(Arrays.asList(data));
            seriesList.add(series);
            //设y
            YAxis yAxis = new YAxis();
            yAxis.setType("value");
            //封装EChart
            Echarts echarts = new Echarts();
            echarts.setxAxis(xAxis);
            echarts.setyAxis(yAxis);
            echarts.setSeries(seriesList);
            return echarts;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常");
        }
    }


    /**
     * 根据事件类型统计
     *
     * @param list
     * @return
     */
    public static Echarts statisticsByEventType(List<Map<String, Object>> list) {
        //传递数据解析
        List<String> xData = new ArrayList<>();
        List<Integer> yData = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> map = list.get(i);
            //报警类型
            String alarm_type = (String) map.get("alarm_type");
            //报警次数
            int num = Integer.valueOf(String.valueOf(map.get("num")));
            xData.add(alarm_type);
            yData.add(num);
        }
        //设x轴数据
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(xData);
        //设series
        List<Series> seriesList = new ArrayList<>();
        Series series = new Series();
        series.setType("bar");
        series.setData(yData);
        seriesList.add(series);
        //设y
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        //封装EChart
        Echarts echarts = new Echarts();
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);
        return echarts;
    }


    /**
     * 根据处理问题统计
     *
     * @param list
     * @return
     * @throws Exception
     */
    public static Echarts statisticsByProcessingType(List<Map<String, Object>> list) throws Exception {
        //传递数据解析
        List<String> xData = new ArrayList<>();
        List<Integer> yData = new ArrayList<>();

        String total = "报警总数";
        int totalValue = 0;
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> map = list.get(i);
            //报警处理类型
            String status = (String) map.get("status");
            String newStatus = null;
            if (status.equals("0")) {
                newStatus = status.replace("0", "未处理");
            } else if (status.equals("2")) {
                newStatus = status.replace("2", "已处理");
            } else if (status.equals("1")) {
                newStatus = status.replace("1", "正在处理");
            } else {
                throw new Exception("无此报警处理类型");
            }
            //报警处理次数
            int num = Integer.valueOf(String.valueOf(map.get("num")));
            totalValue += num;
            xData.add(newStatus);
            yData.add(num);
        }
        xData.add(total);
        yData.add(totalValue);

        //设x轴数据
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(xData);
        //设series
        List<Series> seriesList = new ArrayList<>();
        Series series = new Series();
        series.setType("bar");
        series.setData(yData);
        seriesList.add(series);
        //设y
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        //封装Echarts
        Echarts echarts = new Echarts();
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);
        return echarts;
    }


    /**
     * Echarts处理
     * 统计近一周内的报警总数
     *
     * @param list
     * @return
     */
    public static Echarts statisticsAlarmNumInRecentWeek(List<Map<String, Object>> list) throws Exception {
        try {
            String[] weeks = new String[]{"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
            int max = 7;
            return statisticsAlarmNumEcharts(list, max, weeks);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装Echarts异常", e);
        }
    }


    /**
     * Echarts处理
     * 统计月内的报警总数
     *
     * @param list
     * @return
     */
    public static Echarts statisticsAlarmNumByMonth(List<Map<String, Object>> list) throws Exception {
        try {
            //构建31天
            int max = 31;
            String[] xData = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    xData[i - 1] = "0" + i;
                } else {
                    xData[i - 1] = i + "";
                }
            }
            return statisticsAlarmNumEcharts(list, max, xData);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常", e);
        }
    }


    /**
     * Echarts处理
     * 统计一年的报警总数
     *
     * @param list
     * @return
     */
    public static Echarts statisticsAlarmNumByYear(List<Map<String, Object>> list) throws Exception {
        try {
            //构建x轴12个月
            int max = 12;
            String[] xData = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    xData[i - 1] = "0" + i;
                } else {
                    xData[i - 1] = i + "";
                }
            }
            return statisticsAlarmNumEcharts(list, max, xData);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常", e);
        }
    }


    /**
     * Echarts处理
     * 统计季度的报警总数
     *
     * @param list
     * @return
     * @throws Exception
     */
    public static Echarts statisticsAlarmNumByQuarter(List<Map<String, Object>> list) throws Exception {
        try {
            int max = 4;
            String[] xData = new String[]{"第一季度", "第二季度", "第三季度", "第四季度"};
            return statisticsAlarmNumEcharts(list, max, xData);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常", e);
        }
    }


    /**
     * 按年,月,周,季度统计报警总数 ECharts 处理
     *
     * @param list
     * @param max
     * @param xData
     * @return
     */
    @NotNull
    private static Echarts statisticsAlarmNumEcharts(List<Map<String, Object>> list, int max, String[] xData) {
        //设x轴数据
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(xData));
        //补0
        Integer[] data = new Integer[max];
        for (int i = 0; i < max; i++) {
            data[i] = 0;
        }
        //周，塞数据
        if (max == 7) {
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> map = list.get(i);
                //报警的日期
                Integer time = Integer.valueOf(String.valueOf(map.get("time")));
                //报警总数
                Integer num = Integer.valueOf(String.valueOf(map.get("num")));
                data[time] = num;
            }
        } else if (max == 12 || max == 31) {
            //月和年的塞数据
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> map = list.get(i);
                //报警的日期
                Integer time = Integer.valueOf(String.valueOf(map.get("time")));
                //报警总数
                Integer num = Integer.valueOf(String.valueOf(map.get("num")));
                data[time-1] = num;
            }
        }

        //设series
        List<Series> seriesList = new ArrayList<>();
        Series series = new Series();
        series.setType("bar");
        series.setData(Arrays.asList(data));
        seriesList.add(series);
        //设y
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        //封装EChart
        Echarts echarts = new Echarts();
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);
        return echarts;
    }


    /**
     * 按访客人员类型统计,构造eChart，统计一年
     *
     * @param list
     * @return
     */
    public static Echarts createYearForTrafficType(Map<String, Object> param, List<Map<String, Object>> list) {
        try {
            int start = Integer.parseInt(String.valueOf(param.get("start")));
            int last = Integer.parseInt(String.valueOf(param.get("last")));
            String[] months = new String[last - start + 1];
            for (int i = start; i <= last; i++) {
                if (i < 10) {
                    months[i - start] = "0" + i;
                } else {
                    months[i - start] = i + "";
                }
            }
            return typeECart(list, start, last, months);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    @NotNull
    private static Echarts typeECart(List<Map<String, Object>> list, int start, int last, String[] months) {
        String type1 = "普通";
        String type2 = "来宾";
        String type3 = "访客";
        String type4 = "黑名单";
        Echarts echarts = new Echarts();
        Legend legend = new Legend();
        List<String> legendDataList = Lists.newArrayList();
        legendDataList.add(type1);
        legendDataList.add(type2);
        legendDataList.add(type3);
        legendDataList.add(type4);
        legend.setData(legendDataList);
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(months));
        int max = last - start + 1;
        Double[] type1Data = new Double[max];
        Double[] type2Data = new Double[max];
        Double[] type3Data = new Double[max];
        Double[] type4Data = new Double[max];
        for (int i = 0; i < max; i++) {
            type1Data[i] = 0.0;
            type2Data[i] = 0.0;
            type3Data[i] = 0.0;
            type4Data[i] = 0.0;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> row = list.get(i);
            Double type1Value = Double.valueOf(String.valueOf(row.get("普通")));
            Double type2Value = Double.valueOf(String.valueOf(row.get("来宾")));
            Double type3Value = Double.valueOf(String.valueOf(row.get("访客")));
            Double type4Value = Double.valueOf(String.valueOf(row.get("黑名单")));
            Integer month = Integer.valueOf(String.valueOf(row.get("data")));
            type1Data[month - start] = type1Value;
            type2Data[month - start] = type2Value;
            type3Data[month - start] = type3Value;
            type4Data[month - start] = type4Value;
        }
        List<Series> series = Lists.newArrayList();
        Series type1Series = new Series();
        type1Series.setName("普通");
        type1Series.setType("bar");
        type1Series.setData(Arrays.asList(type1Data));
        Series type2Series = new Series();
        type2Series.setName("来宾");
        type2Series.setType("bar");
        type2Series.setData(Arrays.asList(type2Data));
        Series type3Series = new Series();
        type3Series.setName("访客");
        type3Series.setType("bar");
        type3Series.setData(Arrays.asList(type3Data));
        Series type4Series = new Series();
        type4Series.setName("黑名单");
        type4Series.setType("bar");
        type4Series.setData(Arrays.asList(type4Data));

        series.add(type1Series);
        series.add(type2Series);
        series.add(type3Series);
        series.add(type4Series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(series);
        echarts.setLegend(legend);
        return echarts;
    }

    /**
     * 根据月查询部门接待排行
     *
     * @param list
     * @return
     * @throws Exception
     */
    public static Echarts receptionCountByMonth(List<Map<String, Object>> list) throws Exception {
        try {
            Echarts echarts = new Echarts();
            XAxis xAxis = new XAxis();
            Integer[] data1 = new Integer[list.size()];
            for (int i = 0; i < list.size(); i++) {
                data1[i] = 0;
            }
            Integer[] data2 = new Integer[list.size()];
            for (int i = 0; i < list.size(); i++) {
                data2[i] = 0;
            }
            List<String> yData = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                Map<String, Object> row = list.get(i);
                Integer total1 = Integer.valueOf(String.valueOf(row.get("接待批次")));
                Integer total2 = Integer.valueOf(String.valueOf(row.get("接待人数")));
                data1[i] = total1;
                data2[i] = total2;
                yData.add(String.valueOf(row.get("name")));
            }
            List<Series> series = Lists.newArrayList();
            Series serie1 = new Series();
            serie1.setName("接待批次");
            serie1.setData(Arrays.asList(data1));
            series.add(serie1);
            Series serie2 = new Series();
            serie2.setName("接待人数");
            serie2.setData(Arrays.asList(data2));
            series.add(serie2);
            YAxis yAxis = new YAxis();
            yAxis.setType("name");
            yAxis.setData(yData);
            echarts.setyAxis(yAxis);
            echarts.setxAxis(xAxis);
            echarts.setSeries(series);
            return echarts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /**
     * 按人员类型统计（近一月）--大屏
     *
     * @param list
     * @return
     */
    public static Echarts statisticsByType(List<Map<String, Object>> list) throws Exception {
        try {
            //构建31天
            int max = 31;
            String[] xData = new String[max];
            for (int i = 1; i <= max; i++) {
                if (i < 10) {
                    xData[i - 1] = "0" + i;
                } else {
                    xData[i - 1] = i + "";
                }
            }
            return statisticsByTypeECart(list, max, xData);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new Exception("组装ECharts异常", e);
        }
    }


    /**
     * 按人员类型统计EChart构造（近一月）--大屏
     *
     * @param list
     * @param max
     * @param xData
     * @return
     */
    private static Echarts statisticsByTypeECart(List<Map<String, Object>> list, int max, String[] xData) {
        //设x轴数据
        String type1 = "内部人员";
        String type2 = "访客";
        Echarts echarts = new Echarts();
        Legend legend = new Legend();
        List<String> legendDataList = Lists.newArrayList();
        legendDataList.add(type1);
        legendDataList.add(type2);
        legend.setData(legendDataList);
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(xData));

        Double[] type1Data = new Double[max];
        Double[] type2Data = new Double[max];
        for (int i = 0; i < max; i++) {
            type1Data[i] = 0.0;
            type2Data[i] = 0.0;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> row = list.get(i);
            Double type1Value = Double.valueOf(String.valueOf(row.get("内部人员")));
            Double type2Value = Double.valueOf(String.valueOf(row.get("访客")));
            Integer month = Integer.valueOf(String.valueOf(row.get("data")));
            type1Data[month - 1] = type1Value;
            type2Data[month - 1] = type2Value;
        }
        List<Series> series = Lists.newArrayList();
        Series type1Series = new Series();
        type1Series.setName("内部人员");
        type1Series.setType("bar");
        type1Series.setData(Arrays.asList(type1Data));
        Series type2Series = new Series();
        type2Series.setName("访客");
        type2Series.setType("bar");
        type2Series.setData(Arrays.asList(type2Data));

        series.add(type1Series);
        series.add(type2Series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(series);
        echarts.setLegend(legend);
        return echarts;
    }


    public static Echarts alarmTypeTrendChart(List<Map<String, Object>> list) {
        String[] weeks = new String[]{"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
        int max = 7;
        //设x轴数据
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList(weeks));
        //补0
        Integer[] untreatedData = new Integer[max];
        Integer[] processedData = new Integer[max];
        for (int i = 0; i < max; i++) {
            untreatedData[i] = 0;
            processedData[i] = 0;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> map = list.get(i);
            //告警工单日期
            Integer time = Integer.valueOf(String.valueOf(map.get("date")));
            //告警工单未处理数
            Integer untreated = Integer.valueOf(String.valueOf(map.get("untreated")));
            //告警工单已处理数
            Integer processed = Integer.valueOf(String.valueOf(map.get("processed")));
            untreatedData[time] = untreated;
            processedData[time] = processed;
        }
        //设series
        //未完成数据
        List<Series> seriesList = new ArrayList<>();
        Series untreatedSeries = new Series();
        untreatedSeries.setName("untreated");
        untreatedSeries.setType("bar");
        untreatedSeries.setData(Arrays.asList(untreatedData));
        seriesList.add(untreatedSeries);
        //已完成数据
        Series processedSeries = new Series();
        processedSeries.setName("processed");
        processedSeries.setType("bar");
        processedSeries.setData(Arrays.asList(processedData));
        seriesList.add(processedSeries);
        //设y
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        //封装EChart
        Echarts echarts = new Echarts();
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);
        return echarts;
    }

    //生成12个月横坐标
    public static SimpleEcharts createMonthXAxis(){
        SimpleEcharts simpleEcharts = null;
        try {
            simpleEcharts = new SimpleEcharts();
            simpleEcharts.setxAxis(Arrays.asList(MONTH));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return simpleEcharts;
    }

    public static SimpleEcharts createDayXAxis(Integer days){
        SimpleEcharts simpleEcharts = null;
        try {
            simpleEcharts = new SimpleEcharts();
            switch (days){
                case 30:
                    simpleEcharts.setxAxis(Arrays.asList(SMALL_DAY));
                    break;
                case 29:
                    simpleEcharts.setxAxis(Arrays.asList(FEB_LEAP_DAY));
                    break;
                case 28:
                    simpleEcharts.setxAxis(Arrays.asList(FEB_COM_DAY));
                    break;
                default:
                    simpleEcharts.setxAxis(Arrays.asList(BIG_DAY));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return simpleEcharts;
    }

    public static SimpleEcharts createHourXAxis(){
        SimpleEcharts simpleEcharts = null;
        try {
            simpleEcharts = new SimpleEcharts();
            simpleEcharts.setxAxis(Arrays.asList(HOUR));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return simpleEcharts;
    }

    public static Series addSeries(String name, List<? extends Object> data){
        Series series = null;
        try {
            series = new Series();
            series.setName(name);
            series.setData(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return series;
    }

    public static void getResult(List<Map<String, Object>> mapList, String label1, SimpleEcharts countByPastSevenDay, List<Series> seriesList) {
        List<String> data = mapList.stream().map(e -> e.get("data").toString()).collect(Collectors.toList());
        List<String> value = mapList.stream().map(e -> e.get("total").toString()).collect(Collectors.toList());
        String label = label1;
        //设置横坐标
        countByPastSevenDay.setxAxis(data);
        //生成纵坐标值
        Series series = EchartsUtils.addSeries(label, value);
        seriesList.add(series);
    }
}

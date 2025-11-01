package com.sn.platform.module.cockpit.convert;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.module.cockpit.vo.EChartsVO;
import com.sn.platform.module.energy.api.metering.dto.HomeEnergyStatisticsRespDTO;

import java.math.BigDecimal;
import java.util.*;

/**
 * @Description:
 * @Author: wenyan
 * @Date: 2025/11/1 18:09
 */
public class ChartDataConverter {

    /**
     * 通用转换方法，自动识别时间粒度
     */
    public static EChartsVO convertToECharts(List<HomeEnergyStatisticsRespDTO> dataList) {
        if (CollUtil.isEmpty(dataList)) {
            return createEmptyECharts();
        }

        // 自动识别时间粒度
        TimeGranularity granularity = detectTimeGranularity(dataList.get(0).getLabel());

        switch (granularity) {
            case HOURLY:
                return convertHourlyToECharts(dataList);
            case DAILY:
                return convertDailyToECharts(dataList);
            case MONTHLY:
                return convertMonthlyToECharts(dataList);
            default:
                return createEmptyECharts();
        }
    }

    /**
     * 小时粒度转换 (格式: "2025-11-01 00")
     */
    private static EChartsVO convertHourlyToECharts(List<HomeEnergyStatisticsRespDTO> dataList) {
        EChartsVO eChartsVO = new EChartsVO();

        // 设置X轴 - 24小时
        EChartsVO.XAxis xAxis = new EChartsVO.XAxis();
        xAxis.setType("category");
        List<String> hours = new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            hours.add(String.format("%02d", i));
        }
        xAxis.setData(hours);

        // 设置Y轴
        EChartsVO.YAxis yAxis = new EChartsVO.YAxis();
        yAxis.setType("value");

        // 设置系列数据
        EChartsVO.Series series = new EChartsVO.Series();
        series.setType("bar");

        // 创建小时到数据的映射
        Map<String, BigDecimal> hourDataMap = new HashMap<>();
        if (dataList != null) {
            for (HomeEnergyStatisticsRespDTO item : dataList) {
                if (item.getLabel() != null && item.getValue() != null) {
                    // 提取小时部分（从 "2025-11-01 00" 中提取 "00"）
                    String hour = item.getLabel().substring(11); // 获取 "00"
                    hourDataMap.put(hour, item.getValue());
                }
            }
        }

        // 构建24小时的数据数组
        List<BigDecimal> seriesData = new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            String hour = String.format("%02d", i);
            BigDecimal value = hourDataMap.getOrDefault(hour, BigDecimal.ZERO);
            seriesData.add(value);
        }

        series.setData(seriesData);

        eChartsVO.setXAxis(xAxis);
        eChartsVO.setYAxis(yAxis);
        eChartsVO.setSeries(Collections.singletonList(series));

        return eChartsVO;
    }

    /**
     * 日粒度转换 (格式: "2025-11-01")
     */
    private static EChartsVO convertDailyToECharts(List<HomeEnergyStatisticsRespDTO> dataList) {
        EChartsVO eChartsVO = new EChartsVO();

        // 设置X轴 - 显示日期（01, 02, 03, ..., 31）
        EChartsVO.XAxis xAxis = new EChartsVO.XAxis();
        xAxis.setType("category");

        // 生成1-31日的日期标签
        List<String> days = new ArrayList<>();
        for (int i = 1; i <= 31; i++) {
            days.add(String.format("%02d", i));
        }
        xAxis.setData(days);

        // 设置Y轴
        EChartsVO.YAxis yAxis = new EChartsVO.YAxis();
        yAxis.setType("value");

        // 设置系列数据
        EChartsVO.Series series = new EChartsVO.Series();
        series.setType("bar");

        // 创建日期到数据的映射
        Map<String, BigDecimal> dayDataMap = new HashMap<>();
        if (dataList != null) {
            for (HomeEnergyStatisticsRespDTO item : dataList) {
                if (item.getLabel() != null && item.getValue() != null) {
                    // 提取日期部分（从 "2025-11-01" 中提取 "01"）
                    String day = item.getLabel().substring(8); // 获取 "01"
                    dayDataMap.put(day, item.getValue());
                }
            }
        }

        // 构建31天的数据数组
        List<BigDecimal> seriesData = new ArrayList<>();
        for (int i = 1; i <= 31; i++) {
            String day = String.format("%02d", i);
            BigDecimal value = dayDataMap.getOrDefault(day, BigDecimal.ZERO);
            seriesData.add(value);
        }

        series.setData(seriesData);

        eChartsVO.setXAxis(xAxis);
        eChartsVO.setYAxis(yAxis);
        eChartsVO.setSeries(Collections.singletonList(series));

        return eChartsVO;
    }

    /**
     * 月粒度转换 (格式: "2025-01")
     */
    private static EChartsVO convertMonthlyToECharts(List<HomeEnergyStatisticsRespDTO> dataList) {
        EChartsVO eChartsVO = new EChartsVO();

        // 设置X轴
        EChartsVO.XAxis xAxis = new EChartsVO.XAxis();
        xAxis.setType("category");
        xAxis.setData(Arrays.asList("01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"));

        // 设置Y轴
        EChartsVO.YAxis yAxis = new EChartsVO.YAxis();
        yAxis.setType("value");

        // 设置系列数据
        EChartsVO.Series series = new EChartsVO.Series();
        series.setType("bar");

        // 创建月份到数据的映射
        Map<String, BigDecimal> monthDataMap = new HashMap<>();
        if (dataList != null) {
            for (HomeEnergyStatisticsRespDTO item : dataList) {
                if (item.getLabel() != null && item.getValue() != null) {
                    // 提取月份部分（从 "2025-01" 中提取 "01"）
                    String month = item.getLabel().substring(5); // 获取 "01"
                    monthDataMap.put(month, item.getValue());
                }
            }
        }

        // 构建12个月的数据数组
        List<BigDecimal> seriesData = new ArrayList<>();
        String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        for (String month : months) {
            BigDecimal value = monthDataMap.getOrDefault(month, BigDecimal.ZERO);
            seriesData.add(value);
        }

        series.setData(seriesData);

        eChartsVO.setXAxis(xAxis);
        eChartsVO.setYAxis(yAxis);
        eChartsVO.setSeries(Collections.singletonList(series));

        return eChartsVO;
    }

    /**
     * 自动检测时间粒度
     */
    private static TimeGranularity detectTimeGranularity(String label) {
        if (label == null) {
            return TimeGranularity.MONTHLY;
        }

        if (label.contains(" ")) {
            return TimeGranularity.HOURLY;  // 包含空格，是小时粒度 "2025-11-01 00"
        } else if (label.length() == 10) {
            return TimeGranularity.DAILY;   // 长度10，是日粒度 "2025-11-01"
        } else {
            return TimeGranularity.MONTHLY; // 其他情况，是月粒度 "2025-01"
        }
    }

    /**
     * 创建空的ECharts对象
     */
    private static EChartsVO createEmptyECharts() {
        EChartsVO eChartsVO = new EChartsVO();

        EChartsVO.XAxis xAxis = new EChartsVO.XAxis();
        xAxis.setType("category");
        xAxis.setData(Collections.emptyList());

        EChartsVO.YAxis yAxis = new EChartsVO.YAxis();
        yAxis.setType("value");

        EChartsVO.Series series = new EChartsVO.Series();
        series.setType("bar");
        series.setData(Collections.emptyList());

        eChartsVO.setXAxis(xAxis);
        eChartsVO.setYAxis(yAxis);
        eChartsVO.setSeries(Collections.singletonList(series));

        return eChartsVO;
    }

    /**
     * 时间粒度枚举
     */
    private enum TimeGranularity {
        HOURLY,   // 小时粒度
        DAILY,    // 日粒度
        MONTHLY   // 月粒度
    }
}

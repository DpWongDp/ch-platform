package com.sn.platform.module.cockpit.controller.admin.bim.utils;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportDataRespVO;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class CollectionUtils {

    public static List<Map<String, Object>> convertToMapList(List<LocationDeviceReportDataRespVO> resultList, String dateFormat) {
        return resultList.stream()
                .filter(item -> item != null && StrUtil.isNotBlank(item.getStatisticTime()))
                .map(item -> {
                    try {
                        String key = extractTimeKey(item.getStatisticTime(), dateFormat);
                        return Map.of(key, (Object) item.getValue());
                    } catch (Exception e) {
                        log.warn("提取时间部分失败: {}, dateFormat: {}", item.getStatisticTime(), dateFormat, e);
                        return Collections.<String, Object>emptyMap();
                    }
                })
                .filter(map -> !map.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * 根据dateFormat提取时间键
     */
    /**
     * 根据dateFormat提取时间键
     */
    private static String extractTimeKey(String statisticTime, String dateFormat) {
        try {
            switch (dateFormat) {
                case "HH":
                    // 从末尾提取小时部分
                    if (statisticTime.contains(" ")) {
                        String hourPart = statisticTime.substring(statisticTime.lastIndexOf(' ') + 1);
                        // 处理可能的 "23:00:00" 格式
                        if (hourPart.contains(":")) {
                            return hourPart.substring(0, 2);
                        }
                        return String.format("%02d", Integer.parseInt(hourPart));
                    }
                    break;
                case "dd":
                    // 提取日期部分 "2025-07-04" -> "04"
                    if (statisticTime.length() >= 10) {
                        return statisticTime.substring(8, 10);
                    }
                    break;
                case "MM":
                    // 提取月份部分 "2025-07" -> "07"
                    if (statisticTime.length() >= 7) {
                        return statisticTime.substring(5, 7);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("不支持的dateFormat: " + dateFormat);
            }

            // 如果上面的逻辑都没有匹配，返回原始值
            return statisticTime;

        } catch (Exception e) {
            log.warn("时间解析失败: {}, dateFormat: {}", statisticTime, dateFormat, e);
            return statisticTime; // 返回原始值作为fallback
        }
    }


}

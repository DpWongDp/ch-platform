package com.sn.platform.module.security.service.alarmrecord.report;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.security.controller.admin.alarmrecord.report.*;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.enums.alarm.AlarmOrderStateEnum;
import com.sn.platform.module.security.enums.alarm.EventAlarmStatusEnum;
import com.sn.platform.module.security.service.alarmorder.AlarmOrderService;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static cn.hutool.core.date.LocalDateTimeUtil.formatNormal;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.number.NumberUtils.getRingRate;

/**
 * <h1>告警报表实现类</h1>
 *
 * @author laona
 * @since 2024-11-04
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlarmReportServiceImpl {
    
    private final AlarmRecordService alarmRecordService;
    private final AlarmOrderService alarmOrderService;
    
    /**
     * 今日告警总数
     */
    public ReportRecordTodayTotalAlarmVO fixedAlarmRecordReportOnToday() {
        ReportRecordTodayTotalAlarmVO result = ReportRecordTodayTotalAlarmVO.ofWithDefaultValue();
        // 当天
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        LocalDateTime beginOfToday = todayTimes[0];
        long totalToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        // 昨天
        LocalDateTime[] yesterdayTimes = LocalDateTimeUtils.yesterday();
        long totalYesterday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime,
                                formatNormal(yesterdayTimes[0]), formatNormal(yesterdayTimes[1]))
        );
        // 当月
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.currentMonth(beginOfToday);
        long totalCurrMonth = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime,
                                formatNormal(currMonthTimes[0]), formatNormal(currMonthTimes[1]))
        );
        // 当年
        LocalDateTime[] currentYearTimes = LocalDateTimeUtils.currentYear(beginOfToday);
        long totalCurrYear = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime,
                                formatNormal(currentYearTimes[0]), formatNormal(currentYearTimes[1]))
        );
        
        result.setTotalToday(BigDecimal.valueOf(totalToday));
        result.setCurrMonth(BigDecimal.valueOf(totalCurrMonth));
        result.setCurrYear(BigDecimal.valueOf(totalCurrYear));
        // 环比
        result.setRingRateToday(getRingRate(BigDecimal.valueOf(totalToday), BigDecimal.valueOf(totalYesterday)));
        
        return result;
    }
    
    /**
     * 待确认告警数
     */
    public ReportRecordUnconfirmedRecordVO fixedUnconfirmedAlarmRecordReport() {
        ReportRecordUnconfirmedRecordVO result = ReportRecordUnconfirmedRecordVO.ofWithDefaultValue();
        // 今日已确认
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        LocalDateTime beginOfToday = todayTimes[0];
        long confirmedToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime, formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
                        .eq(AlarmRecordDO::getStatus, EventAlarmStatusEnum.confirmed.getCode())
        );
        result.setConfirmedToday(BigDecimal.valueOf(confirmedToday));
        
        // 今日新增告警总数
        long increaseOnToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getCreateTime, formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        result.setIncreaseOnToday(BigDecimal.valueOf(increaseOnToday));
        
        // 非今天的待确认告警总数
        long unconfirmedBeforeToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .lt(AlarmRecordDO::getCreateTime, beginOfToday)
                        .eq(AlarmRecordDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode())
        );
        result.setUnconfirmedBeforeToday(BigDecimal.valueOf(unconfirmedBeforeToday));
        return result;
    }
    
    /**
     * 今日工单总数
     */
    public ReportOrderTodayTotalAlarmVO fixedAlarmOrderReportOnToday() {
        ReportOrderTodayTotalAlarmVO result = ReportOrderTodayTotalAlarmVO.ofWithDefaultValue();
        
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        LocalDateTime beginOfToday = todayTimes[0];
        long totalToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        
        LocalDateTime[] yesterdayTimes = LocalDateTimeUtils.yesterday();
        long totalYesterday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(yesterdayTimes[0]), formatNormal(yesterdayTimes[1]))
        );
        
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.currentMonth(beginOfToday);
        long totalCurrMonth = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(currMonthTimes[0]), formatNormal(currMonthTimes[1]))
        );
        
        LocalDateTime[] currentYearTimes = LocalDateTimeUtils.currentYear(beginOfToday);
        long totalCurrYear = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(currentYearTimes[0]), formatNormal(currentYearTimes[1]))
        );
        
        result.setTotalToday(BigDecimal.valueOf(totalToday));
        result.setCurrMonth(BigDecimal.valueOf(totalCurrMonth));
        result.setCurrYear(BigDecimal.valueOf(totalCurrYear));
        // 环比
        result.setRingRateToday(getRingRate(BigDecimal.valueOf(totalToday), BigDecimal.valueOf(totalYesterday)));
        
        return result;
    }
    
    /**
     * 待处理工单数
     */
    public ReportOrderUncommitRecordVO fixedUncommitAlarmOrderReport() {
        ReportOrderUncommitRecordVO result = ReportOrderUncommitRecordVO.ofWithDefaultValue();
        // 今日已确认
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        LocalDateTime beginOfToday = todayTimes[0];
        long confirmedToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime, formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
                        .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.handled.getCode())
        );
        result.setConfirmedToday(BigDecimal.valueOf(confirmedToday));
        
        // 今日新增告警总数
        long increaseOnToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime, formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        result.setIncreaseOnToday(BigDecimal.valueOf(increaseOnToday));
        
        // 非今天的待确认告警总数
        long unconfirmedBeforeToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .lt(AlarmOrderDO::getCreateTime, beginOfToday)
                        .ne(AlarmOrderDO::getState, AlarmOrderStateEnum.handled.getCode())
        );
        result.setUnconfirmedBeforeToday(BigDecimal.valueOf(unconfirmedBeforeToday));
        return result;
    }
    
    public List<KeyValue<String, BigDecimal>> countAlarmRecordByAlarmLevel(ReportAlarmReqVO reqVO) {
        List<Map<String, Object>> mapList = alarmRecordService.listMaps(
                Wrappers.<AlarmRecordDO>query()
                        .select("alarm_level as key", "count(*) as value")
                        .groupBy("alarm_level")
        );
        return mapList.stream()
                .map(m -> {
                    String alarmLevel = getAlarmLevelDescription((Integer) m.get("alarm_level"));
                    return new KeyValue<>(
                            alarmLevel,
                            Optional.ofNullable((long) m.get("value")).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO)
                    );
                })
                .toList();
    }
    
    /**
     * alarmLevel 转换成对应文字描述
     *
     * @param level 告警等级
     */
    private String getAlarmLevelDescription(Integer level) {
        return switch (level) {
            case 1 -> "紧急";
            case 2 -> "重要";
            case 3 -> "一般";
            case 4 -> "通知";
            default -> "未知级别";
        };
    }
    
    /**
     * 告警事件趋势
     */
    public List<KeyValue<String, BigDecimal>> trendAlarmRecordByMonth(ReportAlarmReqVO reqVO) {
        DateIntervalEnum interval = DateIntervalEnum.valueOf(reqVO.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), interval);
        return dateRangeList.stream()
                .map(months -> new KeyValue<String, BigDecimal>(
                        months[0].getMonth() + interval.getName(),
                        BigDecimal.valueOf(
                                alarmRecordService.count(
                                        Wrappers.<AlarmRecordDO>lambdaQuery()
                                                .between(AlarmRecordDO::getCreateTime, months[0], months[1])
                                )
                        )
                ))
                .toList();
    }
    
    /**
     * 告警排行TOP5
     * @param reqVO 其中类型：1设备，2位置,3规则
     */
    public List<KeyValue<String, BigDecimal>> alarmRecordTop5(ReportAlarmReqVO reqVO) {
        if (ObjectUtil.isNull(reqVO) || ObjectUtil.isNull(reqVO.getType())) {
            throw exception("类型参数不能为空");
        }
        QueryWrapper<AlarmRecordDO> queryWrapper = Wrappers.<AlarmRecordDO>query();
        queryWrapper.between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                .last("limit 5");
        if (1 == reqVO.getType()) {
            // 1设备：根据产品名称（产品管理）倒序统计告警事件数TOP5
            queryWrapper.select("device_product_id", "device_product_name as key", "count(*) as value")
                    .groupBy("device_product_id", "_key")
                    .orderByDesc("value");
        } else if (2 == reqVO.getType()) {
            // 2区域：根据设备安装位置（安装位置-按楼层）倒序统计告警事件数TOP5
            queryWrapper.select("device_space_id", "device_space as _key", "count(*) as value")
                    .groupBy("device_space_id", "_key")
                    .orderByDesc("value");
        } else if (3 == reqVO.getType()) {
            // 3规则：根据触发告警规则（告警名称）倒序统计告警事件数TOP5
            queryWrapper.select("rule_id", "alarm_rule as _key", "count(*) as value")
                    .groupBy("rule_id", "_key")
                    .orderByDesc("value");
        } else {
            throw exception("非法参数类型");
        }
        return alarmRecordService.listMaps(queryWrapper)
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("value"))
                ))
                .toList();
    }
    
    /**
     * 处理结果
     */
    public List<KeyValue<String, BigDecimal>> alarmRecordHandleResult(ReportAlarmReqVO reqVO) {
        return alarmRecordService.listMaps(
                        Wrappers.<AlarmRecordDO>query()
                                .select("handle_result", "count(*) as value", """
                                            CASE
                                                WHEN handle_result = 0 THEN '系统误报'
                                                WHEN handle_result = 1 THEN '自动消警'
                                                WHEN handle_result = 2 THEN '手动消警'
                                                WHEN handle_result = 3 THEN '手动派单'
                                                ELSE '未知状态'
                                            END AS _key
                                        """)
                                .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("value"))
                ))
                .toList();
    }
    
    /**
     * 告警工单趋势
     */
    public List<KeyValue<String, BigDecimal>> alarmOrderTrend(ReportAlarmReqVO reqVO) {
        DateIntervalEnum interval = DateIntervalEnum.valueOf(reqVO.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), interval);
        return dateRangeList.stream()
                .map(months -> new KeyValue<String, BigDecimal>(
                        months[0].getMonth() + interval.getName(),
                        BigDecimal.valueOf(
                                alarmOrderService.count(
                                        Wrappers.<AlarmOrderDO>lambdaQuery()
                                                .between(AlarmOrderDO::getCreateTime, months[0], months[1])
                                )
                        )
                ))
                .toList();
    }
    
    /**
     * 工单耗时
     */
    public List<KeyValue<String, BigDecimal>> alarmOrderCostTime(ReportAlarmReqVO reqVO) {
        return alarmRecordService.listMaps(
                        Wrappers.<AlarmRecordDO>query()
                                .select("handle_result", "count(*) as value", """
                                            CASE
                                                WHEN cost_time >= 0 and cost_time <= 30*60*1000 THEN '0.5小时内'
                                                WHEN cost_time > 30*60*1000 and cost_time <= 2*60*60*1000 THEN '0.5-2小时'
                                                WHEN cost_time > 2*60*60*1000 and cost_time <= 6*60*60*1000 THEN '2-6小时'
                                                WHEN cost_time > 6*60*60*1000 and cost_time <= 24*60*60*1000 THEN '6-24小时'
                                                WHEN cost_time > 24*60*60*1000 and cost_time <= 48*60*60*1000 THEN '24小时-2天'
                                                WHEN cost_time > 48*60*60*1000 THEN '2天以上'
                                                ELSE '未知状态'
                                            END AS _key
                                        """)
                                .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("value"))
                ))
                .toList();
    }
}

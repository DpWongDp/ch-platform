package com.sn.platform.module.security.service.alarmrecord.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.nacos.shaded.com.google.common.collect.Maps;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.controller.admin.alarmrecord.report.*;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.enums.alarmorder.AlarmOrderStateEnum;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import com.sn.platform.module.security.service.alarmorder.AlarmOrderService;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.hutool.core.date.LocalDateTimeUtil.formatNormal;
import static com.sn.platform.framework.common.enums.DateIntervalEnum.HOUR;
import static com.sn.platform.framework.common.enums.DateIntervalEnum.valueOf;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.getDimensionNameOf;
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
    private final TenantApi tenantApi;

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
                        .between(AlarmRecordDO::getAlarmTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        // 昨天
        LocalDateTime[] yesterdayTimes = LocalDateTimeUtils.yesterday();
        long totalYesterday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime,
                                formatNormal(yesterdayTimes[0]), formatNormal(yesterdayTimes[1]))
        );
        // 当月
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.currentMonth(beginOfToday);
        long totalCurrMonth = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime,
                                formatNormal(currMonthTimes[0]), formatNormal(currMonthTimes[1]))
        );
        // 当年
        LocalDateTime[] currentYearTimes = LocalDateTimeUtils.currentYear(beginOfToday);
        long totalCurrYear = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime,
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
        LocalDateTime endOfToday = todayTimes[1];
        long confirmedToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime, formatNormal(beginOfToday), formatNormal(endOfToday))
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.confirmed.getCode())
        );
        result.setConfirmedToday(BigDecimal.valueOf(confirmedToday));

        // 今日新增告警总数
        long increaseOnToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime, formatNormal(beginOfToday), formatNormal(endOfToday))
        );
        result.setIncreaseOnToday(BigDecimal.valueOf(increaseOnToday));

        // 非今天的待确认告警总数
        long unconfirmedBeforeToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .lt(AlarmRecordDO::getAlarmTime, endOfToday)
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode())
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
        LocalDateTime endOfToday = todayTimes[1];
        long confirmedToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime, formatNormal(beginOfToday), formatNormal(endOfToday))
                        .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLED.getCode())
        );
        result.setConfirmedToday(BigDecimal.valueOf(confirmedToday));

        // 今日新增告警总数
        long increaseOnToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime, formatNormal(beginOfToday), formatNormal(endOfToday))
        );
        result.setIncreaseOnToday(BigDecimal.valueOf(increaseOnToday));

        // 非今天的待确认告警总数
        long unconfirmedBeforeToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .lt(AlarmOrderDO::getCreateTime, endOfToday)
                        .ne(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLED.getCode())
        );
        result.setUnconfirmedBeforeToday(BigDecimal.valueOf(unconfirmedBeforeToday));
        return result;
    }

    public List<KeyValue<String, BigDecimal>> countAlarmRecordByAlarmLevel(ReportAlarmReqVO reqVO) {
        List<Map<String, Object>> mapList = alarmRecordService.listMaps(
                Wrappers.<AlarmRecordDO>query()
                        .select("alarm_level as _key", "count(*) as _value")
                        .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                        .groupBy("_key")
        );
        return mapList.stream()
                .map(m -> {
                    String alarmLevel = getAlarmLevelDescription((Integer) m.get("_key"));
                    return new KeyValue<>(
                            alarmLevel,
                            Optional.ofNullable((long) m.get("_value")).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO)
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
        DateIntervalEnum interval = valueOf(reqVO.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                LocalDateTimeUtil.parse(reqVO.getStartTime(), "yyyy-MM-dd HH:mm:ss"),
                LocalDateTimeUtil.parse(reqVO.getEndTime(), "yyyy-MM-dd HH:mm:ss"), interval);
        return dateRangeList.stream()
                .map(dateTimes -> new KeyValue<>(
                        getDimensionNameOf(dateTimes[0], interval),
                        BigDecimal.valueOf(
                                alarmRecordService.count(
                                        Wrappers.<AlarmRecordDO>lambdaQuery()
                                                .between(AlarmRecordDO::getAlarmTime, dateTimes[0], dateTimes[1])
                                )
                        )
                ))
                .toList();
    }

    /**
     * 告警排行TOP5
     *
     * @param reqVO 其中类型：1设备，2位置,3规则
     */
    public List<KeyValue<String, BigDecimal>> alarmRecordTop5(ReportAlarmReqVO reqVO) {
        if (ObjectUtil.isNull(reqVO) || ObjectUtil.isNull(reqVO.getType())) {
            throw exception("类型参数不能为空");
        }
        QueryWrapper<AlarmRecordDO> queryWrapper = Wrappers.query();
        if (ObjectUtil.isAllNotEmpty(reqVO.getStartTime(), reqVO.getEndTime())) {
            queryWrapper.between("create_time", reqVO.getStartTime(), reqVO.getEndTime());
        }
        queryWrapper.last("limit 5");
        if (1 == reqVO.getType()) {
            // 1设备：根据产品名称（产品管理）倒序统计告警事件数TOP5
            queryWrapper.select("device_product_id", "device_product_name as _key", "count(*) as _value")
                    .groupBy("device_product_id", "_key")
                    .isNotNull("device_product_name")
                    .orderByDesc("_value");
        } else if (2 == reqVO.getType()) {
            // 2区域：根据设备安装位置（安装位置-按楼层）倒序统计告警事件数TOP5
            queryWrapper.select("device_space_id", "device_space as _key", "count(*) as _value")
                    .isNotNull("device_space")
                    .groupBy("device_space_id", "_key")
                    .orderByDesc("_value");
        } else if (3 == reqVO.getType()) {
            // 3规则：根据触发告警规则（告警名称）倒序统计告警事件数TOP5
            queryWrapper.select("rule_id", "alarm_rule as _key", "count(*) as _value")
                    .isNotNull("alarm_rule")
                    .groupBy("rule_id", "_key")
                    .orderByDesc("_value");
        } else {
            throw exception("非法参数类型");
        }
        return alarmRecordService.listMaps(queryWrapper)
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("_value"))
                ))
                .toList();
    }

    /**
     * 处理结果
     */
    public List<KeyValue<String, BigDecimal>> alarmRecordHandleResult(ReportAlarmReqVO reqVO) {
        return alarmRecordService.listMaps(
                        Wrappers.<AlarmRecordDO>query()
                                .select("handle_result", "count(*) as _value", """
                                            CASE
                                                WHEN handle_result = 0 THEN '系统误报'
                                                WHEN handle_result = 1 THEN '自动消警'
                                                WHEN handle_result = 2 THEN '手动消警'
                                                WHEN handle_result = 3 THEN '手动派单'
                                                ELSE '未知状态'
                                            END AS _key
                                        """)
                                .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                                .eq("handle_suggestion", "已处理")
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("_value"))
                ))
                .toList();
    }

    /**
     * 告警工单趋势
     */
    public List<KeyValue<String, BigDecimal>> alarmOrderTrend(ReportAlarmReqVO reqVO) {
        DateIntervalEnum interval = valueOf(reqVO.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                LocalDateTimeUtil.parse(reqVO.getStartTime(), "yyyy-MM-dd HH:mm:ss"),
                LocalDateTimeUtil.parse(reqVO.getEndTime(), "yyyy-MM-dd HH:mm:ss"), interval);
        return dateRangeList.stream()
                .map(dateTimes -> new KeyValue<>(
                        getDimensionNameOf(dateTimes[0], interval),
                        BigDecimal.valueOf(
                                alarmOrderService.count(
                                        Wrappers.<AlarmOrderDO>lambdaQuery()
                                                .between(AlarmOrderDO::getCreateTime, dateTimes[0], dateTimes[1])
                                )
                        )
                ))
                .toList();
    }

    /**
     * 工单耗时
     */
    public List<KeyValue<String, BigDecimal>> alarmOrderCostTime(ReportAlarmReqVO reqVO) {
        // 1.定义固定的时间区间顺序
        List<String> orderKeys = Arrays.asList(
                "0.5小时内",
                "0.5-2小时",
                "2-6小时",
                "6-24小时",
                "24小时-2天",
                "2天以上",
                "未知状态"
        );

        // 2.查询数据库
        List<Map<String, Object>> list = alarmOrderService.listMaps(
                Wrappers.<AlarmOrderDO>query()
                        .select("count(*) as _value", """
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
                        .isNotNull(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getCostTime)))
                        .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                        .groupBy("_key")
        );

        // 3.转换成 Map，方便查找
        Map<String, BigDecimal> resultMap = new HashMap<>();
        for (Map<String, Object> map : list) {
            String key = (String) map.get("_key");
            BigDecimal value = BigDecimal.valueOf((long) map.get("_value"));
            resultMap.put(key, value);
        }

        // 4.按固定顺序构造返回结果
        List<KeyValue<String, BigDecimal>> result = new ArrayList<>();
        for (String key : orderKeys) {
            BigDecimal value = resultMap.getOrDefault(key, BigDecimal.ZERO);
            result.add(new KeyValue<>(key, value));
        }
        return result;
    }

    /**
     * 驾驶舱-安防(园区)-事件统计-告警事件
     */
    public CockpitAlarmRecordParkVO statisticsAlarmRecordCockpitOnTodayByPark() {
        CockpitAlarmRecordParkVO resultVO = CockpitAlarmRecordParkVO.ofWithDefaultValue();
        LocalDateTime[] today = LocalDateTimeUtils.today();
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(today[0], today[1], HOUR);
        dateRangeList.forEach(dr -> {
            // 维度名称
            String key = dr[0].getHour() + HOUR.getName();
            // 已确认数
            long confirmedTotal = alarmRecordService.count(Wrappers.<AlarmRecordDO>lambdaQuery()
                    .between(AlarmRecordDO::getAlarmTime, dr[0], dr[1])
                    .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.confirmed.getCode()));
            KeyValue<String, BigDecimal> confirmed = new KeyValue<>(key, BigDecimal.valueOf(confirmedTotal));
            resultVO.getConfirmedList().add(confirmed);
            // 未确认数
            long unconfirmedTotal = alarmRecordService.count(Wrappers.<AlarmRecordDO>lambdaQuery()
                    .between(AlarmRecordDO::getAlarmTime, dr[0], dr[1])
                    .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode()));
            KeyValue<String, BigDecimal> unconfirmed = new KeyValue<>(key, BigDecimal.valueOf(unconfirmedTotal));
            resultVO.getUnconfirmedList().add(unconfirmed);
        });

        // 累计未确认告警总数
        long totalUnconfirmed = alarmRecordService.count(Wrappers.<AlarmRecordDO>lambdaQuery()
                .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode()));
        resultVO.setTotalUnconfirmed(BigDecimal.valueOf(totalUnconfirmed));
        return resultVO;
    }

    /**
     * 驾驶舱-安防(园区)-事件统计-告警工单
     */
    public CockpitAlarmOrderParkVO statisticsAlarmOrderCockpitOnTodayByPark() {
        CockpitAlarmOrderParkVO resultVO = CockpitAlarmOrderParkVO.ofWithDefaultValue();
        LocalDateTime[] today = LocalDateTimeUtils.today();
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(today[0], today[1], HOUR);
        dateRangeList.forEach(dr -> {
            // 维度名称
            String key = dr[0].getHour() + HOUR.getName();
            // 处理中
            long confirmedTotal = alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                    .between(AlarmOrderDO::getCreateTime, dr[0], dr[1])
                    .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLING.getCode()));
            KeyValue<String, BigDecimal> confirmed = new KeyValue<>(key, BigDecimal.valueOf(confirmedTotal));
            resultVO.getHandledList().add(confirmed);
            // 已处理
            long unconfirmedTotal = alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                    .between(AlarmOrderDO::getCreateTime, dr[0], dr[1])
                    .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLED.getCode()));
            KeyValue<String, BigDecimal> unconfirmed = new KeyValue<>(key, BigDecimal.valueOf(unconfirmedTotal));
            resultVO.getHandledList().add(unconfirmed);
        });

        // 累计处理中工单总数
        long totalUnconfirmed = alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLING.getCode()));
        resultVO.setTotalHandling(BigDecimal.valueOf(totalUnconfirmed));
        return resultVO;
    }

    /**
     * 驾驶舱-安防(园区)-事件分析-告警等级
     */
    public List<KeyValue<String, BigDecimal>> analysisAlarmOrderCockpitByAlarmLevelByPark(ReportAlarmReqVO reqVO) {
        return alarmRecordService.listMaps(
                        Wrappers.<AlarmRecordDO>query()
                                .select("alarm_level as _key", "count(*) as _value")
                                .between(StrUtil.toUnderlineCase(FieldUtils.val(AlarmRecordDO::getCreateTime)),
                                        reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        convertAlarmRecordLevel((Integer) map.get("_key")),
                        BigDecimal.valueOf((long) map.getOrDefault("_value", 0)))
                )
                .collect(Collectors.toList());
    }

    /**
     * 转换告警记录等级
     *
     * @param level 1紧急，2重要，3一般，4通知
     */
    private String convertAlarmRecordLevel(Integer level) {
        switch (level) {
            case 1 -> {
                return "紧急";
            }
            case 2 -> {
                return "重要";
            }
            case 3 -> {
                return "一般";
            }
            case 4 -> {
                return "通知";
            }
            default -> {
                return "未知";
            }
        }
    }

    /**
     * 驾驶舱-安防(园区)-事件分析-告警类型
     */
    public List<KeyValue<String, BigDecimal>> analysisAlarmOrderCockpitByAlarmTypeByPark(ReportAlarmReqVO reqVO) {
        return alarmRecordService.listMaps(
                        Wrappers.<AlarmRecordDO>query()
                                .select("alarm_type as _key", "count(*) as _value")
                                .between(StrUtil.toUnderlineCase(FieldUtils.val(AlarmRecordDO::getCreateTime)),
                                        reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        convertAlarmRecordType((Integer) map.get("_key")),
                        BigDecimal.valueOf((long) map.getOrDefault("_value", 0)))
                )
                .collect(Collectors.toList());
    }


    /**
     * 转换告警记录等级
     *
     * @param type 1安防报警，2能源报警，3故障报警
     */
    private String convertAlarmRecordType(Integer type) {
        switch (type) {
            case 1 -> {
                return "安防报警";
            }
            case 2 -> {
                return "能源报警";
            }
            case 3 -> {
                return "故障报警";
            }
            default -> {
                return "未知";
            }
        }
    }

    /**
     * 驾驶舱-安防(园区)-事件分析-工单完结情况
     */
    public CockpitAlarmOrderFinishSituationVO analysisAlarmOrderCockpitByFinishSituationByPark(ReportAlarmReqVO reqVO) {
        CockpitAlarmOrderFinishSituationVO resultVO = CockpitAlarmOrderFinishSituationVO.ofWithDefaultValue();
        List<KeyValue<String, BigDecimal>> dataList = alarmOrderService.listMaps(
                        Wrappers.<AlarmOrderDO>query()
                                .select("count(*) as _value", """
                                            CASE
                                                WHEN cost_time >= 0 and cost_time <= 8*60*60*1000 THEN '0-8h'
                                                WHEN cost_time > 8*60*60*1000 and cost_time <= 24*60*60*1000 THEN '8-24h'
                                                WHEN cost_time > 24*60*60*1000 and cost_time <= 48*60*60*1000 THEN '24-48小时'
                                                WHEN cost_time > 48*60*60*1000 THEN '48h以上'
                                                ELSE '未知状态'
                                            END AS _key
                                        """)
                                .isNotNull(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getCostTime)))
                                .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("_value"))
                ))
                .toList();
        // 列表
        resultVO.setDatas(dataList);

        // 总订单数
        resultVO.setTotalOrder(
                BigDecimal.valueOf(alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime, reqVO.getStartTime(), reqVO.getEndTime())))
        );
        // 总耗时
        BigDecimal totalCostTime = alarmOrderService.listMaps(
                        Wrappers.<AlarmOrderDO>query()
                                .select("sum(cost_time) as _value")
                                .between(StrUtil.toUnderlineCase(FieldUtils.val(AlarmRecordDO::getCreateTime)),
                                        reqVO.getStartTime(), reqVO.getEndTime())
                                .isNotNull(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getCostTime)))
                                .eq(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getState)), AlarmOrderStateEnum.HANDLED.getCode())
                ).stream()
                .filter(Objects::nonNull)
                .map(map -> (BigDecimal) Optional.ofNullable(map.get("_value")).orElse(BigDecimal.ZERO))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        // 平均耗时
        resultVO.setAvgCostTime(
                Optional.of(totalCostTime)
                        .filter(ct -> ObjectUtil.notEqual(ct, BigDecimal.ZERO)
                                && ObjectUtil.notEqual(resultVO.getTotalOrder(), BigDecimal.ZERO))
                        .map(ct -> ct.divide(resultVO.getTotalOrder(), 2, RoundingMode.HALF_UP))
                        .orElse(BigDecimal.ZERO)
        );
        return resultVO;
    }

    /**
     * 驾驶舱-安防(集团)-事件统计-告警事件
     * <br>
     * 数据源同园区测，集团需要兼容多个租户信息
     */
    @MultiTenant
    public CockpitRecordTodayVO statisticsAlarmRecordCockpitOnTodayByGroup() {
        CockpitRecordTodayVO resultVO = CockpitRecordTodayVO.ofWithDefaultValue();

        LocalDateTime[] times = LocalDateTimeUtils.today();
        // 累计处理中记录总数
        long totalUnconfirmed = alarmRecordService.count(Wrappers.<AlarmRecordDO>lambdaQuery()
                .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode()));
        resultVO.setTotalUnconfirmed(BigDecimal.valueOf(totalUnconfirmed));

        // 今天未确认记录总数
        long todayUnconfirmed = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode())
                        .between(AlarmRecordDO::getAlarmTime, times[0], times[1])
        );
        resultVO.setTodayUnconfirmed(BigDecimal.valueOf(todayUnconfirmed));

        // 今天已确认记录总数
        long todayConfirmed = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.confirmed.getCode())
                        .between(AlarmRecordDO::getAlarmTime, times[0], times[1])
        );
        resultVO.setTodayConfirmed(BigDecimal.valueOf(todayConfirmed));

        // 今日工单总数
        resultVO.setTodayTotal(BigDecimal.valueOf(totalUnconfirmed + todayConfirmed));

        return resultVO;
    }

    /**
     * 驾驶舱-安防(集团)-事件统计-告警工单
     * <br>
     * 数据源同园区测，集团需要兼容多个租户信息
     */
    @MultiTenant
    public CockpitOrderTodayVO statisticsAlarmOrderCockpitOnTodayByGroup() {
        CockpitOrderTodayVO resultVO = CockpitOrderTodayVO.ofWithDefaultValue();

        LocalDateTime[] times = LocalDateTimeUtils.today();
        // 累计处理中工单总数
        long totalUnconfirmed = alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLING.getCode()));
        resultVO.setTotalUnconfirmed(BigDecimal.valueOf(totalUnconfirmed));

        // 今天处理中工单总数
        long todayUnconfirmed = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLING.getCode())
                        .between(AlarmOrderDO::getCreateTime, times[0], times[1])
        );
        resultVO.setTodayUnconfirmed(BigDecimal.valueOf(todayUnconfirmed));

        // 今天已处理工单总数
        long todayConfirmed = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .eq(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLED.getCode())
                        .between(AlarmOrderDO::getCreateTime, times[0], times[1])
        );
        resultVO.setTodayConfirmed(BigDecimal.valueOf(todayConfirmed));

        // 今日工单总数
        resultVO.setTodayTotal(BigDecimal.valueOf(totalUnconfirmed + todayConfirmed));

        return resultVO;
    }

    /**
     * 驾驶舱-安防(园区)-事件分析-告警事件统计
     *
     * @return [{"name": "京广园区", "通知": 100, ... ,"一般": "200"}]
     */
    @MultiTenant
    public List<Map<String, Object>> analysisAlarmOrderCockpitByAlarmLevelByGroup(
            ReportAlarmReqVO reqVO
    ) {
        List<TenantSimpleRespDTO> tenantRespDTOList = tenantApi.getTenantList().getCheckedData();
        return tenantRespDTOList
                .stream()
                .filter(Objects::nonNull)
                .map(tenant -> {
                    Long oldTenantId = TenantContextHolder.getTenantId();
                    List<KeyValue<String, BigDecimal>> resultByAlarmLevel = countAlarmRecordByAlarmLevel(reqVO);
                    Map<String, Object> resultMap = Maps.newHashMap();
                    resultMap.put("name", tenant.getName());
                    if (CollectionUtil.isNotEmpty(resultByAlarmLevel)) {
                        resultByAlarmLevel.forEach(al -> resultMap.put(al.getKey(), al.getValue()));
                    }
                    TenantContextHolder.setTenantId(oldTenantId);
                    return resultMap;
                })
                .toList();
    }

    /**
     * 驾驶舱-安防(园区)-事件分析-告警事件统计
     *
     * @return [{"周界入侵": 100, "属性告警": 200}
     */
    @MultiTenant
    public List<KeyValue<String, BigDecimal>> analysisAlarmOrderCockpitByAlarmTypeByGroup(ReportAlarmReqVO reqVO) {
        return analysisAlarmOrderCockpitByAlarmTypeByPark(reqVO);
    }

    /**
     * 驾驶舱-安防(园区)-告警工单分析-告警工单统计
     *
     * @return [{"京广园区": 100, "摩登大道": 200}]
     */
    @MultiTenant
    public List<KeyValue<String, BigDecimal>> statisticAlarmOrderCockpitByTenantsByGroup(ReportAlarmReqVO reqVO) {
        List<TenantSimpleRespDTO> tenantRespDTOList = tenantApi.getTenantList().getCheckedData();
        return tenantRespDTOList
                .stream()
                .filter(Objects::nonNull)
                .map(tenant -> {
                    Long oldTenantId = TenantContextHolder.getTenantId();
                    long total = alarmOrderService.count(
                            Wrappers.<AlarmOrderDO>lambdaQuery()
                                    .between(AlarmOrderDO::getCreateTime, reqVO.getStartTime(), reqVO.getEndTime())
                    );
                    KeyValue<String, BigDecimal> result = new KeyValue<>(tenant.getName(), BigDecimal.valueOf(total));
                    TenantContextHolder.setTenantId(oldTenantId);
                    return result;
                })
                .toList();
    }

    /**
     * 驾驶舱-安防(集团)-告警工单分析-告警工单数
     */
    @MultiTenant
    public CockpitAlarmOrderFinishSituationGroupVO analysisAlarmOrderCockpitByFinishSituationByGroup(
            ReportAlarmReqVO reqVO
    ) {
        CockpitAlarmOrderFinishSituationGroupVO resultVO = CockpitAlarmOrderFinishSituationGroupVO.ofWithDefaultValue();
        // 工单耗时
        List<KeyValue<String, BigDecimal>> dataList = alarmOrderService.listMaps(
                        Wrappers.<AlarmOrderDO>query()
                                .select("count(*) as _value", """
                                            CASE
                                                WHEN cost_time >= 0 and cost_time <= 8*60*60*1000 THEN '0-8h'
                                                WHEN cost_time > 8*60*60*1000 and cost_time <= 24*60*60*1000 THEN '8-24h'
                                                WHEN cost_time > 24*60*60*1000 and cost_time <= 48*60*60*1000 THEN '24-48小时'
                                                WHEN cost_time > 48*60*60*1000 THEN '48h以上'
                                                ELSE '未知状态'
                                            END AS _key
                                        """)
                                .isNotNull(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getCostTime)))
                                .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        (String) map.get("_key"),
                        BigDecimal.valueOf((long) map.get("_value"))
                ))
                .toList();
        resultVO.setDatas(dataList);

        // 工单数
        long total = alarmOrderService.count(Wrappers.<AlarmOrderDO>lambdaQuery()
                .between(AlarmOrderDO::getCreateTime, reqVO.getStartTime(), reqVO.getEndTime()));
        resultVO.setTotalOrder(BigDecimal.valueOf(total));
        Map<String, Object> costTimeMap = alarmOrderService.getMap(
                Wrappers.<AlarmOrderDO>query()
                        .select("ifnull(sum(ifnull(cost_time, 0)), 0) as _value")
                        .isNotNull(StrUtil.toUnderlineCase(FieldUtils.val(AlarmOrderDO::getCostTime)))
                        .between("create_time", reqVO.getStartTime(), reqVO.getEndTime())
        );
        // 平均耗时
        resultVO.setAvgCostTime(
                Optional.of((BigDecimal) costTimeMap.get("_value"))
                        .filter(ct -> ObjectUtil.notEqual(resultVO.getTotalOrder(), BigDecimal.ZERO))
                        .map(res -> res.divide(resultVO.getTotalOrder(), 2, RoundingMode.HALF_UP))
                        .orElse(BigDecimal.ZERO)
        );
        return resultVO;
    }

    /**
     * 首页(驾驶舱)-告警记录统计
     * @return 统计数据
     */
    public HomeRecordStatisticRespVO statisticsAlarmRecordHome(){
        HomeRecordStatisticRespVO result = HomeRecordStatisticRespVO.of();
        // 当天
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        long totalToday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        result.setTotalToday(BigDecimal.valueOf(totalToday));
        // 昨天
        LocalDateTime[] yesterdayTimes = LocalDateTimeUtils.yesterday();
        long totalYesterday = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .between(AlarmRecordDO::getAlarmTime,
                                formatNormal(yesterdayTimes[0]), formatNormal(yesterdayTimes[1]))
        );
        result.setTotalYesterday(BigDecimal.valueOf(totalYesterday));
        result.setRingRateToday(getRingRate(BigDecimal.valueOf(totalToday), BigDecimal.valueOf(totalYesterday)));
        return result;
    }

    /**
     * 首页(驾驶舱)-告警工单统计
     * @return 统计数据
     */
    public HomeOrderStatisticRespVO statisticsAlarmOrder(){
        HomeOrderStatisticRespVO result = HomeOrderStatisticRespVO.of();
        LocalDateTime[] todayTimes = LocalDateTimeUtils.today();
        //今日告警工单总数
        long totalToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
        );
        result.setTotal(BigDecimal.valueOf(totalToday));
        //今日待处理工单总数
        long unconfirmedBeforeToday = alarmOrderService.count(
                Wrappers.<AlarmOrderDO>lambdaQuery()
                        .between(AlarmOrderDO::getCreateTime,
                                formatNormal(todayTimes[0]), formatNormal(todayTimes[1]))
                        .ne(AlarmOrderDO::getState, AlarmOrderStateEnum.HANDLED.getCode())
        );
        result.setUnconfirmedTotal(BigDecimal.valueOf(unconfirmedBeforeToday));
        return result;
    }
}

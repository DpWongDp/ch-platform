package com.sn.platform.module.security.controller.admin.alarmrecord;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.alarmrecord.report.*;
import com.sn.platform.module.security.service.alarmrecord.report.AlarmReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>告警记录报表</h1>
 *
 * @author laona
 * @since 2024-11-04
 */
@Tag(name = "管理后台 - 告警记录报表")
@RestController
@RequestMapping("/security/alarm-report")
@Validated
public class AlarmRecordReportController {
    
    @Resource
    private AlarmReportServiceImpl alarmReportService;
    
    @GetMapping("/record/fixed-today")
    @Operation(summary = "今日告警总数")
    @PermitAll
    public CommonResult<ReportRecordTodayTotalAlarmVO> fixedAlarmRecordReportOnToday() {
        return success(alarmReportService.fixedAlarmRecordReportOnToday());
    }
    
    @GetMapping("/record/fixed-unconfirmed")
    @Operation(summary = "待确认告警数")
    @PermitAll
    public CommonResult<ReportRecordUnconfirmedRecordVO> fixedUnconfirmedAlarmRecordReport() {
        return success(alarmReportService.fixedUnconfirmedAlarmRecordReport());
    }
    
    @GetMapping("/order/fixed-today")
    @Operation(summary = "今日工单总数")
    @PermitAll
    public CommonResult<ReportOrderTodayTotalAlarmVO> fixedAlarmOrderReportOnToday() {
        return success(alarmReportService.fixedAlarmOrderReportOnToday());
    }
    
    @GetMapping("/order/fixed-uncommit")
    @Operation(summary = "待处理工单数")
    @PermitAll
    public CommonResult<ReportOrderUncommitRecordVO> fixedUncommitAlarmOrderReport() {
        return success(alarmReportService.fixedUncommitAlarmOrderReport());
    }
    
    @PostMapping("/record/level")
    @Operation(summary = "告警级别")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> countAlarmRecordByAlarmLevel(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.countAlarmRecordByAlarmLevel(reqVO));
    }
    
    @PostMapping("/record/trend")
    @Operation(summary = "告警趋势")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> trendAlarmRecordByMonth(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.trendAlarmRecordByMonth(reqVO));
    }
    
    @PostMapping("/record/trend/5")
    @Operation(summary = "告警排行TOP5")
    @PermitAll
    @Parameters(value = {
            @Parameter(name = "reqVO.type", example = "[1,2,3]", description = "类型：1设备，2位置,3规则")
    })
    public CommonResult<List<KeyValue<String, BigDecimal>>> alarmRecordTop5(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.alarmRecordTop5(reqVO));
    }
    
    @PostMapping("/record/handle-result")
    @Operation(summary = "处理结果")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> alarmRecordHandleResult(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.alarmRecordHandleResult(reqVO));
    }
    
    @PostMapping("/order/trend")
    @Operation(summary = "告警工单趋势")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> alarmOrderTrend(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.alarmOrderTrend(reqVO));
    }
    
    @PostMapping("/order/cost-time")
    @Operation(summary = "告警工单耗时")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> alarmOrderCostTime(
            @Validated @RequestBody ReportAlarmReqVO reqVO) {
        return success(alarmReportService.alarmOrderCostTime(reqVO));
    }
    
    @GetMapping("/cockpit/park/record/statistic")
    @Operation(summary = "驾驶舱-安防(园区)-事件统计-告警事件")
    @PermitAll
    public CommonResult<CockpitAlarmRecordParkVO> statisticsAlarmRecordCockpitOnTodayByPark() {
        return success(alarmReportService.statisticsAlarmRecordCockpitOnTodayByPark());
    }
    
    @GetMapping("/cockpit/park/order/statistic")
    @Operation(summary = "驾驶舱-安防(园区)-事件统计-告警工单")
    @PermitAll
    public CommonResult<CockpitAlarmOrderParkVO> statisticsAlarmOrderCockpitOnTodayByPark() {
        return success(alarmReportService.statisticsAlarmOrderCockpitOnTodayByPark());
    }
    
    @PostMapping("/cockpit/park/record/alarm-level/analysis")
    @Operation(summary = "驾驶舱-安防(园区)-事件分析-告警等级")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> analysisAlarmOrderCockpitByAlarmLevelByPark(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByAlarmLevelByPark(reqVO));
    }
    
    @PostMapping("/cockpit/park/record/alarm-type/analysis")
    @Operation(summary = "驾驶舱-安防(园区)-事件分析-告警类型")
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> analysisAlarmOrderCockpitByAlarmTypeByPark(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByAlarmTypeByPark(reqVO));
    }
    
    @PostMapping("/cockpit/park/order/finish-situation")
    @Operation(summary = "驾驶舱-安防(园区)-事件分析-工单完结情况")
    @PermitAll
    public CommonResult<CockpitAlarmOrderFinishSituationVO> analysisAlarmOrderCockpitByFinishSituationByPark(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByFinishSituationByPark(reqVO));
    }
    
    @GetMapping("/cockpit/group/record/statistic")
    @Operation(summary = "驾驶舱-安防(集团)-安防事件-告警事件")
    @PermitAll
    public CommonResult<CockpitRecordTodayVO> statisticsAlarmRecordCockpitOnTodayByGroup() {
        return success(alarmReportService.statisticsAlarmRecordCockpitOnTodayByGroup());
    }
    
    @GetMapping("/cockpit/group/order/statistic")
    @Operation(summary = "驾驶舱-安防(集团)-安防事件-告警工单")
    @PermitAll
    public CommonResult<CockpitOrderTodayVO> statisticsAlarmOrderCockpitOnTodayByGroup() {
        return success(alarmReportService.statisticsAlarmOrderCockpitOnTodayByGroup());
    }
    
    @PostMapping("/cockpit/group/record/alarm-level/statistic")
    @Operation(summary = "驾驶舱-安防(集团)-事件分析-告警事件统计", description = """
            返回值: [{"京广园区": [{"通知": 100, "一般": 200}]}]
            """)
    @PermitAll
    public CommonResult<List<KeyValue<String, List<KeyValue<String, BigDecimal>>>>> analysisAlarmOrderCockpitByAlarmLevelByGroup(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByAlarmLevelByGroup(reqVO));
    }
    
    @PostMapping("/cockpit/group/record/alarm-type/statistic")
    @Operation(summary = "驾驶舱-安防(集团)-事件分析-告警类型分布", description = """
            返回值: [{"周界入侵": 100, "属性告警": 200}]
            """)
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> analysisAlarmOrderCockpitByAlarmTypeByGroup(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByAlarmTypeByGroup(reqVO));
    }
    
    @PostMapping("/cockpit/group/order/statistic-tenant")
    @Operation(summary = "驾驶舱-安防(集团)-告警工单分析-告警工单统计", description = """
            返回值: [{"京广园区": 100, "摩登大道": 200}]
            """)
    @PermitAll
    public CommonResult<List<KeyValue<String, BigDecimal>>> statisticAlarmOrderCockpitByTenantsByGroup(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.statisticAlarmOrderCockpitByTenantsByGroup(reqVO));
    }
    
    
    @PostMapping("/cockpit/group/order/finish-situation")
    @Operation(summary = "驾驶舱-安防(集团)-告警工单分析-告警工单数")
    @PermitAll
    public CommonResult<CockpitAlarmOrderFinishSituationGroupVO> analysisAlarmOrderCockpitByFinishSituationByGroup(
            @Validated @RequestBody ReportAlarmReqVO reqVO
    ) {
        return success(alarmReportService.analysisAlarmOrderCockpitByFinishSituationByGroup(reqVO));
    }
}

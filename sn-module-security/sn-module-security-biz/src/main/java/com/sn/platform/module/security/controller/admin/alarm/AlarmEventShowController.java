package com.sn.platform.module.security.controller.admin.alarm;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmCountRespVO;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "安全管理 - 安全管理告警")
@RestController
@RequestMapping("/security/alarm-security-show")
@Validated
public class AlarmEventShowController {

    @Resource
    private AlarmEventService alarmEventService;

    @GetMapping("/today-alarm")
    @Operation(summary = "实时监控-今日告警统计")
    @Parameter(name = "orderType", description = "工单类型（order_type）", required = true)
    public CommonResult<Map<String, Object>> analysisTodayAlarm(@RequestParam("orderType") Integer orderType) {
        return success(alarmEventService.analysisTodayAlarm(orderType));
    }

    @GetMapping("/week-alarm-place")
    @Operation(summary = "实时监控-本周告警点位TOP5")
    @Parameter(name = "orderType", description = "工单类型（order_type）", required = true)
    public CommonResult<Map<Integer, Object>> analysisWeekTopPlace(@RequestParam("orderType")  Integer orderType) {
        return success(alarmEventService.analysisWeekTopPlace(orderType));
    }

    @GetMapping("/year-alarm-count")
    @Operation(summary = "实时监控-今日告警统计")
    @Parameter(name = "alarmType", description = "告警类型（alarmType）")
    @PermitAll
    public CommonResult<List<Map<String, Object>>> analysisThisYearAlarm(@RequestParam(value = "alarmType",required = false) Integer alarmType, @RequestParam(value = "time",required = false) String time, @RequestParam(value = "endTime",required = false) String endTime) {
        return success(alarmEventService.analysisThisYearAlarm(alarmType, time, endTime));
    }

    @GetMapping("/recent-year-alarm-count")
    @Operation(summary = "实时监控-统计设备或者ai告警数")
    @Parameter(name = "alarmType", description = "告警类型（alarmType）")
    @PermitAll
    public CommonResult<List<AlarmCountRespVO>> analysisRencentYearAlarm(@RequestParam(value = "userId",required = false) Long userId, @RequestParam(value = "dateType",required = false) String dateType, @RequestParam(value = "orderType",required = false) String orderType) {
        return success(alarmEventService.statisticsCountAlarmDate(userId, dateType, orderType));
    }
}

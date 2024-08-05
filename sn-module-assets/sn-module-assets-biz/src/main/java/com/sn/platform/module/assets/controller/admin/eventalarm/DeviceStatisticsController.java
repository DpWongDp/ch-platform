package com.sn.platform.module.assets.controller.admin.eventalarm;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmChildTypeRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmStatisticsRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmTrendAlarmRespVO;
import com.sn.platform.module.assets.service.eventalarm.EventDeviceAlarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "生产设备 - 设备统计")
@RestController
@RequestMapping("/assets/event-alarm-statistics")
@Validated
@Slf4j
public class DeviceStatisticsController {
    @Resource
    private EventDeviceAlarmService eventDeviceAlarmService;
    @Operation(summary = "设备统计-饼图-统计近日,周,月,年告警日志(饼图)")
    @GetMapping("/alarm-device-statistics-type")
    @Parameter(name = "dateType", description = "year/month/week/day", required = true)
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<List<EventAlarmChildTypeRespVO>> statisticsCountEventDate(@RequestParam("dateType") String dateType, @RequestParam("deviceCode") String deviceCode) {
        try {
            List<EventAlarmChildTypeRespVO> result = eventDeviceAlarmService.statisticalAlarmTypes(dateType,deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备近日,周,月,年告警日志(饼图)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @Operation(summary = "设备统计-告警趋势图-统计近日,周,月,年告警日志(告警趋势图)")
    @GetMapping("/alarm-device-trend-chart")
    @Parameter(name = "dateType", description = "year/month/week/day", required = true)
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<EventAlarmTrendAlarmRespVO> trendAlarmChart(@RequestParam("dateType") String dateType, @RequestParam("deviceCode") String deviceCode) {
        try {
            EventAlarmTrendAlarmRespVO result = eventDeviceAlarmService.trendAlarmChart(dateType,deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备近日,周,月,年告警日志(告警趋势图)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @Operation(summary = "设备统计-告警统计-统计近日,周,月,年告警数量同比环比(告警统计)")
    @GetMapping("/alarm-device-alarm-statistics")
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<List<EventAlarmStatisticsRespVO>> alarmStatistics(@RequestParam("deviceCode") String deviceCode) {
        try {
            List<EventAlarmStatisticsRespVO> result = eventDeviceAlarmService.alarmStatistics(deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备近日,周,月,年告警日志(告警趋势图)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
}

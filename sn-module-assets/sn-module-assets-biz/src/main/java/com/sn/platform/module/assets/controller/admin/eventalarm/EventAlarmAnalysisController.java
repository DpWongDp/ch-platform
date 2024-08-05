package com.sn.platform.module.assets.controller.admin.eventalarm;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmDateRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmMapByStatusRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointCountRespVO;
import com.sn.platform.module.assets.service.eventalarm.EventAlarmService;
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
import java.util.Map;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 设备告警")
@RestController
@RequestMapping("/assets/event-alarm-analysis")
@Validated
@Slf4j
public class EventAlarmAnalysisController {
    @Resource
    private EventAlarmService eventAlarmService;
    @GetMapping("/event-alarm-status-statistics")
    @Operation(summary = "设备告警-告警工单统计(按照工单状态)")
    @Parameter(name = "dateType", description = "日期类型(week/month/year)", required = true)
    public CommonResult<List<EventAlarmMapByStatusRespVO>> eventAlarmStatusStatistics(@RequestParam("dateType")  String dateType) {
        try {
            List<EventAlarmMapByStatusRespVO> result = eventAlarmService.eventAlarmStatusStatistics(dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("设备告警-告警工单统计(按照工单状态)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/event-alarm-device-analysis")
    @Operation(summary = "设备告警-近一年的告警分类统计(按照设备code)")
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<List<EventAlarmDateRespVO>> eventAlarmDeviceStatistics(@RequestParam("deviceCode")  String deviceCode) {
        try {
            List<EventAlarmDateRespVO> result = eventAlarmService.eventAlarmDeviceStatistics(deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("设备告警-近一年的告警分类统计(按照设备code)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/event-alarm-type-statistics")
    @Operation(summary = "设备告警-报警告警情况统计")
    @Parameter(name = "dateType", description = "日期类型(week/month/year)", required = true)
    public CommonResult<Map<String,Object>> eventAlarmTypeStatistics(@RequestParam("dateType")  String dateType) {
        try {
            Map<String,Object> result = eventAlarmService.eventAlarmTypeStatistics(dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("设备告警-报警告警情况统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/point-room-alarm-statistics")
    @Operation(summary = "低碳工厂-环境监测-重点设备房-近一月告警概览")
    @Parameter(name = "spaceId", description = "空间id", required = true)
    public CommonResult<EventAlarmPointCountRespVO> pointRoomEventAlarmStatistics(@RequestParam("spaceId")  String spaceId) {
        try {
            EventAlarmPointCountRespVO result = eventAlarmService.pointRoomEventAlarmStatistics(spaceId);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("设备告警-告警工单统计(按照工单状态)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

}

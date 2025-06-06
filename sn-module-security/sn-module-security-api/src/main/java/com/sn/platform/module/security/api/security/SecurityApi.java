package com.sn.platform.module.security.api.security;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.BimPageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordSaveReqDTO;
import com.sn.platform.module.security.api.security.dto.*;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


/**
 * @author lidongming
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全管理")
public interface SecurityApi {

    String PREFIX = ApiConstants.PREFIX + "/security";

    @PostMapping(PREFIX + "/analysis-security-alarm-count")
    @Operation(summary = "AI告警事件变化趋势图")
    @Parameters({
            @Parameter(name = "queryDTO", description = "queryDTO")
    })
    CommonResult<List<SecurityAlarmCountRespDTO>> analysisSecurityAlarmCount(@Valid @RequestBody SecurityAlarmCountQueryDTO queryDTO);


    /**
     * 通过 ID 获取数据
     * @param id  ID
     * @return 数据
     */
    @GetMapping(PREFIX + "/{id}/query")
    @Operation(summary = "获取告警数据")
    CommonResult<SecurityAlarmRespDTO> getAlarmEvent(@PathVariable("id") Long id);


    @PostMapping(PREFIX + "/ai-alarm")
    @Operation(summary = "统计今昨日ai告警")
    CommonResult<SecurityAiAlarmRespDTO> getAiAlarmCount();


    /**
     * 通过时间获取 AI 告警数量
     * @return AI 告警数量
     */
    @GetMapping(PREFIX + "/alarm/count")
    @Operation(summary = "获取告警数量")
    CommonResult<BigDecimal> countAlarmByToday();


    /**
     * 获取周点位top
     */
    @GetMapping(PREFIX + "/alarm-week-top")
    @Operation(summary = "获取本周Top5地点告警数量")
    CommonResult<MeteringCommonRankResDTO> analysisWeekTopPlace();
    /**
     * 新增气象站属性记录
     */
    @PostMapping(PREFIX + "/insert-weather-station")
    @Operation(summary = "通过时间节点获取气象站属性记录列表")
    CommonResult<Boolean> insertWeatherStation(@RequestBody List<LatestWeatherStation> insert);

    @PostMapping(PREFIX + "/update-or-create")
    @Operation(summary = "设备规则引擎告警记录新增", description = "供业务方进行调用")
    CommonResult<String> updateBusiness(@RequestBody EventAlarmBusinessCreateDTO dto);

    /**
     * 通过时间获取设备告警数量
     * @return 设备 告警数量
     */
    @PostMapping(PREFIX + "/alarm/countAlarmByTimeAndDeviceCode")
    @Operation(summary = "获取设备告警数量")
    CommonResult<Long> countAlarmByTimeAndDeviceCode(@RequestBody SecurityDeviceAlarmDTO securityDeviceAlarmDTO);
    /**
     * 通过时间获取设备告警数量子类型列表
     * @return 设备 告警数量
     */
    @PostMapping(PREFIX + "/alarm/countChildTypeByDevice")
    @Operation(summary = "获取设备告警数量")
    CommonResult<List<String>> countChildTypeByDevice(@RequestBody SecurityDeviceAlarmDTO securityDeviceAlarmDTO);
    /**
     * 设备统计-饼图-统计近日,周,月,年告警日志(饼图)
     * @return 设备统计-饼图-统计近日,周,月,年告警日志(饼图)
     */
    @PostMapping(PREFIX + "/alarm/countMapByChildType")
    @Operation(summary = "获取设备统计-饼图-统计近日,周,月,年告警日志(饼图)")
    CommonResult<List<EventAlarmChildTypeRespDTO>> countMapByChildType(@RequestBody SecurityDeviceAlarmDTO securityDeviceAlarmDTO);

    /**
     * 通过 告警查询Dto属性 获取告警数据
     * @param bimAlarmEventQueryReqDTO 告警查询Dto属性对象
     * @return 数据
     */
    @PostMapping(PREFIX + "/alarm/data")
    @Operation(summary = "获取告警数据")
    CommonResult<List<SecurityAlarmRespDTO>> getAlarmData(@RequestBody BimAlarmEventQueryReqDTO bimAlarmEventQueryReqDTO);

    @PostMapping(PREFIX + "/ai-alarm-type-count")
    @Operation(summary = "统计时间内告警类型数")
    CommonResult<List<Map<String, Object>>> analysisSecurityAlarmTypeCount();


    @PostMapping(PREFIX + "/alarm/countroomAlarmStatistics")
    @Operation(summary = "获取低碳工厂-环境监测-重点设备房-近一月告警概览")
    CommonResult<EventAlarmPointCountDTO> countroomAlarmStatistics(@RequestBody SecurityDeviceAlarmDTO securityDeviceAlarmDTO);

    /**
     * 通过时间获取 AI 告警数量
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return AI 告警数量
     */
    @GetMapping(PREFIX + "/alarm/count/time")
    @Operation(summary = "根据时间获取告警数量")
    CommonResult<BigDecimal> countAlarmByTime(@RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime);

    /**
     * 通过时间和区域去统计异常报警多发地点
     * @param bimAlarmQueryReqDTO 统计异常报警查询对象
     * @return 告警数量
     */
    @PostMapping(PREFIX + "/alarm/countByLocationParentCode")
    @Operation(summary = "根据时间和区域去统计异常报警多发地点")
    CommonResult<AlarmChartRespDTO> countByLocationParentCode(@RequestBody BimAlarmQueryReqDTO bimAlarmQueryReqDTO);

    /**
     * 根据区域统计报警记录
     * @param bimAlarmQueryReqDTO 统计异常报警查询对象
     * @return 各个时间区间的报警数量
     */
    @PostMapping(PREFIX + "/alarm/countAlarmStatistics")
    @Operation(summary = "根据区域统计报警记录")
    CommonResult<Map<String, Object>> countAlarmStatistics(@RequestBody BimAlarmQueryReqDTO bimAlarmQueryReqDTO);

    /**
     * 获取告警记录分页
     * @param pageReqVO 分页查询对象
     * @return 告警记录
     */
    @PostMapping(PREFIX + "/alarm/recordPage")
    @Operation(summary = "获得告警记录分页")
    CommonResult<BimPageResult<AlarmBimRecordRtspDTO>> getAlarmRecordPage(@RequestBody DeviceAlarmReqDTO pageReqVO);

    /**
     * 按报警类型统计某年内的警报次数Echarts图表
     * @param bimAlarmQueryReqDTO 统计异常报警查询对象
     * @return 告警趋势
     */
    @PostMapping(PREFIX + "/alarm/abnormalAlarmTrend")
    @Operation(summary = "按报警类型统计某年内的警报趋势")
    CommonResult<AlarmChartRespDTO> abnormalAlarmTrend(@RequestBody BimAlarmQueryReqDTO bimAlarmQueryReqDTO);

    @PostMapping(PREFIX + "/alarm/order/finish")
    @Operation(summary = "告警工单完结情况统计(只统计房建)")
    CommonResult<AlarmOrderFinishSituationRespDTO> analysisAlarmOrderCockpitByFinishSituation(
            @RequestBody AlarmOrderFinishSituationReqDTO reqDTO);

    @PostMapping(PREFIX + "/count/alarm/device")
    @Operation(summary = "统计告警设备数")
    CommonResult<Long> countAlarmDevice(@RequestBody List<String> deviceIds);

    /**
     * 通过设备IDS获取告警的设备，ids 是为了过滤数据
     * @param deviceIds [选填] 设备数据
     * @return 有告警的设备列表ids
     */
    @PostMapping(PREFIX + "/alarm/device/_list")
    @Operation(summary = "获取告警设备ID")
    CommonResult<List<String>> listAlarmDeviceId(@RequestBody(required = false) List<String> deviceIds);

    @GetMapping(PREFIX + "/count/alarm/record/time")
    @Operation(summary = "根据起止时间统计告警记录数(忽略租户)")
    CommonResult<Long> countAlarmRecordByTime(
            @RequestParam(value = "startTime")
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @RequestParam(value = "endTime")
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime);

    @GetMapping(PREFIX + "get/alarm/group/product")
    @Operation(summary = "告警排行TOP5 类型：1设备，2位置,3规则")
    CommonResult<List<KeyValue<String, BigDecimal>>> alarmRecordTop5(@RequestParam(value = "type") Integer type);

    @PostMapping(PREFIX + "/record/trend")
    @Operation(summary = "根据起止时间和时间维度获取告警趋势")
    CommonResult<List<KeyValue<String, BigDecimal>>> trendAlarmRecord(@RequestBody AlarmTrendReqDTO reqDTO);

    @PostMapping(PREFIX + "/page/record")
    @Operation(summary = "分页获取告警记录")
    CommonResult<PageResult<AlarmRecordRespDTO>> getAlarmRecordPage(@RequestBody AlarmRecordPageReqDTO reqDTO);

    @GetMapping(PREFIX + "/get/record")
    @Operation(summary = "获取告警记录详情")
    CommonResult<AlarmRecordRespDTO> getAlarmRecord(@RequestParam("id") String id);

    @PostMapping(PREFIX + "/alarm/deal-alarm-record")
    @Operation(summary = "获取告警记录详情")
    CommonResult<Boolean> dealAlarmRecord(@RequestBody AlarmRecordSaveReqDTO alarmRecordSaveReqDTO);

    @GetMapping(PREFIX + "/alarm/get-unfinished-order")
    @Operation(summary = "获取告警记录详情")
    CommonResult<List<AlarmOrderRespDTO>> getUnfinishedOrder();
}

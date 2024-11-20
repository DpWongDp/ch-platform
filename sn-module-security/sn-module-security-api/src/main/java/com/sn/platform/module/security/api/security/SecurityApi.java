package com.sn.platform.module.security.api.security;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.driver.hik.entranceguard.LatestTrafficRecord;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.security.api.security.dto.*;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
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

    @PostMapping(PREFIX + "/insert-traffic-record")
    @Operation(summary = "新增人员通行记录")
    CommonResult<Boolean> insertRecordBatch(@RequestBody List<LatestTrafficRecord> insert);


    @PostMapping(PREFIX + "/query-traffic-record")
    @Operation(summary = "查询近24小时通行记录")
    CommonResult<SecurityTrafficRecordRespDTO> getTrafficRecord();

    @PostMapping(PREFIX + "/ai-alarm")
    @Operation(summary = "统计今昨日ai告警")
    CommonResult<SecurityAiAlarmRespDTO> getAiAlarmCount();


    /**
     * 通过时间获取 AI 告警数量
     * @param startTime 开始时间
     * @param endTime 结束时间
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

    /**
     * 通过 查询人流统计
     * @param params startTime: 2024-05-15 00:00:00
     * endTime: 2024-05-15 23:59:59
     * @return 数据
     */
    @PostMapping(PREFIX + "/traffic-count-num")
    @Operation(summary = "查询人流统计")
    CommonResult<List<Map<String, Object>>> getTrafficStatisticsByTime(@RequestParam("params") Map<String, Object> params);


    @PostMapping(PREFIX + "/traffic-day-trend")
    @Operation(summary = "24小时人流量变化趋势")
    CommonResult<List<Map<String, Object>>> getPersonNumCountDay();

    /**
     * 通过 查询停车场位置情况
     * @return 数据
     */
    @PostMapping(PREFIX + "/car-traffic-count-num")
    @Operation(summary = "查询车流统计")
    CommonResult<List<Map<String, Object>>> getCarPersonNumCountDay();

    /**
     * 通过 查询人流统计
     * @param dateType  day
     * @return 数据
     */
    @PostMapping(PREFIX + "/car-traffic-day-trend")
    @Operation(summary = "24小时车流量变化趋势")
    CommonResult<List<Map<String, Object>>> getCarTrafficStatisticsByTime(@RequestParam("dateType") String dateType);

    @PostMapping(PREFIX + "/query-car-traffic-record")
    @Operation(summary = "查询近24小时车辆通行记录")
    CommonResult<List<SecurityTrafficRecordDataRespDTO>> getCarTrafficRecord();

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

}

package com.sn.platform.module.cockpit.controller.admin.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceOnlineRateRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatusCountRespDTO;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.CountOrderStatusRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderTrendRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmOrderFinishSituationReqDTO;
import com.sn.platform.module.security.api.security.dto.AlarmOrderFinishSituationRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备驾驶舱controller
 * @date 2025/1/15
 */
@Tag(name = "设备驾驶舱")
@RequestMapping("/cockpit/device")
@RestController
@Validated
public class DeviceCockpitController {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private RepairOrderApi repairOrderApi;

    @Resource
    private SecurityApi securityApi;

    @GetMapping("/count/status/category")
    @Operation(summary = "各产品分类下设备状态数统计")
    @PermitAll
    public CommonResult<DeviceStatusCountRespDTO> countDeviceStatusByCategory() {
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        return success(deviceApi.countDeviceStatusByCategory().getCheckedData());
    }

    @GetMapping("/count/online-rate")
    @Operation(summary = "各产品分类下设备在线率(降序排)")
    @PermitAll
    public CommonResult<List<DeviceOnlineRateRespDTO>> countDeviceOnlineRate(){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        return success(deviceApi.countDeviceOnlineRate().getCheckedData());
    }

    @GetMapping("/count/order/status")
    @Operation(summary = "各类维保工单状态数统计")
    @PermitAll
    public CommonResult<CountOrderStatusRespDTO> countOrderStatus(@RequestParam("type") Integer type){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        //入参不需要时间，这里获取到本周的起止时间
        LocalDateTime[] week = LocalDateTimeUtils.currentWeek(LocalDateTime.now());
        CountOrderStatusReqDTO reqDTO = CountOrderStatusReqDTO.builder()
                .type(type)
                .startTime(week[0])
                .endTime(week[1]).build();
        return success(repairOrderApi.countOderStatus(reqDTO).getCheckedData());
    }

    @GetMapping("/count/order/trend")
    @Operation(summary = "统计本周中每天维保工单状态数")
    @PermitAll
    public CommonResult<List<OrderTrendRespDTO>> countOrderTrend(@RequestParam("type") Integer type){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        //入参不需要时间，获取本周的起止时间
        //根据type判断调用的api
        LocalDateTime[] week = LocalDateTimeUtils.currentWeek(LocalDateTime.now());
        CountOrderStatusReqDTO reqDTO = CountOrderStatusReqDTO.builder()
                .startTime(week[0])
                .endTime(week[1])
                .type(type).build();
        List<OrderTrendRespDTO> trendList = repairOrderApi.countRepairOrderTrend(reqDTO).getCheckedData();
        return success(trendList);
    }

    @GetMapping("/analysis/alarm/order/finish")
    @Operation(summary = "统计近30天的告警工单完结状况")
    @PermitAll
    public CommonResult<AlarmOrderFinishSituationRespDTO> analysisAlarmOrderCockpitByFinishSituation(){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        //获取近30天
        LocalDateTime[] month = LocalDateTimeUtils.last30days();
        AlarmOrderFinishSituationReqDTO reqDTO = new AlarmOrderFinishSituationReqDTO();
        reqDTO.setStartTime(month[0]);
        reqDTO.setEndTime(month[1]);
        AlarmOrderFinishSituationRespDTO respDTO = securityApi.analysisAlarmOrderCockpitByFinishSituation(reqDTO).getCheckedData();
        return success(respDTO);
    }

}

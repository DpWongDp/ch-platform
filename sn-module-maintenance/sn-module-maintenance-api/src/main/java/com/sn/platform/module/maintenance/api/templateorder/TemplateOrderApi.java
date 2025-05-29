package com.sn.platform.module.maintenance.api.templateorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author LLD
 * @date 2024/12/2
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 -保养工单管理")
public interface TemplateOrderApi {

    String PREFIX = ApiConstants.PREFIX + "/template-order";

    /**
     * 保养任务量统计
     * @param countDTO 请求参数
     * @return 结果
     */
    @PostMapping(PREFIX + "/maintenanceAnalysis/countByDeviceType")
    @Operation(summary = "保养任务量统计")
    CommonResult<OrderCountDTO> countFinishRate(@RequestBody BaseCountDTO countDTO);


    @PostMapping(PREFIX + "/maintenanceAnalysis/countByMonth")
    @Operation(summary = "统计某年下每月保养工单数")
    CommonResult<List<OrderMonthCountRespDTO>> countByMonth(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/maintenanceAnalysis/countByDay")
    @Operation(summary = "统计某月下每天保养工单数")
    CommonResult<List<OrderDayCountRespDTO>> countByDay(@RequestBody BaseCountDTO countDTO);

    /**
     * 近一月各大系统保养任务量统计
     * @param countDTO 请求参数
     * @return 结果
     */
    @PostMapping(PREFIX + "/maintenanceAnalysis/countByDeviceTypeRank")
    @Operation(summary = "近一月各大系统保养任务量统计")
    CommonResult<List<DeviceTypeOrderCountRespDTO>> countByDeviceTypeRank(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/count/rate/day")
    @Operation(summary = "统计某月每一天的维保工单完成率")
    CommonResult<List<OrderCompletedRateRespDTO>> countRateByDay(@RequestBody CountOrderStatusReqDTO reqDTO);

    @PostMapping(PREFIX + "/repairAnalysis/countByInterval")
    @Operation(summary = "统计某月每一天的维保工单数")
    CommonResult<List<OrderDayCountRespDTO>> countByInterval(@RequestBody BaseCountDTO countDTO);
}

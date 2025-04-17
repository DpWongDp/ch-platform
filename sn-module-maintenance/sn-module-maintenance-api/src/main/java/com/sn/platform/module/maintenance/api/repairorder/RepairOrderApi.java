package com.sn.platform.module.maintenance.api.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.CountOrderStatusRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderTrendRespDTO;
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
@Tag(name = "RPC 服务 - 报修工单管理")
public interface RepairOrderApi {

    String PREFIX = ApiConstants.PREFIX + "/repair-order";

    /**
     * 维修任务量统计
     * @param countDTO 请求参数
     * @return 结果
     */
    @PostMapping(PREFIX + "/repairAnalysis/countFinishRate")
    @Operation(summary = "维修任务量统计(忽略租户)")
    CommonResult<OrderCountDTO> countFinishRate(@RequestBody BaseCountDTO countDTO);

    /**
     * 统计每年中每个月的维修工单数
     *
     * @return 各月份维修工单数统计
     */
    @PostMapping(PREFIX + "/repairAnalysis/countByMonth")
    @Operation(summary = "统计每年中每个月的维修工单数")
    CommonResult<List<OrderMonthCountRespDTO>> countByMonth(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/repairAnalysis/countByInterval")
    @Operation(summary = "统计某月每一天的维修工单数")
    CommonResult<List<OrderDayCountRespDTO>> countByInterval(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/repairAnalysis/countByDeviceType")
    @Operation(summary = "统计各系统维修工单数量")
    CommonResult<List<DeviceTypeOrderCountRespDTO>> countByDeviceType(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/count/order/status")
    @Operation(summary = "统计各类工单状态数(支持分租户统计，租户id通过入参指定，未指定则忽略租户查全部)")
    CommonResult<CountOrderStatusRespDTO> countOderStatus(@RequestBody CountOrderStatusReqDTO reqDTO);

    @PostMapping(PREFIX + "/count/rate/day")
    @Operation(summary = "统计某月每一天的维修完成率")
    CommonResult<List<OrderCompletedRateRespDTO>> countRateByDay(@RequestBody CountOrderStatusReqDTO reqDTO);

    @PostMapping(PREFIX + "/trend/repair")
    @Operation(summary = "统计某段时间范围内每天的工单情况(只需要传起止时间和类型，忽略租户)")
    CommonResult<List<OrderTrendRespDTO>> countRepairOrderTrend(@RequestBody CountOrderStatusReqDTO reqDTO);

}

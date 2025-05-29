package com.sn.platform.module.maintenance.api.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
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
@Tag(name = "RPC 服务 -巡检工单管理")
public interface PatrolOrderApi {

    String PREFIX = ApiConstants.PREFIX + "/patrol-order";

    /**
     * 巡检任务量统计
     * @param countDTO 请求参数
     * @return 结果
     */
    @PostMapping(PREFIX + "/inspectionAnalysis/countFinishRate")
    @Operation(summary = "巡检任务量统计")
    CommonResult<OrderCountDTO> countFinishRate(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/inspectionAnalysis/countByMonth")
    @Operation(summary = "统计某年下每月巡检工单数")
    CommonResult<List<OrderMonthCountRespDTO>> countByMonth(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/inspectionAnalysis/countByDay")
    @Operation(summary = "统计某月下每天巡检工单数")
    CommonResult<List<OrderDayCountRespDTO>> countByDay(@RequestBody BaseCountDTO countDTO);

    @PostMapping(PREFIX + "/repairAnalysis/countByInterval")
    @Operation(summary = "统计某月每一天的巡检工单数")
    CommonResult<List<OrderDayCountRespDTO>> countByInterval(@RequestBody BaseCountDTO countDTO);

}

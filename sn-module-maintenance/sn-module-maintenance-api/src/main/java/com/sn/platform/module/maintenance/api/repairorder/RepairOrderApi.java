package com.sn.platform.module.maintenance.api.repairorder;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.RepairOrderDayCountRespDTO;
import com.sn.platform.module.maintenance.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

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
    @Operation(summary = "维修任务量统计")
    CommonResult<OrderCountDTO> countFinishRate(@RequestBody BaseCountDTO countDTO);

    /**
     * 统计每年中每个月的维修工单数
     *
     * @return 各月份维修工单数统计
     */
    @PostMapping(PREFIX + "/repairAnalysis/countByMonth")
    @Operation(summary = "统计每年中每个月的维修工单数")
    CommonResult<List<KeyValue<Integer, Object>>> countByMonth();

    @PostMapping(PREFIX + "/repairAnalysis/countByDay")
    @Operation(summary = "统计某月每一天的维修工单数")
    CommonResult<List<RepairOrderDayCountRespDTO>> countByDay(@RequestBody BaseCountDTO countDTO);
}

package com.sn.platform.module.maintenance.api.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author LLD
 * @date 2024/12/2
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 -报修工单管理")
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
}

package com.sn.platform.module.risk.api.check;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.check.dto.CheckTypeRespDTO;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 风险-检查类型系统调用模块
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 风险-检查类型 API")
public interface RiskCheckTypeApi {
    
    String PREFIX = ApiConstants.PREFIX + "/check-type";


    @GetMapping(PREFIX+"/get")
    @Operation(summary = "获得风险-检查类型")
    CommonResult<CheckTypeRespDTO> getCheckType(@RequestParam("id") Long id);
}

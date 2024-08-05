package com.sn.platform.module.risk.api.riskinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.riskinfo.dto.RiskLevelCountDTO;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;

/**
 * 风险清单 API
 * @author LLD
 * @date 2024/1/11
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 风险清单 API")
public interface RiskInfoApi {

    String PREFIX = ApiConstants.PREFIX + "/info";

    /**
     * 风险等级统计数
     * @return 统计结果
     */
    @GetMapping(PREFIX + "/risk-level-count")
    @Operation(summary = "风险等级统计数")
    CommonResult<RiskLevelCountDTO> getRiskLevelCount();
    
    
    /**
     * 统计当天风险对象统计数
     * @return 统计结果
     */
    @GetMapping(PREFIX + "/risk-object/today/count")
    @Operation(summary = "统计当天风险对象统计数")
    CommonResult<BigDecimal> getRiskObjectCountByToday();
}

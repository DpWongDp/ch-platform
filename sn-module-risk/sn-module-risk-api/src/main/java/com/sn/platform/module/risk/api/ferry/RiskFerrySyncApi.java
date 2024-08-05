package com.sn.platform.module.risk.api.ferry;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.ferry.dto.RiskFerrySyncDTO;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Set;

/**
 * <h1>安全风险模块供摆渡系统调用模块</h1>
 * @author laona
 * @since 2024/1/31
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 摆渡系统调用 API")
public interface RiskFerrySyncApi {
    
    String PREFIX = ApiConstants.PREFIX + "/risk-ferry";
    
    /**
     * 推送数据到安全风险模块
     * @param riskFerrySyncDTO {@link RiskFerrySyncDTO} dto
     * @return 成功 ture, 失败 false
     */
    @PostMapping(PREFIX + "/push")
    @Operation(summary = "推送数据到安全风险模块")
    CommonResult<Boolean> pushData(@RequestBody RiskFerrySyncDTO riskFerrySyncDTO);
    
    /**
     * [批量]推送数据到安全风险模块
     * @param riskFerrySyncDTOList {@link RiskFerrySyncDTO} dto 列表
     * @return 成功 ture, 失败 false
     */
    @PostMapping(PREFIX + "/push/batch")
    @Operation(summary = "[批量]推送数据到安全风险模块")
    CommonResult<Set<Long>> batchPushData(@RequestBody List<RiskFerrySyncDTO> riskFerrySyncDTOList);
    
}

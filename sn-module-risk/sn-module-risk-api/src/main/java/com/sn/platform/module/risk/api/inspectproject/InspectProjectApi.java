package com.sn.platform.module.risk.api.inspectproject;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.inspectproject.dto.InspectProjectRateReqDTO;
import com.sn.platform.module.risk.api.inspectproject.dto.InspectProjectRateRespDTO;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <h1>安全检查项目 API</h1>
 * @author laona
 * @since 2023/12/4
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全检查项目 API")
public interface InspectProjectApi {
    
    String PREFIX = ApiConstants.PREFIX + "/inspect-project";

    /**
     * 通过时间获取安全检查任务比率
     * 平均隐患率 = 不合格检查项目数/检查项目总数
     * @param reqDTO 请求参数 DTO
     * @return 安全检查项目比率 {@linkplain  InspectProjectRateReqDTO 安全检查项目比率响应 DTO}
     */
    @PostMapping(PREFIX + "/task/rate")
    @Operation(summary = "获取检查问题率")
    CommonResult<InspectProjectRateRespDTO> countInspectRecordRate(@RequestBody InspectProjectRateReqDTO reqDTO);
}


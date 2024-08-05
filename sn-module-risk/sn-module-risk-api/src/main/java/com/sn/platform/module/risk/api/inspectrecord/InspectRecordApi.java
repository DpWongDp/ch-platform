package com.sn.platform.module.risk.api.inspectrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.inspectrecord.dto.*;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <h1>安全检查记录API</h1>
 *
 * @author laona
 * @since 2023/12/4
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全检查记录API")
public interface InspectRecordApi {
    
    String PREFIX = ApiConstants.PREFIX + "/inspect-record";
    
    /**
     * 通过时间获取安全检查任务
     * @param reqDTO 请求参数 DTO
     * @return 安全检查任务结果 {@linkplain  InspectRecordTaskRespDTO 安全检查记录响应 DTO}
     */
    @PostMapping(PREFIX + "/task/cnt")
    @Operation(summary = "获取安全检查任务")
    CommonResult<InspectRecordTaskRespDTO> countInspectRecord(@RequestBody InspectRecordTaskReqDTO reqDTO);
    
    
    /**
     * 通过时间获取安全检查问题率
     * @param reqDTO 请求参数 DTO
     * @return 安全检查问题率 {@linkplain  InspectRecordQuestionRateRespDTO 安全检查问题率响应 DTO}
     */
    @PostMapping(PREFIX + "/question-rate/cnt")
    @Operation(summary = "获取安全检查任务")
    CommonResult<InspectRecordQuestionRateRespDTO> countRecordQuestionRate(@RequestBody InspectRecordQuestionRateReqDTO reqDTO);
    
    /**
     * 通过检查记录 ID 获取数据
     * @param id 检查记录 ID
     * @return 检查记录
     */
    @GetMapping(PREFIX + "/{id}/_query")
    @Operation(summary = "获取安全检查任务")
    CommonResult<InspectRecordRespDTO> getInspectRecord(@PathVariable("id") Long id);
}

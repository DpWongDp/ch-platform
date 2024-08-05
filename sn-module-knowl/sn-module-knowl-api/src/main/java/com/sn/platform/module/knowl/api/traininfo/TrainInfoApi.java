package com.sn.platform.module.knowl.api.traininfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.knowl.api.traininfo.dto.SafetyEducationCountDTO;
import com.sn.platform.module.knowl.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author LLD
 * @date 2024/1/18
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 培训计划")
public interface TrainInfoApi {

    String PREFIX = ApiConstants.PREFIX + "/train-info";


    /**
     * 获取本年安全教育统计数
     * @return 统计结果
     */
    @GetMapping(PREFIX+"/safety-education/count")
    @Operation(summary = "获取本年安全教育统计数")
    CommonResult<SafetyEducationCountDTO> getSafetyEducationCount();

}

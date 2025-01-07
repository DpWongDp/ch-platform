package com.sn.platform.module.security.api.visitrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客记录报表api
 * @date 2025/1/7
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC服务-访客记录")
public interface VisitRecordReportApi {

    String PREFIX = ApiConstants.PREFIX + "/visit";

    @PermitAll
    @GetMapping("/count/record")
    @Operation(summary = "根据通行位置统计访客记录数")
    CommonResult<Long> countRecord(@RequestParam(required = false) String passAddress);

}

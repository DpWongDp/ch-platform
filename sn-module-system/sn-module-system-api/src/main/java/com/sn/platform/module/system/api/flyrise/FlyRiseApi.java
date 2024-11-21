package com.sn.platform.module.system.api.flyrise;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企服务api
 * @date 2024/11/21
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 飞企服务")
public interface FlyRiseApi {

    String PREFIX = ApiConstants.PREFIX + "/flyrise";

    @GetMapping(PREFIX + "/token")
    @Operation(summary = "获取token")
    CommonResult<String> getToken();

}

package com.sn.platform.module.bpm.api.task;

import com.sn.platform.module.bpm.enums.ApiConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <h1>流程规则 RPC API</h1>
 * @author laona
 * @since 2023/10/27
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 流程规则")
public interface BpmRuleApi {

    String PREFIX = ApiConstants.PREFIX + "/rule";


}

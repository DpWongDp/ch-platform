package com.sn.platform.module.linkage.api.linkage;

import com.sn.platform.module.linkage.enums.ApiConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * @author ZHH
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全管理")
public interface LinkageApi {

    String PREFIX = ApiConstants.PREFIX + "/linkage";

}

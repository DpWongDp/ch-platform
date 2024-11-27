package com.sn.platform.module.building.api.meeting;

import com.sn.platform.module.building.enums.ApiConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * @author ZHH
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全管理")
public interface MeetingApi {

    String PREFIX = ApiConstants.PREFIX + "/building";

}

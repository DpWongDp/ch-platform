package com.sn.platform.module.maintenance.api.rotaduty;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyReqDTO;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyRespDTO;
import com.sn.platform.module.maintenance.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author ZHH
 * @description
 * @date 2023/11/28 10:30
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 -维保-值班")
public interface MaintenanceApi {
    String PREFIX = ApiConstants.PREFIX + "/maintenance-rpc";

    @PostMapping(PREFIX + "/findList")
    @Operation(summary = "", description = "供业务方进行调用")
    CommonResult<List<RotaDutyRespDTO>> findList(@RequestBody RotaDutyReqDTO reqVO);

}

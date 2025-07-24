package com.sn.platform.module.building.api.meeting;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.api.meeting.dto.AccountRespDTO;
import com.sn.platform.module.building.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 资产管理")
public interface AccountApi {
    String PREFIX = ApiConstants.PREFIX + "/account";

    /**
     * 根据设备编号获取资产详情
     * @return 结果
     */
    @PostMapping(PREFIX + "/details")
    @Operation(summary = "根据设备编号，获取资产详情")
    CommonResult<AccountRespDTO> getDetailsByDeviceCode(@RequestParam(value = "deviceCode") String deviceCode);
}

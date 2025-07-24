package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.api.meeting.AccountApi;
import com.sn.platform.module.building.api.meeting.dto.AccountRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "BIM驾驶舱-资产管理")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimAccountController {

    private final AccountApi accountApi;

    /**
     * 根据设备编号获取设备详情信息。
     *
     * @param deviceCode 设备编号
     * @return JSON格式的设备详情信息
     */
    @GetMapping("/account/details")
    @Operation(summary = "获取资产信息详情", description = "获取资产信息详情")
    @PermitAll
    public String getDeviceInfo(@RequestParam(value = "deviceCode") String deviceCode) {
        return JSONUtil.toJsonStr(accountApi.getDetailsByDeviceCode(deviceCode));
    }
}

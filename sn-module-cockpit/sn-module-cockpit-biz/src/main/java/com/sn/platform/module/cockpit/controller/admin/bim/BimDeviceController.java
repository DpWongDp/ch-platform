package com.sn.platform.module.cockpit.controller.admin.bim;


import cn.hutool.json.JSONUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.service.device.DeviceInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "BIM驾驶舱-设备信息")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimDeviceController {

    private final DeviceInfoService deviceInfoService;

    /**
     * 根据设备编号获取设备详情信息。
     *
     * @param deviceCode 设备编号
     * @return JSON格式的设备详情信息
     */
    @GetMapping("/device/getDeviceInfo")
    @Operation(summary = "获取设备详情信息", description = "获取设备详情信息")
    @PermitAll
    public String getDeviceInfo(@RequestParam(value = "deviceCode") String deviceCode) {
        return JSONUtil.toJsonStr(deviceInfoService.getDeviceInfoByDeviceCode(deviceCode));
    }

    /**
     * 根据设备编号获取设备实时物模型信息。
     *
     * @param deviceCode 设备编号
     * @return JSON格式的设备实时物模型信息
     */
    @GetMapping("/device/getRealTimeInfo")
    @Operation(summary = "获取设备实时物模型信息", description = "根据设备编号获取设备实时物模型信息")
    @PermitAll
    public String getRealTimeInfo(@RequestParam(value = "deviceCode") String deviceCode) {
        return JSONUtil.toJsonStr(deviceInfoService.getRealTimeInfoByDeviceCode(deviceCode));
    }
}

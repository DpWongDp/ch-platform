package com.sn.platform.module.cockpit.controller.admin.bim;


import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceVideoRelationBimDTO;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.cockpit.service.device.DeviceInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "BIM驾驶舱-设备信息")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimDeviceController {

    private final DeviceInfoService deviceInfoService;

    private final DeviceApi deviceApi;

    private final ProductCategoryApi productCategoryApi;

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
     * 根据三方标识获取设备详情信息。
     *
     * @param thirdId 三方标识
     * @return JSON格式的设备详情信息
     */
    @GetMapping("/device/getDeviceInfoByThirdId")
    @Operation(summary = "获取设备详情信息", description = "获取设备详情信息")
    @PermitAll
    public String getDeviceInfoByThirdId(@RequestParam(value = "thirdId") String thirdId) {
        return JSONUtil.toJsonStr(deviceInfoService.getDeviceInfoByThirdId(thirdId));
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

    /**
     * 根据设备编号反控设备
     *
     * @param deviceControlReqMessageDTO 反控对象类
     * @return JSON格式的控制结果
     */
    @PostMapping("/device/invoke")
    @Operation(summary = "反控设备", description = "设备编号反控设备")
    @PermitAll
    public String invoke(@RequestBody DeviceControlReqMessageDTO deviceControlReqMessageDTO) {
        return JSONUtil.toJsonStr(deviceInfoService.invoke(deviceControlReqMessageDTO));
    }


    /**
     * 获取设备与摄像头绑定关系
     *
     * @param deviceCode 设备编号
     * @return JSON格式的关联关系
     */
    @GetMapping("/device/getRelation")
    @Operation(summary = "获取设备与摄像头绑定关系", description = "获取设备与摄像头绑定关系")
    @PermitAll
    public String getRelation(@RequestParam(value = "deviceCode") String deviceCode,
                              @RequestParam(value = "spaceId") String spaceId) {
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setDeviceCode(deviceCode);
        DeviceRespDTO device = deviceApi.getByDeviceCode(queryRespDTO).getCheckedData();
        List<DeviceVideoRelationBimDTO> bimDTOList = deviceApi.getRelation(device.getId(), spaceId).getCheckedData();
        return JSONUtil.toJsonStr(bimDTOList);
    }


    /**
     * 获取所有子系统信息
     *
     * @return 所有子系统信息
     */
    @GetMapping("/device/category/info")
    @Operation(summary = "获取所有子系统信息", description = "获取所有子系统信息")
    @PermitAll
    public String getSubSystemInfo() {
        List<ProductCategoryRespDTO> categoryList = productCategoryApi.getFirstLevelList().getCheckedData();
        return JSONUtil.toJsonStr(categoryList);
    }
}

package com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 统计各租户的设备总数
 * @date 2025/1/10
 */
@Data
@Builder
public class CountChildrenDeviceRespVO {

    @Schema(description = "区域编码(F:房建;D:洞库)")
    private String deviceLocationCode;

    @Schema(description = "设备总数")
    private Long count;

    public static CountChildrenDeviceRespVO of(String deviceLocationCode) {
        return CountChildrenDeviceRespVO.builder()
                .deviceLocationCode(deviceLocationCode)
                .count(0L).build();
    }

}

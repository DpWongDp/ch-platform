package com.sn.platform.module.assets.api.driver.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 获取区域设备dto
 * @author LLD
 * @date 2023/5/23
 */
@Schema(description ="获取区域设备dto")
@Data
public class LocationDeviceDTO {

    @Schema(name ="区域id")
    private String locationId;

    @Schema(name ="设备类型code，多个使用','隔开")
    private String typeCodes;
}

package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * 停车位统计请求DTO
 * @author ZhangHH
 */
@Schema(description = "RPC 服务 - API 访问日志创建 Request DTO")
@Data
@ToString(callSuper = true)
public class DeviceParkingReqDTO {

    @Schema(description = "产品模版")
    private String productCode;

    @Schema(description = "设备属性")
    private String attr;
    @Schema(description = "设备属性值")
    private String value;
}
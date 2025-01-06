package com.sn.platform.module.assets.api.space.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author lidongming
 */
@Schema(description = "RPC 服务 - API 访问日志创建 Request DTO")
@Data
public class SpaceDeviceReqDTO {

    @Schema(description = "空间id", example = "1024")
    private String id;

    @Schema(description = "产品类别编码", required = true, example = "SmartCity")
    @NotNull(message = "产品类别编码不能为空")
    private String productCategory;

}
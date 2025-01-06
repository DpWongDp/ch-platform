package com.sn.platform.module.assets.api.space.dto;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author lidongming
 */
@Schema(description = "RPC 服务 - API 访问日志创建 Request DTO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SpaceDevicePageReqDTO extends PageParam {

    @Schema(description = "空间id", example = "1024")
    private String id;

    @Schema(description = "产品类别编码", required = true, example = "SmartCity")
    @NotNull(message = "产品类别编码不能为空")
    private String productCategory;    

    @Schema(description = "多个产品类别编码（逗号分割）", example = "SmartCity")
    private String productCodes;

    @Schema(description = "设备name", example = "SmartCity")
    private String deviceName;

    @Schema(description = "安装位置")
    private String spaceName;
}
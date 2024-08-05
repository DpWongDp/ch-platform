package com.sn.platform.module.security.controller.admin.deploydevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 人员与人脸组关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeployDeviceRelationBaseVO {

    @Schema(description = "人脸组布控ID")
    private String deployId;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "第三方标识符")
    private String cameraIndexCodes;

}

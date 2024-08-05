package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备历史数据关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceModelHisBaseVO {

    @Schema(description = "事件id", example = "16220")
    private String eventId;

    @Schema(description = "驱动唯一标识")
    private String driveIdentify;

    @Schema(description = "设备名称", example = "李四")
    private String deviceName;

    @Schema(description = "设备code	")
    private String deviceCode;

    @Schema(description = "属性名")
    private String attr;

    @Schema(description = "属性值")
    private String value;

    @Schema(description = "是否处理过,0否,1是")
    private String process;

}

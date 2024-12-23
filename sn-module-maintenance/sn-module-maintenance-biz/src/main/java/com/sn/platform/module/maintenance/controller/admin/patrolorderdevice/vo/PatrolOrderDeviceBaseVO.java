package com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 巡检工单关联设备管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PatrolOrderDeviceBaseVO {

    @Schema(description = "订单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3840")
    @NotNull(message = "订单id不能为空")
    private Long orderId;

    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12795")
    @NotNull(message = "设备id不能为空")
    private String deviceId;

    @Schema(description = "系统参数CommonOrderDeviceStatus", example = "1")
    private Integer status;

}

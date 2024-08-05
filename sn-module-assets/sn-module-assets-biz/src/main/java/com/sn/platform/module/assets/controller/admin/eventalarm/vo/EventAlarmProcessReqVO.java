package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 设备管理告警 Excel 导出 Request VO，参数和 EventAlarmPageReqVO 是一致的")
@Data
public class EventAlarmProcessReqVO extends EventAlarmExportReqVO{
    @Schema(description = "多个产品编号（逗号分割）", example = "22905")
    @NotNull
    private String productCodes;
}

package com.sn.platform.module.assets.controller.admin.deviceruntime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 设备运行时长记录 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRunTimeRespVO extends DeviceRunTimeBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28558")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}

package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 设备历史管理 Response VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceModelHisAttrRespVO {
    private static final long serialVersionUID = -3918338637233545607L;

    /**
     * id
     */
    @Schema(description = "id")
    private Long id;
    /**
     * 数值
     */
    @Schema(description = "数值")
    private LocalDateTime atime;
    @Schema(description = "数值")
    private LocalDateTime btime;
    @Schema(description = "分钟")
    private Integer mins;
}

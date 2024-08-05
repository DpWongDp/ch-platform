package com.sn.platform.module.assets.controller.admin.tooladjusting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 计量工具校准 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ToolAdjustingRespVO extends ToolAdjustingBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13205")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "仪器名称", example = "李四")
    private String name;

    @Schema(description = "管理编号")
    private String manageCode;

    @Schema(description = "机身编号")
    private String robotCode;

    @Schema(description = "规格型号")
    private String spec;

    @Schema(description = "制造厂家", example = "芋艿")
    private String makeName;

    @Schema(description = "位置Id")
    private Long spaceId;

    @Schema(description = "位置名称")
    private String spaceName;

}

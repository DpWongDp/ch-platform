package com.sn.platform.module.risk.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 风险-检查项目 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CheckProjectRespVO extends CheckProjectBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20786")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "检查结果(1合格, 0不合格)")
    private Integer inspectResult;
    
    @Schema(description = "隐患问题描述(200字)", example = "随便")
    private String description;
    
    @Schema(description = "整改前照片(url)")
    private String beforeReform;
    
    @Schema(description = "整改人")
    private Long reformId;
    
    @Schema(description = "整改名称")
    private String reformName;
}

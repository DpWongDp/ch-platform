package com.sn.platform.module.maintenance.controller.admin.rotatype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Time;

/**
 * 班次类型管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RotaTypeBaseVO {

    @Schema(description = "班次名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "班次名字不能为空")
    private String name;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @DateTimeFormat(pattern = "HH:mm:ss")
    @NotNull(message = "开始时间不能为空")
    private Time startTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @DateTimeFormat(pattern = "HH:mm:ss")
    @NotNull(message = "结束时间不能为空")
    private Time endTime;

    @Schema(description = "是否启用(0:不启用,1:启用)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否启用(0:不启用,1:启用)不能为空")
    private Integer isEnable;

}

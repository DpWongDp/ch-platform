package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.util.Set;

@Schema(description = "安全管理 - 安全管理告警更新 Request VO")
@Data
@ToString(callSuper = true)
public class AlarmEventDealReqVO{

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    @NotNull(message = "id不能为空")
    private String id;

    @Schema(description = "指派人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    private Set<Long> assignes;

    @Schema(description = "userId", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    private Long userId;

    @Schema(description = "处理状态 0待处理 1已经派单 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0待处理 1已经派单 2已处理不能为空")
    private Integer status;

    @Schema(description = "处理结果")
    private String handleResult;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "流程任务id", example = "https://www.iocoder.cn")
    private String taskId;

    @Schema(description = "是否误报 1正常 2误报", example = "https://www.iocoder.cn")
    @NotNull(message = "是否误报 1正常 2误报不能为空")
    private Integer isFalse;

    @Schema(description = "派单备注")
    private String remarks;

}

package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 培训用户绑定 Excel 导出 Request VO，参数和 TrainUserBindPageReqVO 是一致的")
@Data
public class TrainUserBindExportReqVO {

    @Schema(description = "用户绑定培训Id", example = "23324")
    @NotNull(message = "用户绑定培训Id不能为空")
    private Long trainUserBindId;

    @Schema(description = "课件Id")
    @NotNull(message = "课件Id不能为空")
    private Long trainCoursewareId;

}

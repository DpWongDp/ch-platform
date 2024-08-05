package com.sn.platform.module.knowl.controller.admin.traincourseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 培训课件 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrainCoursewareBaseVO {

    @Schema(description = "课件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotNull(message = "课件名称不能为空")
    private String name;

    @Schema(description = "课件Url", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotNull(message = "课件Url不能为空")
    private String fileUrl;

}

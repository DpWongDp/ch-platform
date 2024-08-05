package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * 培训用户绑定 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrainUserBindBaseVO {

    @Schema(description = "培训计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23324")
    @NotNull(message = "培训计划id不能为空")
    private Long trainInfoId;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26640")
    private Long userId;

    @Schema(description = "用户名称", example = "26640")
    private String userName;

    @Schema(description = "用户部门名称")
    private String userDeptName;

    @Schema(description = "用户手机号码")
    private String userMobile;

    @Schema(description = "完成情况，0未完成 1已完成")
    private Integer finished;

    @Schema(description = "培训内容，json字符串存储")
    private Map<String, Object> trainContent;

    @Schema(description = "签名url")
    private String signUrl;
}

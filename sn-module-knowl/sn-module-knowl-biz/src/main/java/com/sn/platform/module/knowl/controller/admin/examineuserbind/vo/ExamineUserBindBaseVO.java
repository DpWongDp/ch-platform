package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * 考试用户绑定 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ExamineUserBindBaseVO {

    @Schema(description = "考试计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "80")
    @NotNull(message = "考试计划id不能为空")
    private Long examineInfoId;

    @Schema(description = "试卷id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28014")
    @NotNull(message = "试卷id不能为空")
    private Long papersId;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4869")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @Schema(description = "用户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "用户部门名称")
    private String userDeptName;

    @Schema(description = "用户手机号码")
    private String userMobile;

    @Schema(description = "考试状态: 0缺考 1参考")
    private Integer examineState;

    @Schema(description = "考试结果: 0不合格 1合格")
    private Integer examineResult;

    @Schema(description = "考试成绩")
    private Integer resultNum;

    @Schema(description = "试卷内容,以json字符串存储")
    private Map<String, Object> papersContent;

}

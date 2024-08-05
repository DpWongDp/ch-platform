package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * 培训题库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrainQuestionBaseVO {

    @Schema(description = "考试题目", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "考试题目不能为空")
    private String name;

    @Schema(description = "题目类型(knowl_question_type)，0 单选 1 多选 2 判断", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "题目类型(knowl_question_type)，0 单选 1 多选 2 判断不能为空")
    private Integer type;

    @Schema(description = "题目图片", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "答案解析")
    private String parses;

    @Schema(description = "题目内容Json字符串", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "题目内容Json字符串不能为空")
    private Map<String, Object> content;

    @Schema(description = "正确答案，使用\",\"隔开", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "正确答案，使用\",\"隔开不能为空")
    private String correctAnswer;

}

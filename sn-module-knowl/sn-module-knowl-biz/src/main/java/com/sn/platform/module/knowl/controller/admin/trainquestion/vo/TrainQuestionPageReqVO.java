package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训题库分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainQuestionPageReqVO extends PageParam {

    @Schema(description = "考试题目", example = "赵六")
    private String name;

    @Schema(description = "题目类型(knowl_question_type)，0 单选 1 多选 2 判断", example = "2")
    private Integer type;

    @Schema(description = "题目图片", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "答案解析")
    private String parses;

    @Schema(description = "题目内容Json字符串")
    private String content;

    @Schema(description = "正确答案，使用\",\"隔开")
    private String correctAnswer;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 用户考试结果 VO
 * @author LLD
 * @date 2024/6/4
 */
@Data
public class ExamineUserBindResultVO {

    @Schema(description = "考核计划名称")
    private String examineInfoName;

    @Schema(description = "考核时限")
    private Integer timeLimit;

    @Schema(description = "试卷总分")
    private Integer scoreTotal;

    @Schema(description = "合格分数")
    private Integer passTotal;

    @Schema(description = "考试得分")
    private Integer resultScore;

    @Schema(description = "考试人名称")
    private String userName;

    @Schema(description = "单位名称")
    private String unitName;

    @Schema(description = "考试人岗位")
    private String userPost;

    @Schema(description = "单选每题分")
    private Integer radioScoreOne;

    @Schema(description = "单选每总分")
    private Integer radioScoreTotal;

    @Schema(description = "单选题列表")
    private List<QuestionInfo> radioList;

    @Schema(description = "多选每题分")
    private Integer checkBoxScoreOne;

    @Schema(description = "多选每总分")
    private Integer checkBoxScoreTotal;

    @Schema(description = "多选题列表")
    private List<QuestionInfo> checkBoxList;

    @Schema(description = "判断题每题分")
    private Integer estimateScoreOne;

    @Schema(description = "判断题每总分")
    private Integer estimateScoreTotal;

    @Schema(description = "判断题列表")
    private List<QuestionInfo> estimateList;

    /**
     * 试卷信息
     */
    @Data
    public static class QuestionInfo{

        @Schema(description = "题目名称")
        private String questionName;

        @Schema(description = "题目选项")
        private String options;

        @Schema(description = "已选择答案")
        private String selectedAnswer;

        @Schema(description = "正确答案")
        private String correctAnswer;
    }
}

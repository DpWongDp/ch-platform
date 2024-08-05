package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 试卷题目转换 VO
 * @author LLD
 * @date 2024/6/4
 */
@Data
public class ExamineQuestionConvertVO {

    /**
     * 单选题单条题目分数
     */
    private Integer redioScores;

    /**
     * 多选题单条题目分数
     */
    private Integer boxScores;

    /**
     * 判断题单条题目分数
     */
    private Integer estimateScores;

    /**
     * 单选题
     */
    private List<QuestionInfo> redio;

    /**
     * 多选题
     */
    private List<QuestionInfo> checkbox;

    /**
     * 判断题
     */
    private List<QuestionInfo> estimate;



    /**
     * 试卷内容信息
     */
    @Data
    public static class QuestionInfo{

        // 序号
        private Integer index;

        // 题目
        private String name;

        // 解析
        private String parses;

        // 正确答案
        private String correctAnswer;

        // 已选答案
        private String selectAnswer;

        // 选项
        private Map<String, Object> content;
    }
}

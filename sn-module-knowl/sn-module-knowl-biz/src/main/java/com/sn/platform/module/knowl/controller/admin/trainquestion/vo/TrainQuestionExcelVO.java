package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 培训题库 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TrainQuestionExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("考试题目")
    private String name;

    @ExcelProperty("题目类型(knowl_question_type)，0 单选 1 多选 2 判断")
    private Integer type;

    @ExcelProperty("题目图片")
    private String fileUrl;

    @ExcelProperty("答案解析")
    private String parses;

    @ExcelProperty("题目内容Json字符串")
    private Map<String, Object> content;

    @ExcelProperty("正确答案，使用\",\"隔开")
    private String correctAnswer;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

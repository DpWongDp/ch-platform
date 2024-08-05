package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author LLD
 * @date 2023/10/24
 */
@Schema(description = "管理后台 - 培训题库 Excel 导入VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免导入有问题
public class TrainQuestionImportExeclVO {

    @ExcelProperty("考试题目")
    private String name;

    @ExcelProperty("题目类型，0 单选 1 多选 2 判断")
    private Integer type;

    @ExcelProperty("答案解析")
    private String parses;

    @ExcelProperty("选项A")
    private String optionA;

    @ExcelProperty("选项B")
    private String optionB;

    @ExcelProperty("选项C")
    private String optionC;

    @ExcelProperty("选项D")
    private String optionD;

    @ExcelProperty("选项E")
    private String optionE;

    @ExcelProperty("选项F")
    private String optionF;

    @ExcelProperty("正确答案，使用\",\"隔开")
    private String correctAnswer;
}

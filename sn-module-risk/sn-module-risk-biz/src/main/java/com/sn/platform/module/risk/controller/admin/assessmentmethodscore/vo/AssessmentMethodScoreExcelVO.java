package com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 风险评估方法分值 Excel VO
 *
 * @author 广西文船
 */
@Data
public class AssessmentMethodScoreExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("分值(可能性/暴露频率/严重度)")
    private BigDecimal score;

    @ExcelProperty("事故发生可能性/暴露于危险环境的频繁程度/发生事故产生的后果")
    private String text;

    @ExcelProperty("类型：可能性(L)/暴露频率(E)/严重度(C)")
    private String type;

}

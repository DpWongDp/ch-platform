package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Map;

/**
 * 考试用户绑定 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ExamineUserBindExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("考试计划id")
    private Long examineInfoId;

    @ExcelProperty("试卷id")
    private Long papersId;

    @ExcelProperty("用户id")
    private Long userId;

    @ExcelProperty("考试状态: 0缺考 1参考")
    private Integer examineState;

    @ExcelProperty("考试结果: 0不合格 1合格")
    private Integer examineResult;

    @ExcelProperty("考试成绩")
    private Integer resultNum;

    @ExcelProperty("试卷内容,以json字符串存储")
    private Map<String, Object> papersContent;

}

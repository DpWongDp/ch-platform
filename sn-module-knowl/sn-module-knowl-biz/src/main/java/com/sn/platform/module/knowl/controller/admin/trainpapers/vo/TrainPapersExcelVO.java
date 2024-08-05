package com.sn.platform.module.knowl.controller.admin.trainpapers.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 培训试卷 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TrainPapersExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("试卷名称")
    private String name;

    @ExcelProperty("试卷类型(knowl_papers_type)")
    private Integer type;

    @ExcelProperty("总分")
    private Integer total;

    @ExcelProperty("启停状态(flow_status)，0停用 1启用")
    private Integer state;

    @ExcelProperty("合格分")
    private Integer passTotal;

    @ExcelProperty("题目内容json字符串")
    private Map<String, Object> content;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

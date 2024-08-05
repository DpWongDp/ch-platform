package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Map;

/**
 * 培训用户绑定 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TrainUserBindExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("培训计划id")
    private Long trainInfoId;

    @ExcelProperty("用户id")
    private Long userId;

    @ExcelProperty("用户名称")
    private String userName;

    @ExcelProperty("完成情况，0未完成 1已完成")
    private Integer finished;

    @ExcelProperty("培训内容，json字符串存储")
    private Map<String, Object> trainContent;

}

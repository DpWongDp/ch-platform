package com.sn.platform.module.knowl.controller.admin.traincourseware.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 培训课件 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TrainCoursewareExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("课件名称")
    private String name;

    @ExcelProperty("课件Url")
    private String fileUrl;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

package com.sn.platform.module.assets.controller.admin.processtypelink.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产工艺映射 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class ProcessTypeLinkExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工艺类型id宏观")
    private Long processTypeId;

    @ExcelProperty("工艺类型id微观")
    private Long processTypeDeId;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

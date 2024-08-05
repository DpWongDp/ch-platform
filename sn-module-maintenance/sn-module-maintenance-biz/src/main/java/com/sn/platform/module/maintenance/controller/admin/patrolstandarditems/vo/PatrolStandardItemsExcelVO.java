package com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 维保标准关联项目表(保养,巡检) Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolStandardItemsExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("巡检项目标题")
    private String emergencyProjectName;

    @ExcelProperty("巡检标准id")
    private Long templateId;

    @Schema(description = "答案C")
    private String column3;

    @Schema(description = "答案D")
    private String column4;

    @Schema(description = "答案E")
    private String column5;

    @Schema(description = "答案A")
    private String column1;

    @Schema(description = "答案B")
    private String column2;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

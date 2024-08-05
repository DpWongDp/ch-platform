package com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 巡检标准配置 Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolStandardExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("标准编号")
    private String templateCode;

    @ExcelProperty("标准名称")
    private String templateName;

    @ExcelProperty("适用设备类型")
    private Long deviceTypeId;

    @ExcelProperty("备注")
    private String remark;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

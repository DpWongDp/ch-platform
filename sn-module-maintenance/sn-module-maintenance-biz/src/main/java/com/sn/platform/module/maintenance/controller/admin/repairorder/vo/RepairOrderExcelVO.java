package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 报修工单管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RepairOrderExcelVO {



    @ExcelProperty("工单单号")
    private String caseNo;

    @ExcelProperty("报修类型")
    private String repairTypeName;

    @ExcelProperty("报修人员")
    private String repairUserName;

    @ExcelProperty("报修人电话")
    private String repairUserPhone;
    @ExcelProperty("报修时间")
    private LocalDateTime repairTime;

    @ExcelProperty("故障详情描述")
    private String repairTitle;

    @ExcelProperty("状态")
    private String orderStatusName;
}

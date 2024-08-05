package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 报修工单评价管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RepairEvaluationExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("响应效率评价分")
    private Double responseEfficiency;

    @ExcelProperty("服务质量评价分")
    private Double serviceQuality;

    @ExcelProperty("满意度评价分")
    private Double satisfaction;

    @ExcelProperty("备注")
    private String remark;
    @ExcelProperty("工单id")
    private Long orderId;
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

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

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工单单号")
    private String caseNo;

    @ExcelProperty("报修类型")
    private Integer repairType;

    @ExcelProperty("报修人员")
    private Integer repairUserId;

    @ExcelProperty("报修时间")
    private LocalDateTime repairTime;

    @ExcelProperty("报修人电话")
    private String repairUserPhone;

    @ExcelProperty("报修设备id")
    private Integer repairDeviceId;

    @ExcelProperty("故障详情描述")
    private String repairTitle;

    @ExcelProperty("工单状态：0.待受理 1.已受理 2.已派单 3.已接单 4.维修中 5.已修复 6.结单 7.撤销")
    private String orderStatus;

    @ExcelProperty("故障照片")
    private String repairImages;

    @ExcelProperty("工单来源: 1 电话客服  2 日常巡检  3 移动APP")
    private String orderSource;

    @ExcelProperty("维修人员")
    private String repairPersonnel;

    @ExcelProperty("维修完成时间")
    private LocalDateTime finishedTime;
    @Schema(description = "维修完的照片")
    private String finishedImages;

    @Schema(description = "维修完成的描述")
    private String finishedRemarks;
    @ExcelProperty("故障详细位置")
    private String address;

    @ExcelProperty("故障所在区域")
    private String deviceLocationId;

    @ExcelProperty("返修原因")
    private String reworkingReason;

    @ExcelProperty("设备ID")
    private String deviceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @ExcelProperty("bpm工单编号")
    private String instanceId;

}

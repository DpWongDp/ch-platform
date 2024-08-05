package com.sn.platform.module.risk.controller.admin.casualphoto.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 随手拍 Excel VO
 *
 * @author 广西文船
 */
@Data
public class CasualPhotoExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("隐患问题描述")
    private String name;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("隐患类型ID(vulnerability_type.id)")
    private Long vulnerabilityTypeId;

    @ExcelProperty("隐患类型名称")
    private String vulnerabilityTypeName;

    @ExcelProperty("隐患级别(0一般隐患 1严重隐患)")
    private String vulnerabilityLevel;

    @ExcelProperty("隐患时间")
    private LocalDateTime occurTime;

    @ExcelProperty("发生区域")
    private String occurLocation;

    @ExcelProperty("关联设备IDS(逗号分割)")
    private String deviceIds;

    @ExcelProperty("关联设备名称(逗号分割)")
    private String deviceNames;

    @ExcelProperty("隐患审核人ID")
    private Long judgeId;

    @ExcelProperty("隐患审核人姓名")
    private String judgeName;

    @ExcelProperty("抄送人IDS")
    private String copierForIds;

    @ExcelProperty("抄送人姓名")
    private String copierForName;

    @ExcelProperty("备注")
    private String description;

    @ExcelProperty("附件")
    private String attach;

    @ExcelProperty("整改部门ID")
    private Long deptId;

    @ExcelProperty("整改部门名称")
    private String deptName;

    @ExcelProperty("限制整改日期")
    private LocalDate limitTime;

    @ExcelProperty("实际整改日期")
    private LocalDate actualTime;

    @ExcelProperty("随后拍状态(0审核中,1无隐患,2待整改,3待验收,4验收不合格,5已整改)")
    private Integer state;

    /**
     * 整改人ID
     */
    @ExcelProperty("整改人ID")
    private Long reformId;
    /**
     * 整改人姓名
     */
    @ExcelProperty("整改人姓名")
    private String reformName;
    /**
     * 整改结果(图片URL)
     */
    @ExcelProperty("整改结果(图片URL)")
    private String reformResult;
    /**
     * 整改意见
     */
    @ExcelProperty("整改意见")
    private String reformRemark;
    /**
     * 验收人ID
     */
    @ExcelProperty("验收人ID")
    private Long reviewId;
    /**
     * 验收人姓名
     */
    @ExcelProperty("验收人姓名")
    private String reviewName;
    /**
     * 验收结果(图片URL)
     */
    @ExcelProperty("验收结果(图片URL)")
    private String reviewResult;
    /**
     * 验收意见
     */
    @ExcelProperty("验收意见")
    private String reviewRemark;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ExcelProperty("整改时间")
    private LocalDateTime reformTime;
    
    @ExcelProperty("验收时间")
    private LocalDateTime reviewTime;
    /**
     * 是否逾期(0否,1是)
     */
    @ExcelProperty("是否逾期(0否,1是)")
    private Integer expired;
}

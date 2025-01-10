package com.sn.platform.module.building.controller.admin.accountmaintenance.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产维保 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccountMaintenanceRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15899")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "工单编号")
    @ExcelProperty("工单编号")
    private String code;

    @Schema(description = "保修人ID", example = "19677")
    @ExcelProperty("保修人ID")
    private Long reportId;

    @Schema(description = "报修人", example = "王五")
    @ExcelProperty("报修人")
    private String reportName;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String mobile;

    @Schema(description = "状态(0待派单, 1处理中, 2已处理,3审批通过,4审批驳回)", example = "2")
    @ExcelProperty("状态(0待派单, 1处理中, 2已处理,3审批通过,4审批驳回)")
    private Integer status;

    @Schema(description = "保修描述")
    @ExcelProperty("保修描述")
    private String remarks;

    @Schema(description = "资产ID", example = "17939")
    @ExcelProperty("资产ID")
    private Long accountId;

    @Schema(description = "资产名称", example = "芋艿")
    @ExcelProperty("资产名称")
    private String accountName;

    @Schema(description = "资产编号")
    @ExcelProperty("资产编号")
    private String accountCode;

    @Schema(description = "资产位置id", example = "31213")
    @ExcelProperty("资产位置id")
    private Long accountSpaceId;

    @Schema(description = "资产位置名称", example = "张三")
    @ExcelProperty("资产位置名称")
    private String accountSpaceName;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "规格编号")
    @ExcelProperty("规格编号")
    private String specificationModel;

    @Schema(description = "资产所属部门ID ", example = "4603")
    @ExcelProperty("资产所属部门ID ")
    private Long accountDeptId;

    @Schema(description = "资产所属部门", example = "王五")
    @ExcelProperty("资产所属部门")
    private String accountDeptName;

    @Schema(description = "保修图片(最多3张,逗号分隔)")
    @ExcelProperty("保修图片(最多3张,逗号分隔)")
    private String reqPics;

    @Schema(description = "维修人员ID", example = "6970")
    @ExcelProperty("维修人员ID")
    private Long maintainerId;

    @Schema(description = "维修人员", example = "芋艿")
    @ExcelProperty("维修人员")
    private String maintainerName;

    @Schema(description = "维修人员ID", example = "26491")
    @ExcelProperty("维修人员ID")
    private Long maintainerDeptId;

    @Schema(description = "维修人员部分", example = "芋艿")
    @ExcelProperty("维修人员部分")
    private String maintainerDeptName;

    @Schema(description = "维修人员手机")
    @ExcelProperty("维修人员手机")
    private String maintainerMobile;

    @Schema(description = "维修情况描述", example = "你说的对")
    @ExcelProperty("维修情况描述")
    private String resultDescription;

    @Schema(description = "维修图片(最多3张,逗号分隔)")
    @ExcelProperty("维修图片(最多3张,逗号分隔)")
    private String resultPics;

    @Schema(description = "审批人ID")
    @ExcelProperty("审批人ID")
    private Long approver;

    @Schema(description = "审批人", example = "王五")
    @ExcelProperty("审批人")
    private String approverName;

    @Schema(description = "审批意见(500字)")
    @ExcelProperty("审批意见(500字)")
    private String approveRemarks;

    @Schema(description = "审批结果(0驳回,1通过)")
    @ExcelProperty("审批结果(0驳回,1通过)")
    private Integer approveResult;

    @Schema(description = "审批时间")
    @ExcelProperty("审批时间")
    private LocalDateTime approveTime;

    /**
     * 报修时间
     */
    @ExcelProperty("报修时间")
    @Schema(description = "报修时间")
    private LocalDateTime reportTime;

    @Schema(description = "资产品类ID", example = "3870")
    @ExcelProperty("资产品类ID")
    private Long accountConfigId;

    @Schema(description = "资产品类名称", example = "王五")
    @ExcelProperty("资产品类名称")
    private String accountConfigName;
}
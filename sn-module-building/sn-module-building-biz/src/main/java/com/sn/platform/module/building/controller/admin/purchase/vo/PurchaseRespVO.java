package com.sn.platform.module.building.controller.admin.purchase.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 采购 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseRespVO {

    @Schema(description = "id主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11348")
    @ExcelProperty("id主键")
    private Long id;

    @Schema(description = "采购单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("采购单编号")
    private String purchaseNumber;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer quantity;

    @Schema(description = "资产总值")
    @ExcelProperty("资产总值")
    private Long amount;

    @Schema(description = "采购申请人id", example = "2366")
    @ExcelProperty("采购申请人id")
    private Long applicantId;

    @Schema(description = "采购申请人姓名", example = "赵六")
    @ExcelProperty("采购申请人姓名")
    private String applicantName;

    @Schema(description = "采购申请说明", example = "随便")
    @ExcelProperty("采购申请说明")
    private String remark;

    @Schema(description = "申请时间/提单时间")
    @ExcelProperty("申请时间/提单时间")
    private LocalDateTime applyTime;

    @Schema(description = "采购单状态(0:待审核；1：批准；2：驳回)", example = "1")
    @ExcelProperty("采购单状态(0:待审核；1：批准；2：驳回)")
    private Integer status;

    @Schema(description = "审批人id", example = "6774")
    @ExcelProperty("审批人id")
    private Long approverId;

    @Schema(description = "审批人姓名", example = "芋艿")
    @ExcelProperty("审批人姓名")
    private String approverName;

    @Schema(description = "审批内容")
    @ExcelProperty("审批内容")
    private String result;

    @Schema(description = "审批时间")
    @ExcelProperty("审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "资产集合")
    private List<AccountDO> accountList;

}
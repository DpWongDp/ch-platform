package com.sn.platform.module.building.controller.admin.depreciationrecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产折旧处置记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DepreciationRecordRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27603")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "处置单编号")
    @ExcelProperty("处置单编号")
    private String code;

    @Schema(description = "处置金额")
    @ExcelProperty("处置金额")
    private BigDecimal total;

    @Schema(description = "处置原因", example = "不香")
    @ExcelProperty("处置原因")
    private String reason;

    @Schema(description = "登记人")
    @ExcelProperty("登记人")
    private Long registrant;

    @Schema(description = "登记时间")
    @ExcelProperty("登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime registerTime;

    @Schema(description = "状态(0待审批,1审批通过,2审批驳回)", example = "1")
    @ExcelProperty("状态(0待审批,1审批通过,2审批驳回)")
    private Integer status;

    @Schema(description = "审批人ID")
    @ExcelProperty("审批人ID")
    private Long approver;

    @Schema(description = "审批人姓名", example = "芋艿")
    @ExcelProperty("审批人姓名")
    private String approverName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;
    /**
     * 资产ID(逗号分隔)
     */
    @Schema(description = "资产ID(逗号分隔)")
    @ExcelProperty("资产ID(逗号分隔)")
    private String accounts;

    @Schema(description = "资产列表")
    @ExcelProperty("资产列表")
    private List<AccountRespVO> accountList;

    @Schema(description = "审批时间")
    @ExcelProperty("审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime approveTime;

    @Schema(description = "审批备注")
    @ExcelProperty("审批备注")
    private String approveRemarks;
}
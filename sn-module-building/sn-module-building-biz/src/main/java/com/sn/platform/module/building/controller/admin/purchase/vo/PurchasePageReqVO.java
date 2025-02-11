package com.sn.platform.module.building.controller.admin.purchase.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 采购分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PurchasePageReqVO extends PageParam {

    @Schema(description = "采购单编号")
    private String purchaseNumber;

    @Schema(description = "资产数量")
    private Integer quantity;

    @Schema(description = "资产总值")
    private Long amount;

    @Schema(description = "采购申请人id", example = "2366")
    private Long applicantId;

    @Schema(description = "采购申请人姓名", example = "赵六")
    private String applicantName;

    @Schema(description = "采购申请说明", example = "随便")
    private String remark;

    @Schema(description = "申请时间/提单时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] applyTime;

    @Schema(description = "采购单状态(0:待审核；1：批准；2：驳回)", example = "1")
    private Integer status;

    @Schema(description = "审批人id", example = "6774")
    private Long approverId;

    @Schema(description = "审批人姓名", example = "芋艿")
    private String approverName;

    @Schema(description = "审批内容")
    private String result;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] approveTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
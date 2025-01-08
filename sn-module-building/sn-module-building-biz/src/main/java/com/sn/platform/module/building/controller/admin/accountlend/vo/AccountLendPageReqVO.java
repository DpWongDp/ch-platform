package com.sn.platform.module.building.controller.admin.accountlend.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产借调分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccountLendPageReqVO extends PageParam {

    @Schema(description = "编号")
    private String code;

    @Schema(description = "登记人ID")
    private Long registrant;

    @Schema(description = "登记人姓名", example = "王五")
    private String registrantName;

    @Schema(description = "资产数量")
    private Long total;

    @Schema(description = "借出人ID")
    private Long lender;

    @Schema(description = "借出人", example = "赵六")
    private String lenderName;

    @Schema(description = "情况说明(500字)")
    private String remarks;

    @Schema(description = "审核人ID")
    private Long auditor;

    @Schema(description = "审核人", example = "李四")
    private String auditName;

    @Schema(description = "登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] registrationTime;

    @Schema(description = "预计归还时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] expectedTime;

    @Schema(description = "资产列表")
    private String accounts;

    @Schema(description = "状态(0待审批,1审批驳回,2待借调,3已借调)", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
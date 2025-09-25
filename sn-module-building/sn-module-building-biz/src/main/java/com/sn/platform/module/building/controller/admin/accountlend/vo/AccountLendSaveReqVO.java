package com.sn.platform.module.building.controller.admin.accountlend.vo;

import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产借调新增/修改 Request VO")
@Data
public class AccountLendSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19618")
    private String id;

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
    private LocalDateTime registrationTime;

    @Schema(description = "预计归还时间")
    private LocalDateTime expectedTime;

    @Schema(description = "资产列表")
    private String accounts;

    @Schema(description = "状态(0待审批,1审批驳回,2待借调,3已借调)", example = "2")
    private Integer status;

    @Schema(description = "审批意见")
    private String results;

    @Schema(description = "审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "资产列表")
    private List<AccountRespVO> accountList;

}
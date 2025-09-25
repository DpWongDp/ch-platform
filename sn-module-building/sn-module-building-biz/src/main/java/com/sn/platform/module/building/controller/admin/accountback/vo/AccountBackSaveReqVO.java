package com.sn.platform.module.building.controller.admin.accountback.vo;

import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产归还新增/修改 Request VO")
@Data
public class AccountBackSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7282")
    private String id;

    @Schema(description = "借调编码")
    private String code;

    @Schema(description = "关联借调单", example = "5098")
    private String lendId;

    @Schema(description = "资产数量")
    private Long total;

    @Schema(description = "登记人ID")
    private Long registrant;

    @Schema(description = "登记人", example = "张三")
    private String registrantName;

    @Schema(description = "登记时间")
    private LocalDateTime registrationTime;

    @Schema(description = "接收人ID")
    private Long recipient;

    @Schema(description = "接收人", example = "李四")
    private String recipientName;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "资产列表")
    private List<AccountRespVO> accountList;

}
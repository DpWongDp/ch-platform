package com.sn.platform.module.building.controller.admin.scrapbill.vo;

import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产报废报丢转移管理新增/修改 Request VO")
@Data
public class ScrapBillSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "457")
    private Long id;

    @Schema(description = "领用编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useNumber;

    @Schema(description = "资产数量")
    private Integer numbers;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Integer type;

    @Schema(description = "报废/报丢/转移工单状态(scrap_bill_order_status)")
    private Integer status;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "审批人id")
    private Long approverId;

    @Schema(description = "审批人姓名")
    private String approverName;

    @Schema(description = "审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "审批结果")
    private String results;

    @Schema(description = "设备list")
    private List<AccountDO> accountDOList;

}
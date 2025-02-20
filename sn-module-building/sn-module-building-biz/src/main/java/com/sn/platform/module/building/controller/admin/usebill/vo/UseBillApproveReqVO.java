package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 领用工单审核功能 request VO
 * @date 2025/2/20
 */
@Schema(description = "管理后台 - 领用工单审核功能 request VO")
@Data
public class UseBillApproveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8581")
    private Long id;

    @Schema(description = "领用编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useNumber;

    @Schema(description = "领用人/退库人id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long useUserId;

    @Schema(description = "领用人/退库人名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useUserName;

    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer numbers;

    @Schema(description = "类型(参考枚举property_use_type)", example = "2")
    private Integer type;

    @Schema(description = "工单审核状态")
    private Integer status;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "审批信息")
    private String results;

    @Schema(description = "设备list")
    private List<AccountDO> accountDOList;
}

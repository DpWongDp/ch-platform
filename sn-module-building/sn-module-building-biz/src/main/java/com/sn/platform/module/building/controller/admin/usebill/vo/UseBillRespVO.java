package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产领用退库管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class UseBillRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8581")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "领用编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("领用编号")
    private String useNumber;

    @Schema(description = "领用人/退库人id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long useUserId;

    @Schema(description = "领用人/退库人名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useUserName;

    @Schema(description = "审核结果", requiredMode = Schema.RequiredMode.REQUIRED)
    private String results;

    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer numbers;

    @Schema(description = "领用日期(退库日期)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("领用日期(退库日期)")
    private LocalDateTime useTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "2")
    @ExcelProperty("类型(0:领用,1:退库)")
    private Long type;

    @Schema(description = "工单状态 scrap_bill_order_status", example = "2")
    private Long status;

    @Schema(description = "bpm编号", example = "2")
    private String instanceId;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "登记人")
    @ExcelProperty("登记人")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "资产列表")
    private List<AccountDO> accountDOList;

    @Schema(description = "审批人id", example = "6774")
    private Long approverId;

    @Schema(description = "审批人姓名", example = "芋艿")
    private String approverName;

    @Schema(description = "审批时间")
    private String approveTime;

    @Schema(description = "关联编号")
    private String linkCode;

}
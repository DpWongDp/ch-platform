package com.sn.platform.module.building.controller.admin.scrapbill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产报废报丢转移管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScrapBillRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "457")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "报废/报丢/转移编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报废/报丢/转移编号")
    private String useNumber;

    @Schema(description = "登记类型", example = "2")
    @ExcelProperty("登记类型")
    private Long scrapType;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "审批人id")
    private Long approverId;

    @Schema(description = "审批人姓名")
    private String approverName;

    @Schema(description = "审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "审批结果")
    @ExcelProperty("审批结果")
    private String results;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    @ExcelProperty("类型(参考枚举property_use_type)")
    private Long type;

    @Schema(description = "工单状态")
    private Long status;

    @Schema(description = "流程编号")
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
}
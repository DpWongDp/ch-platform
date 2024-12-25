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

    @Schema(description = "领用编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("领用编号")
    private String useNumber;

    @Schema(description = "登记类型", example = "2")
    @ExcelProperty("登记类型")
    private Long scrapType;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;
    /**
     * 审核结果
     */
    @Schema(description = "结果")
    @ExcelProperty("结果")
    private String results;
    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    @ExcelProperty("类型(参考枚举property_use_type)")
    private Long type;
    /**
     * 工单状态 scrap_bill_order_status
     */
    private Long status;
    /**
     * bpm编号
     */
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
    /**
     *资产列表
     */
    private List<AccountDO> accountDOList;
}
package com.sn.platform.module.building.controller.admin.detachbill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产安装拆卸管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DetachBillRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32489")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "安装编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装编号")
    private String installNumber;

    @Schema(description = "安装类型", example = "2")
    @ExcelProperty("安装类型")
    private Long installType;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "安装日期(拆卸日期)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装日期(拆卸日期)")
    private LocalDateTime storeTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    @ExcelProperty("类型(0:安装,1:拆卸)")
    private Long type;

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
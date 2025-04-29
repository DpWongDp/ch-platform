package com.sn.platform.module.building.controller.admin.rcategoryconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产品类管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RcategoryConfigRealTimeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8082")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "品类编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("品类编号")
    private String rcategoryCode;

    @Schema(description = "品类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("品类名称")
    private String rcategoryName;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("资产名称")
    private String propertyName;

    @Schema(description = "资产类型id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9686")
    @ExcelProperty("资产类型id")
    private Long typeId;

    @Schema(description = "资产类型名字", example = "赵六")
    @ExcelProperty("资产类型名字")
    private String typeName;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "安全库存上限")
    @ExcelProperty("安全库存上限")
    private Integer inventoryUpLimit;

    @Schema(description = "安全库存下限")
    @ExcelProperty("安全库存下限")
    private Integer inventoryLowerLimit;
    @Schema(description = "当前库存")
    @ExcelProperty("当前库存")
    private Integer currentInventory;
    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计量单位")
    private String unit;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    @ExcelProperty("启用状态")
    private Integer status;

    @Schema(description = "是否有折旧方案(0:否;1:是)")
    @ExcelProperty("是否有折旧方案")
    private Integer hasDepreciationScheme;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "资产列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<AccountDO> list;
}
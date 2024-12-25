package com.sn.platform.module.building.controller.admin.storebill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产入库出库管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreBillRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "219")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "出入库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出入库单号")
    private String storeNumber;

    @Schema(description = "出入库类型", example = "1")
    @ExcelProperty("出入库类型")
    private Long storageType;

    @Schema(description = "出入库仓库id", example = "5961")
    @ExcelProperty("出入库仓库id")
    private Long storageStoreId;

    @Schema(description = "出入库仓库id", example = "王五")
    @ExcelProperty("出入库仓库id")
    private String storageStoreName;

    @Schema(description = "出入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出入库时间")
    private LocalDateTime storeTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    @ExcelProperty("类型(参考枚举property_use_type)")
    private Long type;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String creator;
    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "领用单id")
    @ExcelProperty("领用单id")
    private Long useBillId;
    @Schema(description = "领用单单号")
    @ExcelProperty("领用单单号")
    private String useBillCode;

    /**
     *资产列表
     */
    private List<AccountDO> accountDOList;
}
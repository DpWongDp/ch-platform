package com.sn.platform.module.building.controller.admin.storeresource.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产仓库台账信息中间 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreResourceRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2830")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("编号")
    private String useNumber;

    @Schema(description = "资产台账id", example = "29448")
    @ExcelProperty("资产台账id")
    private Long propertyId;
    /**
     * 类型
     */
    @Schema(description = "类型")
    private String type;
    /**
     * 空间名字
     */
    private String newSpaceId;
    /**
     * 空间名字
     */
    private String newSpaceName;
    /**
     *  rfidCode
     */
    @Schema(description = "rfidCode")
    private String rfidCode;
    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
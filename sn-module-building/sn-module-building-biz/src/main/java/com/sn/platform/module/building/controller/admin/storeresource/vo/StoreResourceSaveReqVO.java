package com.sn.platform.module.building.controller.admin.storeresource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - 资产仓库台账信息中间新增/修改 Request VO")
@Data
public class StoreResourceSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2830")
    private Long id;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "编号不能为空")
    private String useNumber;

    @Schema(description = "资产台账id", example = "29448")
    private Long propertyId;
    /**
     * 类型
     */
    @Schema(description = "类型", example = "29448")
    private String type;
    /**
     * 空间名字
     */
    @Schema(description = "空间名字", example = "29448")
    private String spaceName;
    /**
     *  rfidCode
     */
    @Schema(description = "rfidCode", example = "29448")
    private String rfidCode;
    @Schema(description = "情况说明")
    private String remarks;

}
package com.sn.platform.module.building.controller.admin.storeconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - 仓库信息管理新增/修改 Request VO")
@Data
public class StoreConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8247")
    private Long id;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "仓库名称不能为空")
    private String storeName;

    @Schema(description = "父id", example = "22553")
    private Long parentId;

    @Schema(description = "父名称", example = "芋艿")
    private String parentName;

    @Schema(description = "地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "地址不能为空")
    private String spaceName;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "2")
    private Integer status;

    @Schema(description = "位置id(空间数据的id)")
    private Long locationId;

    @Schema(description = "位置名称(空间数据的名称)")
    private String locationName;

}
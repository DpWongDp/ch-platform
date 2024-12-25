package com.sn.platform.module.building.controller.admin.detachbill.vo;

import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产安装拆卸管理新增/修改 Request VO")
@Data
public class DetachBillSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32489")
    private Long id;

    @Schema(description = "安装编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String installNumber;

    @Schema(description = "安装类型", example = "2")
    private Long installType;

    @Schema(description = "资产数量")
    private Integer numbers;

    @Schema(description = "安装日期(拆卸日期)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "安装日期(拆卸日期)不能为空")
    private LocalDateTime storeTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Long type;

    @Schema(description = "情况说明")
    private String remarks;
    @Schema(description = "设备list")
    private List<StoreResourceDO> accountDOList;
}
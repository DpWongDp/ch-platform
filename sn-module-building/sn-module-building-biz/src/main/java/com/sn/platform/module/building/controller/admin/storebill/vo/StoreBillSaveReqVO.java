package com.sn.platform.module.building.controller.admin.storebill.vo;

import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产入库出库管理新增/修改 Request VO")
@Data
public class StoreBillSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "219")
    private Long id;

    @Schema(description = "出入库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String storeNumber;

    @Schema(description = "出入库类型", example = "1")
    private Long storageType;

    @Schema(description = "出入库仓库id", example = "5961")
    private Long storageStoreId;

    @Schema(description = "出入库仓库id", example = "王五")
    private String storageStoreName;

    @Schema(description = "出入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出入库时间不能为空")
    private LocalDateTime storeTime;
    /**
     * 领用工单
     */
    @Schema(description = "领用工单id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long useBillId;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Long type;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "设备list")
    private List<StoreResourceDO> accountDOList;
}
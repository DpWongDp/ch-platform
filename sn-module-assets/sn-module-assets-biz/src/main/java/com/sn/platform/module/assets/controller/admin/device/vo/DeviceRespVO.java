package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 设备信息 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRespVO extends DeviceBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7771")
    private String id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
    private String label;

    /**
     * 分类ID
     */
    @Schema(description = "分类ID")
    private String categoryId;

    /**
     * 分类编号
     */
    @Schema(description = "分类编号")
    private String categoryCode;
    /**
     * 分类名称
     */
    @Schema(description = "分类名称")
    private String  categoryName;



    /**
     * 产品编号
     */
    @Schema(description = "产品编号")
    private String productCode;

    @Schema(description = "最后更新时间")
    private LocalDateTime updateTime;
}

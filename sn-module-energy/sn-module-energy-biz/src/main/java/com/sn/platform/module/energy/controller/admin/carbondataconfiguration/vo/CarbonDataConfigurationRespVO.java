package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 碳数据配置关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonDataConfigurationRespVO extends CarbonDataConfigurationBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "443")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "编辑时间")
    private LocalDateTime updateTime;
}

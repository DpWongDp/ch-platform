package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 碳数据配置关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonDataConfigurationUpdateReqVO extends CarbonDataConfigurationBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "443")
    @NotNull(message = "主键不能为空")
    private Long id;

}

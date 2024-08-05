package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 碳数据配置关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonDataConfigurationCreateReqVO extends CarbonDataConfigurationBaseVO {

}

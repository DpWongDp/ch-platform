package com.sn.platform.module.energy.controller.admin.carbonquota.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳配额创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonQuotaCreateReqVO extends CarbonQuotaBaseVO {

}

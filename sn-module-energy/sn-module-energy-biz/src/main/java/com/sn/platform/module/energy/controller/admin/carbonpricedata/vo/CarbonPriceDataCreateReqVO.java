package com.sn.platform.module.energy.controller.admin.carbonpricedata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳定价数据创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonPriceDataCreateReqVO extends CarbonPriceDataBaseVO {

}

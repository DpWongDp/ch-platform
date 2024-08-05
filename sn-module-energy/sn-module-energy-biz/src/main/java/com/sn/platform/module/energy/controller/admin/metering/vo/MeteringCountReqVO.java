package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 电表,水表,气表用能参数传递类 Request VO")
@Data
@ToString(callSuper = true)
public class MeteringCountReqVO {

    @Schema(description = "能源类型(1.电,2.水,3.气)", example = "1")
    @NotNull
    private Integer energyType;

    @Schema(description = "产品编码", example = "camera,camera")
    @NotNull
    private String productCodes;

    @Schema(description = "日期类型（year/month/week/day/hour）", example = "week")
    @NotNull
    private String dateType;
}

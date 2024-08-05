package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 报表统计入参 VO
 * @author LLD
 * @date 2024/5/20
 */
@Data
public class CarbonLetOutCountVO {

    @Schema(description = "时间类型", example = "year:本年 month:本月 默认:month")
    private String dateType;
}

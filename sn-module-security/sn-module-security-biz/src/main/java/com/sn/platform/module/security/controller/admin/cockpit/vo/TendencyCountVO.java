package com.sn.platform.module.security.controller.admin.cockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 趋势统计 VO
 * @author LLD
 * @date 2024/10/31
 */
@Data
public class TendencyCountVO {

    @Schema(description = "数值Y轴")
    private List<BigDecimal> valueY;

    @Schema(description = "时间X轴")
    private List<String> timeX;
}

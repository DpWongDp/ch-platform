package com.sn.platform.module.security.controller.admin.cockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 趋势统计 VO
 * @author LLD
 * @date 2024/10/31
 */
@Data
public class VisitorAppointmentTendencyCountVO {

    @Schema(description = "到访数值Y轴")
    private List<Integer> visitValueY;

    @Schema(description = "时间X轴")
    private List<String> timeX;

    @Schema(description = "预约数值Y轴")
    private List<Integer> subscribeValueY;
}

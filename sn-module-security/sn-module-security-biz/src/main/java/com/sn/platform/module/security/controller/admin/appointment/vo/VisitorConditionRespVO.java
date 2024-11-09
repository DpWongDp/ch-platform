package com.sn.platform.module.security.controller.admin.appointment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 访客预约情况 resp VO
 * @author LLD
 * @date 2024/11/9
 */
@Data
@NoArgsConstructor(staticName = "of")
public class VisitorConditionRespVO {

    @Schema(description = "今日预约数")
    private Integer todaySubscribeTotal;

    @Schema(description = "预约到访数")
    private Integer visitTotal;

    @Schema(description = "今日未到访数")
    private Integer noVisitTotal;
}

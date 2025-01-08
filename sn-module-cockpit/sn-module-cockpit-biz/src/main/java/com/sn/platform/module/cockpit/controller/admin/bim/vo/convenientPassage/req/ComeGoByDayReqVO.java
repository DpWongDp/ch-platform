package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 根据区域编码统计一个月内访客出入情况Request VO
 * @date 2025/1/6
 */
@Data
@Builder
public class ComeGoByDayReqVO {

    @Schema(description = "区域编码")
    private String deviceLocationCode;

    @NotBlank(message = "进出类型不能为空")
    @Schema(description = "进出类型(1:进;2:出)")
    private String type;

    @NotBlank(message = "开始时间不能为空")
    @Schema(description = "开始时间")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @Schema(description = "结束时间")
    private String endTime;
}

package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行记录统计response VO
 * @date 2025/1/7
 */
@Data
@Builder
public class ComeGoByHourReqVO {

    @NotBlank
    @Schema(description = "开始时间")
    private String startTime;

    @NotBlank
    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "通行类型(1:进园;2:出园;不填则统计进出总数)")
    private String type;

    @Schema(description = "查询范围（0：今日，1：本月，3：本年）")
    private Integer interval;
}

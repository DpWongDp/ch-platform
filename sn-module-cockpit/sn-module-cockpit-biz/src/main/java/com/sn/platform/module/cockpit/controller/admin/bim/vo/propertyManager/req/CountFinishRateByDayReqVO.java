package com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备修复完成率 request VO
 * @date 2025/1/9
 */
@Data
@Builder
public class CountFinishRateByDayReqVO {

    @NotBlank(message = "区域编码不可为空(1:整个园区;F:房建;D:洞库)")
    @Schema(description = "区域编码")
    private String deviceLocationCode;

    @NotBlank(message = "开始时间不可为空")
    @Schema(description = "开始时间")
    private String startTime;

    @NotBlank(message = "结束时间不可为空")
    @Schema(description = "结束时间")
    private String endTime;

}

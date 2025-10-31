package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req;

import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "通行类型(1:进园;2:出园;不填则统计进出总数)")
    private String type;

    @Schema(description = "查询范围（0：今日，1：本月，3：本年）")
    private Integer interval;

    @Schema(description = "进闸机")
    private String enterDeviceIds;

    @Schema(description = "出闸机")
    private String exitDeviceIds;

    @Schema(description = "是否根据人员去重")
    private Boolean distinct;
}

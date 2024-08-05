package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2024/2/2
 */
@Data
public class TrainInfoCountVO {

    @Schema(description = "历史累计总数")
    private Long total;

    @Schema(description = "已筛选总数")
    private Long screenTotal;

    @Schema(description = "已发布总数")
    private Long publishTotal;

    @Schema(description = "未发布总数")
    private Long unPublishTotal;

    @Schema(description = "未开始总数")
    private Long noStartTotal;

    @Schema(description = "进行中总数")
    private Long beDoingTotal;

    @Schema(description = "已结束总数")
    private Long endTotal;

}

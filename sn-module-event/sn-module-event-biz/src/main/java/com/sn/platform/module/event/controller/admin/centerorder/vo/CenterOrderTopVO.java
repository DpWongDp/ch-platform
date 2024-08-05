package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ZHH
 * @description 事件中心查询待处理事件统计
 * @date 2023/11/13 11:27
 */
@Data
public class CenterOrderTopVO implements Serializable {

    @Schema(description = "新增事件")
    private CenterOrderLeftCounterVO newEvent;

    @Schema(description = "AI告警事件")
    private CenterOrderLeftCounterVO aiAlarmEvent;

    @Schema(description = "隐患处理事件")
    private CenterOrderLeftCounterVO hiddenAlarmEvent;

    @Schema(description = "待处理事件")
    private CenterOrderLeftCounterVO todo;

    @Schema(description = "处理中事件")
    private CenterOrderLeftCounterVO deal;

    @Schema(description = "已处理事件")
    private CenterOrderLeftCounterVO finish;
}

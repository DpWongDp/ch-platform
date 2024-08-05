package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ZHH
 * @description
 * @date 2024/2/2 11:33
 */
@Data
public class AlarmInfoCountVO {

    @Schema(description = "历史累计总数")
    private Long total;

    @Schema(description = "已筛选总数")
    private Long screenTotal;

    @Schema(description = "待派单")
    private Long toDeal;

    @Schema(description = "处理中")
    private Long dealing;

    @Schema(description = "已处理")
    private Long deal;

}

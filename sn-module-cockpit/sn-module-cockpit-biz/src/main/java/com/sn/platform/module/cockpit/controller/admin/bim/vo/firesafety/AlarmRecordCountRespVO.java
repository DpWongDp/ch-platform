package com.sn.platform.module.cockpit.controller.admin.bim.vo.firesafety;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 统计今日、本月、本年告警数Response VO类
 * @date 2025/4/17
 */
@Data
@Builder
@Schema(description = "统计今日、本月、本年告警数Response VO类")
public class AlarmRecordCountRespVO {

    @Schema(description = "今日告警数")
    private Long todayTotal;

    @Schema(description = "本月告警数")
    private Long thisMonthTotal;

    @Schema(description = "本年告警数")
    private Long thisYearTotal;

    public static AlarmRecordCountRespVO of(){
        return AlarmRecordCountRespVO.builder()
                .todayTotal(0L)
                .thisMonthTotal(0L)
                .thisYearTotal(0L).build();
    }
}

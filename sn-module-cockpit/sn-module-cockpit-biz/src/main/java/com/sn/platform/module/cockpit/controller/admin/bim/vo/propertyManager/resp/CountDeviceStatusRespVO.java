package com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备各状态数量统计
 * @date 2025/1/10
 */
@Data
@Builder
public class CountDeviceStatusRespVO {

    @Schema(description = "在线")
    private Long online;

    @Schema(description = "离线")
    private Long offline;

    @Schema(description = "总数")
    private Long total;

    @Schema(description = "运行")
    private Long run;

    @Schema(description = "停止")
    private Long stop;

    @Schema(description = "故障")
    private Long fault;

    @Schema(description = "报警")
    private Long alarm;

    public static CountDeviceStatusRespVO of(){
        return CountDeviceStatusRespVO.builder()
                .online(0L)
                .offline(0L)
                .total(0L)
                .run(0L)
                .stop(0L)
                .fault(0L)
                .alarm(0L).build();
    }

}

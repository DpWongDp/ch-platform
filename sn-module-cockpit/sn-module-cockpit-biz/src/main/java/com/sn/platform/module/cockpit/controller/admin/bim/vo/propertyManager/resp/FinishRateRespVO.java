package com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备维修任务 response VO类
 * @date 2025/1/8
 */
@Data
@Builder
public class FinishRateRespVO {

    @Schema(description = "所有工单数量")
    private Integer total;

    @Schema(description = "已完成工单数量")
    private Integer finished;

    @Schema(description = "未完成工单数量")
    private Integer unfinished;

    public static FinishRateRespVO of(){
        return FinishRateRespVO.builder()
                .total(0)
                .finished(0)
                .unfinished(0).build();
    }
}

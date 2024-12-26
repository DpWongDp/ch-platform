package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-设备状态数统计响应对象
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeDeviceStatusCountRespVO {

    @Schema(description = "设备总数")
    private Long totalCount;

    @Schema(description = "设备在线数")
    private Long onlineCount;

    @Schema(description = "设备离线数")
    private Long offlineCount;

    public static HomeDeviceStatusCountRespVO of(){
        return HomeDeviceStatusCountRespVO.builder()
                .totalCount(0L)
                .onlineCount(0L)
                .offlineCount(0L).build();
    }
}

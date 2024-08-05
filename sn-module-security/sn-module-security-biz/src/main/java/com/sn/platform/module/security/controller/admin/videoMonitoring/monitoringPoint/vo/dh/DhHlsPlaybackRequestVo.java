package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.dh;

import lombok.Builder;
import lombok.Data;

/**
 * @author ZHH
 * @date 2023/8/24
 */

@Builder
@Data
public class DhHlsPlaybackRequestVo {


    private String channelId;

    /**
     * 码流类型：1=主码流, 2=辅码流，3=辅码流
     */
    private String streamType;

    /**
     * 支持hls格式
     */
    private String type;
    /**
     * 录像类型：1 表示普通录像
     */
    private String recordType;

    /**
     * 录像来源：2：设备 device,3：中心 center
     */
    private String recordSource;

    /**
     * 开始时间 格式:"2020-11-12 11:10:11"
     */
    private String beginTime;

    /**
     * 结束时间,格式:"2020-11-12 23:10:11"
     */
    private String endTime;
}

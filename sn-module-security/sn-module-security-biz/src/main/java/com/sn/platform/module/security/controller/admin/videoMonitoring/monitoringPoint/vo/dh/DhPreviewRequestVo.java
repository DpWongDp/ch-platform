package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.dh;

import lombok.Builder;
import lombok.Data;

/**
 *  大华平台 回放录像接口的请求vo
 * @author ZHH
 * @date 2023/8/24
 */

@Builder
@Data
public class DhPreviewRequestVo {

    /**
     * 视频通道编码
     */
    private String channelId;
    /**
     * 视频类型：1=视频
     */
    private String dataType;
    /**
     * 码流类型：1=主码流，2=辅码流，3=辅码流2
     */
    private String streamType;
    /**
     * 视频流类型 "hls" ,在获取hls流时传参使用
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
    private String startTime;

    /**
     * 结束时间,格式:"2020-11-12 23:10:11"
     */
    private String endTime;

    /**
     * 录像文件信息
     */
    private String fileName;

    /**
     * SS服务ID
     */
    private String ssId;

    /**
     * 磁盘id
     */
    private String diskId;

    /**
     * 码流处理
     */
    private String streamId;

}

package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo;

import lombok.Data;
/**
 * 实时视频流请求参数vo
 * @author ZHH
 * @date 2023/8/23
 */

@Data
public class PreviewRequestVo {

    /**
     * 摄像头编码(平台设备编码)
     */
    private String deviceCode;

    /**
     * 码流类型:
     * 海康: 0主码流 1子码流 2第三码流
     *
     * 大华: 1主码流 2辅码流 3辅码流2
     */
    private String streamType;

    /**
     * 视频流类型 "hls" 或 "rtsp"
     */
    private String protocolType;

    /**
     * 	传输协议（传输层协议），0:UDP
     * 1:TCP
     * 默认是TCP
     */
    private Integer transmode;

    /**
     * 标识扩展内容，格式：key=value，
     * 调用方根据其播放控件支持的解码格式选择相应的封装类型；
     * 多个扩展时，以“&”隔开；
     */
    private String expand;

    /**
     * 输出码流转封装格式：
     * “ps”: PS封装格式
     * “rtp”:RTP封装协议。当protocol=rtsp时生效，且不传值时默认为RTP封装协议
     */
    private String streamform;

    /**
     * dh
     * 视频通道编码
     */
    private String channelId;

    /**
     * dh
     * 视频类型：1=视频
     */
    private String dataType;

    /**
     * 第三方标识
     */
    private String deviceNameEn;
}

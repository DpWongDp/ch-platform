package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  protocol type
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum HkProtocolTypeEnum {

    /**
     * 取流协议（应用层协议），
     * “hik”:HIK私有协议，使用视频SDK进行播放时，传入此类型；
     * “rtsp”:RTSP协议；
     * “rtmp”:RTMP协议（RTMP协议只支持海康SDK协议、EHOME协议、ONVIF协议接入的设备；只支持H264视频编码和AAC音频编码）；
     * “hls”:HLS协议（HLS协议只支持海康SDK协议、EHOME协议、ONVIF协议接入的设备；只支持H264视频编码和AAC音频编码）；
     * “ws”:Websocket协议（一般用于H5视频播放器取流播放）。
     * 参数不填，默认为HIK协议
     */

    HLS("hls"),

    RTSP("rtsp"),

    HLK("HLK"),

    WS("ws"),

    RTMP("rtmp")

    ;

    private final String code;


}

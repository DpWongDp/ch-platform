package com.sn.platform.module.assets.api.driver.hik.entranceguard;

import java.io.Serializable;

/**
 * 事件消息
 */
@lombok.Data
public class Event implements Serializable {

    private static final long serialVersionUID = -7155690956343853911L;

    //事件详情
    private Data data;

    //事件的唯一id
    private String eventId;

    //事件类型码
    private Integer eventType;

    //事件产生时间 采用ISO8601时间格式
    private String happenTime;

    //门禁点唯一接入编码 与doorIndexCode同义
    private String srcIndex;

    //设备名称
    private String srcName;

    //资源indexcode
    private String srcParentIndex;

    //资源类型
    private String srcType;

    //事件状态 0-瞬时 1-开始 2-停止 3-事件脉冲 4-事件联动结果更新 5-异步图片上传
    private Integer status;

    //脉冲超时时间 单位：秒，瞬时事件此字段填0
    private Integer timeout;
}

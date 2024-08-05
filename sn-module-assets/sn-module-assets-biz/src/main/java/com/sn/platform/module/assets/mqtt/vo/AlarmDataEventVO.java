package com.sn.platform.module.assets.mqtt.vo;

import lombok.Data;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class AlarmDataEventVO {

    /**
     * 事件编号
     */
    private long eventId;
    /**
     * 产品编号
     */
    private String typeCode;
    /**
     * 第三方标识
     */
    private String deviceCode;
    /**
     * 业务类型
     */
    private String type;
    /**
     * 业务数据
     */
    private String data;

}

package com.sn.platform.module.security.mq.consumer.parking.bo;

import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场信息上报通用BO
 * @date 2024/11/12
 */
@Data
public class ParkingMessageBO {

    /**
     * 停车场上报类型(详见：MessageTypeEnum)
     */
    private String type;

    /**
     * 上报数据对象
     */
    private Object data;

}

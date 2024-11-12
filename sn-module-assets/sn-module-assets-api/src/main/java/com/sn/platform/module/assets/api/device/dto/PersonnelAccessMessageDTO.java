package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行mq(assets->security)消息对象
 * @date 2024/11/7
 */
@Data
public class PersonnelAccessMessageDTO {

    /**
     * 消息id
     */
    private String messageId;

    /**
     * 消息类型
     */
    private String messageType;

    /**
     * 消息内容(json字符串)
     */
    private String content;

    /**
     * 时间戳(上报时间)
     */
    private Long timestamp;

}

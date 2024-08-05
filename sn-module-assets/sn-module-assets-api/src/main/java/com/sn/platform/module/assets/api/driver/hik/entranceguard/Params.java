package com.sn.platform.module.assets.api.driver.hik.entranceguard;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 通知方法参数
 */
@Data
public class Params implements Serializable {

    private static final long serialVersionUID = -2191064917544994773L;

    //事件分类 门禁事件默认为”event_acs”
    private String ability;

    //事件列表
    private List<Event> events;

    //事件发送时间
    private String sendTime;
}

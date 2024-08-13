package com.sn.platform.module.assets.api.driver.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class BizDataChangeEvent extends ApplicationEvent {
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

    public BizDataChangeEvent(Object source) {
        super(source);
    }

    public static BizDataChangeEvent of(Object object) {
        return new BizDataChangeEvent(object);
    }
}
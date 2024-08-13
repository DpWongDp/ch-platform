package com.sn.platform.module.assets.api.driver.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

/**
 * 报警事件
 * @Author ZhangHH
 * @Date 2023/2/28
 */
@Getter
@Setter
public class AlarmDataEvent  extends ApplicationEvent {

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

    public AlarmDataEvent(Object source) {
        super(source);
    }

    public static AlarmDataEvent of(Object object) {
        return new AlarmDataEvent(object);
    }
}

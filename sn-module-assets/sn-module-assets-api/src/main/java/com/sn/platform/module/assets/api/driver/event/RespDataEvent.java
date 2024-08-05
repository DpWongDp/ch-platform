package com.sn.platform.module.assets.api.driver.event;

import lombok.Builder;
import lombok.Data;

/**
 * <h1>驱动响应数据事件</h1>
 * @author laona
 * @since 2023/3/28
 */
@Data
@Builder
public class RespDataEvent {
    
    private String deviceCode;
    private String data;
    
    /**
     * <h2>创建默认实例，数据为空</h2>
     * @return {@linkplain RespDataEvent respDataEvent} 响应数据事件
     */
    public static RespDataEvent createDefaultRespDataEvent() {
        return RespDataEvent.builder().build();
    }
}

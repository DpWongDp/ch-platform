package com.sn.platform.module.assets.api.driver.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BizDataChangeDataEvent{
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
package com.sn.platform.module.assets.api.driver.event;

import lombok.Data;

@Data
public class WaterChangeEvent {
    private String deviceCode;
    private String attr;
    private String value;

    public WaterChangeEvent() {
    }

    public WaterChangeEvent(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public WaterChangeEvent(String deviceCode, String attr) {
        this.deviceCode = deviceCode;
        this.attr = attr;
    }
}

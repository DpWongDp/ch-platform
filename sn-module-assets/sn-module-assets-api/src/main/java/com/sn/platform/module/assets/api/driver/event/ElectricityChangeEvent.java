package com.sn.platform.module.assets.api.driver.event;

import lombok.Data;

@Data
public class ElectricityChangeEvent {
    private String deviceCode;
    private String attr;
    private String value;

    public ElectricityChangeEvent() {
    }

    public ElectricityChangeEvent(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public ElectricityChangeEvent(String deviceCode, String attr) {
        this.deviceCode = deviceCode;
        this.attr = attr;
    }
}

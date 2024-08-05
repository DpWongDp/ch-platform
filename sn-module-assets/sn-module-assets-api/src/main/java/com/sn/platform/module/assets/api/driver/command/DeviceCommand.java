package com.sn.platform.module.assets.api.driver.command;

import java.io.Serializable;
import java.util.Objects;

public abstract class DeviceCommand implements Serializable {
    public String deviceCode;
    public String timestamp;

    public String getDeviceCode() {
        return deviceCode;
    }

    public String getTimestamp() {
        return timestamp;
    }

    protected DeviceCommand(Builder builder){
        this.deviceCode = Objects.requireNonNull(builder.deviceCode,"\"deviceCode\" cannot be null.");
        this.timestamp = builder.timestamp;
    }

    public static class Builder{
        private String deviceCode;
        private String timestamp;

        public Builder deviceCode(String deviceCode){
            this.deviceCode = deviceCode;
            return this;
        }
        public Builder timestamp(String timestamp){
            this.timestamp = timestamp;
            return this;
        }
    }
}

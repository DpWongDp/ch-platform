package com.sn.platform.module.assets.api.driver.command;

import lombok.Getter;

import java.util.Objects;

@Getter
public class DeviceCtrlCommand extends DeviceCommand{

    private String attr;
    private String value;

    protected DeviceCtrlCommand(Builder builder) {
        super(builder);
        this.attr = Objects.requireNonNull(builder.attr,"\"attr\" cannot be null.");
        this.value = Objects.requireNonNull(builder.value,"\"value\" cannot be null.");
    }

    public static Builder newBuilder(){
        return new Builder();
    }

    public static class Builder extends DeviceCommand.Builder{
        /**
         * 设备属性
         */
        private String attr;
        /**
         * 设备属性值
         */
        private String value;

        @Override
        public Builder deviceCode(String deviceCode) {
            super.deviceCode(deviceCode);
            return this;
        }

        /**
         * 设置属性
         * @param attr {@link String}, 设备属性
         * @return {@link Builder}
         */
        public Builder attr(String attr) {
            this.attr = attr;
            return this;
        }

        /**
         * 设置属性值
         * @param value {@link String}, 设备属性值
         * @return {@link Builder}
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        @Override
        public Builder timestamp(String timestamp) {
            super.timestamp(timestamp);
            return this;
        }

        /**
         * 创建设备控制命令
         * @return {@link DeviceCtrlCommand}
         */
        public DeviceCtrlCommand build(){
            return new DeviceCtrlCommand(this);
        }
    }
}

package com.sn.platform.module.assets.api.driver.event;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import lombok.Getter;

import java.util.List;
import java.util.Objects;

@Getter
public class DeviceSendEvent extends DataEvent {

    /**
     * 事件编号
     */
    private long eventId;
    /**
     * 驱动标识
     */
    private String driveIdentify;
    /**
     * 发送设备到驱动的topic
     */
    private String topic;
    /**
     * 设备数据
     */
    private List<DeviceRespDTO> deviceList;

    public static Builder newBuilder() {
        return new Builder();
    }

    protected DeviceSendEvent() {
    }

    protected DeviceSendEvent(Builder builder) {
        this.eventId = builder.eventId;
        this.driveIdentify = Objects.requireNonNull(builder.driveIdentify, "\"driveIdentify\" cannot be null.");
        this.topic = Objects.requireNonNull(builder.topic, "\"topic\" cannot be null.");
        this.deviceList = builder.deviceList;
    }

    public static class Builder extends DataEvent.Builder {
        /**
         * 事件编号
         */
        protected long eventId;
        protected String driveIdentify;
        protected String topic;
        protected List<DeviceRespDTO> deviceList;

        /**
         * 设置编号
         *
         * @param eventId {@link long}
         * @return {@link Builder}
         */
        public Builder eventId(long eventId) {
            this.eventId = eventId;
            return this;
        }

        /**
         * 设置驱动标识符
         *
         * @param driveIdentify {@link String}
         * @return {@link Builder}
         */
        public Builder driveIdentify(String driveIdentify) {
            this.driveIdentify = driveIdentify;
            return this;
        }

        /**
         * 设置驱动topic
         *
         * @param topic {@link String}
         * @return {@link Builder}
         */
        public Builder topic(String topic) {
            this.topic = topic;
            return this;
        }

        /**
         * 设置驱动设备
         *
         * @param deviceList {@link String}
         * @return {@link Builder}
         */
        public Builder deviceList(List<DeviceRespDTO> deviceList) {
            this.deviceList = deviceList;
            return this;
        }

        /**
         * 构建事件
         *
         * @return {@link DeviceSendEvent},属性变更事件
         */
        public DeviceSendEvent build() {
            return new DeviceSendEvent(this);
        }
    }
}

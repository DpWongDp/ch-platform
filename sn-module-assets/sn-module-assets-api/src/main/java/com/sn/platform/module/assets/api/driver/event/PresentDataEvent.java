package com.sn.platform.module.assets.api.driver.event;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.Objects;

@Data
public class PresentDataEvent extends DataEvent{
    /**
     * 事件编号
     */
    private long eventId;
    /**
     * 驱动标识
     */
    private String driveIdentify;
    /**
     * 数据类型，对应枚举EnergyTypeConstants
     */
    private String typeCode;
    /**
     * 第三方标识（因为大部分是设备code取这个名字）
     */
    @JSONField(name = "deviceId")
    private String deviceCode;
    /**
     * 数据
     */
    @JSONField(name = "properties")
    private String data;

    public static Builder newBuilder() {
        return new Builder();
    }
    protected PresentDataEvent(){

    }
    protected PresentDataEvent(Builder builder) {
        this.eventId = builder.eventId;
        this.driveIdentify = Objects.requireNonNull(builder.driveIdentify, "\"driveIdentify\" cannot be null.");
        this.typeCode = builder.typeCode;
        this.deviceCode = builder.deviceCode;
        this.data = builder.data;
    }

    public static class Builder extends DataEvent.Builder{
        /**
         * 事件编号
         */
        protected long eventId;
        protected String driveIdentify;
        protected String typeCode;
        protected String deviceCode;
        protected String data;
        /**
         * 设置编号
         * @param eventId {@link long}
         * @return {@link Builder}
         */
        public Builder eventId(long eventId) {
            this.eventId = eventId;
            return this;
        }
        /**
         * 设置驱动标识符
         * @param driveIdentify {@link String}
         * @return {@link Builder}
         */
        public Builder driveIdentify(String driveIdentify) {
            this.driveIdentify = driveIdentify;
            return this;
        }

        public Builder typeCode(String typeCode) {
            this.typeCode = typeCode;
            return this;
        }
        public Builder deviceCode(String deviceCode) {
            this.deviceCode = deviceCode;
            return this;
        }

        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * 构建事件
         * @return {@link PresentDataEvent},属性变更事件
         */
        public PresentDataEvent build() {
            return new PresentDataEvent(this);
        }
    }
}

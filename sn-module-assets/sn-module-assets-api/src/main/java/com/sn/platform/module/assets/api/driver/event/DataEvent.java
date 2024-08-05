package com.sn.platform.module.assets.api.driver.event;

public abstract class DataEvent {
    /**
     * 事件编号
     */
    private long eventId;

    public long getEventId() {
        return eventId;
    }

    public abstract static class Builder {
        /**
         * 事件编号
         */
        protected long eventId;

        /**
         * 设置编号
         * @param eventId {@link long}
         * @return {@link Builder}
         */
        public Builder eventId(long eventId) {
            this.eventId = eventId;
            return this;
        }
    }
}

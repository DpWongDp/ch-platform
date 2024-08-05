package com.sn.platform.module.security.enums.security;

public enum HKEventCode {
    VISITOR_GER("1392513025","访客登记"),
    VISITOR_OUT("1392513026","访客签离")
            ;
   private String Code;
   private String EventType;

    HKEventCode(String Code, String EventType){
        this.Code=Code;
        this.EventType=EventType;
    }

    public String getCode() {
        return Code;
    }

    public String getEventType() {
        return EventType;
    }
}

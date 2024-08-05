package com.sn.platform.module.assets.enums.device;

import lombok.Getter;

@Getter
public enum DeviceAlarmEnum {
     //0待处理 1已经派单 2已处理
    TOHANDLED_STATUS(0,"待处理","orderType"),
    BILL_STATUS(1,"已经派单","orderType"),
    HANDLED_STATUS(2,"已处理","orderType"),
    TRUE_alarm(1,"正常","is_false"),
    FALSE_alarm(2,"误报","is_false"),
    //触发告警类型(1,根据告警规则触发.2.设备自动触发告警)
    ALARM_AUTO_TRIGGER(2,"设备告警","alarm_type"),
    ALARM_FAULT(1,"故障告警","alarm_type");
    /**
     * 处理状态 0待处理 1已经派单 2已处理
     */
    private Integer status;
    private String attr;
    private String type;
    public Integer getStatus() {
        return status;
    }

    public String getAttr(){
        return attr;
    }
    DeviceAlarmEnum(Integer status, String attr,String type){
        this.status=status;
        this.attr=attr;
        this.type=type;
    }
}

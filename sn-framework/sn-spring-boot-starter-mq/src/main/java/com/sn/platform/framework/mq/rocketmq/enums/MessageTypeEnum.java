package com.sn.platform.framework.mq.rocketmq.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * <h1>消息类型枚举类</h1>
 *
 * @since 2023/11/23
 */
@Getter
public enum MessageTypeEnum {

    /**
     * 属性上报消息
     */
    PROPERTIES_MESSAGE(0, "properties_message"),
    /**
     * 电表设备消息
     */
    ELECTRICITY_MESSAGE(1, "electricity_message"),
    /**
     * 水表设备消息
     */
    WATER_MESSAGE( 2, "water_message"),
    /**
     * 气表设备消息
     */
    GAS_MESSAGE(3, "gas_message"),
    /**
     * 业务数据消息
     */
    BUSINESS_MESSAGE(4, "business_message"),
    /**
     * 未知消息
     */
    UNKNOWN_MESSAGE(-1, "unknown"),
    ;
    
    MessageTypeEnum(Integer code, String name) {
        this.name = name;
        this.code = code;
    }
    
    /**
     * 事件名称
     */
    private final String name;
    /**
     * 编码
     */
    private final Integer code;
    
    public static MessageTypeEnum of(Integer code) {
        for (MessageTypeEnum typeEnum : values()) {
            if (Objects.equals(typeEnum.getCode(), code)) {
                return typeEnum;
            }
        }
        return UNKNOWN_MESSAGE;
    }

    /**
     * 获取如果是能源则获取名称
     * @param name 名称
     * @return 能源枚举名称
     */
    public static String getEnergyName(String name) {
        if(MessageTypeEnum.ELECTRICITY_MESSAGE.getName().equals(name) || MessageTypeEnum.WATER_MESSAGE.getName().equals(name)
        || MessageTypeEnum.GAS_MESSAGE.getName().equals(name)) {
            return name;
        }
        return null;
    }
}

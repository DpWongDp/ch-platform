package com.sn.platform.module.assets.enums.device;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * @author ZHH
 * @description  设备物模型  产品物模型
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DeviceWeatherEnum {

    /**
     * 室外温度
     */
    T("T"),
    /**
     * 室外湿度
     */
    H("H"),
    /**
     * 室外PM2.5
     */
    PM25("PM25"),
    /**
     * 室外PM10监测
     */
    PM10("PM10"),
    /**
     * 室外风速监测
     */
    WS("WS"),

    /**
     * 室外风力监测
     */
    WL("WL"),
    /**
     * 室外风向监测
     */
    WD("WD"),
    /**
     * 室外风向度数
     */
    WA("WA"),
    /**
     * 日照时数
     */
    RZ("RZ"),
    /**
     * 室外光照度监测
     */
    GZD("GZD"),
    /**
     * 紫外线指数
     */
    UV("UV"),
    /**
     * 室外阳光辐射监测
     */
    GFS("GFS"),

    /**
     * 累计雨量
     */
    LJRF("LJRF"),
    /**
     * 当前雨量(代表从 0 时到当前时刻!)
     */
    DQRF("DQRF"),
    /**
     * 瞬时雨量
     */
    RF("RF"),
    /**
     * 日雨量(上一日降雨量)
     */
    ZRRF("ZRRF"),
    /**
     * 空气监测器类型
     */
    SWQXZ("SWQXZ");
    private final String value;

    public static DeviceWeatherEnum getSexEnumByCode(String code){
        for(DeviceWeatherEnum sexEnum : DeviceWeatherEnum.values()){
            if(StringUtils.equals(code, sexEnum.getValue())){
                return sexEnum;
            }
        }
        return null;
    }
}

package com.sn.platform.framework.common.enums;


import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 车辆视频通道
 */
public enum VehicleVideoChannelEnum {

    A_GUARD_ENTRANCE("A岗亭入口_视频通道_1", "1001856$1$0$0"),
    C_GUARD_ENTRANCE("C岗亭入口_视频通道_1", "1001415$1$0$0"),
    A_GUARD_EXIT("A岗亭出口_视频通道_1", "1001410$1$0$0"),
    C_GUARD_EXIT("C岗亭出口_视频通道_1", "1001423$1$0$0");

    private final String name;
    private final String value;

    // 名称到枚举的映射
    private static final Map<String, VehicleVideoChannelEnum> NAME_TO_EVENT = new HashMap<>();

    static {
        for (VehicleVideoChannelEnum event : values()) {
            NAME_TO_EVENT.put(event.getName(), event);
        }
    }

    VehicleVideoChannelEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    /**
     * 获取所有室外入口通道编号
     */
    public static List<String> getOutdoorEntranceChannels() {
        return Arrays.stream(values())
                .filter(channel -> channel.getName().contains("入口"))
                .map(VehicleVideoChannelEnum::getValue)
                .collect(Collectors.toList());
    }

    /**
     * 获取所有室外出口通道编号
     */
    public static List<String> getOutdoorExitChannels() {
        return Arrays.stream(values())
                .filter(channel -> channel.getName().contains("出口"))
                .map(VehicleVideoChannelEnum::getValue)
                .collect(Collectors.toList());
    }


    /**
     * 根据通道名称获取枚举
     */
    public static VehicleVideoChannelEnum getByChannelName(String channelName) {
        return Arrays.stream(values())
                .filter(channel -> channel.getName().equals(channelName))
                .findFirst()
                .orElse(null);
    }
}
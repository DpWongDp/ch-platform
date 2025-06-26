package com.sn.platform.framework.common.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public enum ParkingGateConfigEnum {

    // 岗亭道闸配置
    A_ENTRANCE_WEST("A岗亭入口_道闸西门", "1001857$14$0$0", "1001856$1$0$0"),
    A_EXIT_WEST("A岗亭出口_道闸西门", "1001411$14$0$0", "1001410$1$0$0"),
    C_ENTRANCE_EAST("C岗亭入口_道闸东门", "1001416$14$0$0", "1001415$1$0$0"),
    C_EXIT_EAST("C岗亭出口_道闸东门", "1001424$14$0$0", "1001423$1$0$0"),

    // 1-3栋负一层道闸配置
    BUILDING_1_3_B1_ENTRANCE("1-3栋负一层入口_道闸", "1001401$14$0$0", "1001400$1$0$0"),
    BUILDING_1_3_B1_EXIT("1-3栋负一层出口_道闸", "1001404$14$0$0", "1001403$1$0$0"),

    // 1-4栋负一层道闸配置
    BUILDING_1_4_B1_ENTRANCE("1-4栋负一层入口_道闸", "1001373$14$0$0", "1001379$1$0$0"),
    BUILDING_1_4_B1_EXIT("1-4栋负一层出口_道闸", "1001376$14$0$0", "1001378$1$0$0");

    private final String gateLocationName;    // 岗亭道闸名称
    private final String platformDeviceCode;  // 平台设备编码
    private final String videoChannelCode;    // 视频通道编码

    ParkingGateConfigEnum(String gateLocationName, String platformDeviceCode, String videoChannelCode) {
        this.gateLocationName = gateLocationName;
        this.platformDeviceCode = platformDeviceCode;
        this.videoChannelCode = videoChannelCode;
    }

    // 基础查找方法
    public static ParkingGateConfigEnum findByGateLocationName(String gateLocationName) {
        for (ParkingGateConfigEnum config : values()) {
            if (config.gateLocationName.equals(gateLocationName)) {
                return config;
            }
        }
        return null;
    }

    public static ParkingGateConfigEnum findByPlatformDeviceCode(String platformDeviceCode) {
        for (ParkingGateConfigEnum config : values()) {
            if (config.platformDeviceCode.equals(platformDeviceCode)) {
                return config;
            }
        }
        return null;
    }

    public static ParkingGateConfigEnum findByVideoChannelCode(String videoChannelCode) {
        for (ParkingGateConfigEnum config : values()) {
            if (config.videoChannelCode.equals(videoChannelCode)) {
                return config;
            }
        }
        return null;
    }

    // 按类型分类查找
    public static List<ParkingGateConfigEnum> getEntranceGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("入口"))
                .collect(Collectors.toList());
    }

    public static List<ParkingGateConfigEnum> getExitGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("出口"))
                .collect(Collectors.toList());
    }

    // 按位置分类查找
    public static List<ParkingGateConfigEnum> getWestGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("西门"))
                .collect(Collectors.toList());
    }

    public static List<ParkingGateConfigEnum> getEastGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("东门"))
                .collect(Collectors.toList());
    }

    // 按建筑分类查找
    public static List<ParkingGateConfigEnum> getBoothGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("岗亭"))
                .collect(Collectors.toList());
    }

    public static List<ParkingGateConfigEnum> getBuilding13Gates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("1-3栋"))
                .collect(Collectors.toList());
    }

    public static List<ParkingGateConfigEnum> getBuilding14Gates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("1-4栋"))
                .collect(Collectors.toList());
    }

    public static List<ParkingGateConfigEnum> getBasementGates() {
        return Arrays.stream(values())
                .filter(config -> config.gateLocationName.contains("负一层"))
                .collect(Collectors.toList());
    }
}

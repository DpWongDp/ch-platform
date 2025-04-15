package com.sn.platform.module.cockpit.enums;

/**
 * 设备类型转换枚举类。
 * 用于将设备类型的编码（如 HZ-FHM-CB）转换为其对应的名称（如 FHM-CB）。
 */
public enum DeviceTypeEnum {

    HZ_FHM_CB("HZ-FHM-CB", "FHM-CB"),
    HZ_FHM_CK("HZ-FHM-CK", "FHM-CK"),
    HZ_YT("HZ-YT", "HZYT"),
    MJ_MJTD("MJ-MJTD","doorDevices"),
    MJ_RLSB("MJ-RLSB", "doorBarrierGate"),
    TCC_DZ("TCC-DZ","parkingSluice");


    private final String code;
    private final String name;

    /**
     * 构造方法，初始化设备类型的编码和名称。
     *
     * @param code 设备类型的编码
     * @param name 设备类型的名称
     */
    DeviceTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * 获取设备类型的编码。
     *
     * @return 设备类型的编码
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取设备类型的名称。
     *
     * @return 设备类型的名称
     */
    public String getName() {
        return name;
    }

    /**
     * 根据设备类型编码获取设备类型的名称。
     *
     * @param code 设备类型的编码
     * @return 对应的设备类型名称，如果没有找到对应的编码则返回null
     */
    public static String getNameByCode(String code) {
        for (DeviceTypeEnum type : DeviceTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type.getName();
            }
        }
        return code;
    }
}


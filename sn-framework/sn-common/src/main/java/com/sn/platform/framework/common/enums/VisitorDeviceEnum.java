package com.sn.platform.framework.common.enums;

public enum VisitorDeviceEnum {

    WEST_EXIT_1("西岗亭A（出1）", "9554524a295241be817c52cd628b700b"),
    WEST_ENTRANCE_2("西岗亭A(进2)", "f041457f4c484645b40706e00abbc665"),
    WEST_EXIT_3("西岗亭A(出3)", "6fe2580010d4480caa47f0e5ffc9be4a"),
    WEST_ENTRANCE_1("西岗亭A(进1)", "c89d08d9ad414004a769b69f5c832feb"),
    WEST_ENTRANCE_3("西岗亭A(进3)", "e77e62070aa64a1d8aa51524ded0f5f0"),
    WEST_EXIT_2("西岗亭A(出2)", "5368907e396b4ba7983815c58cad6a38"),
    EAST_ENTRANCE_2("东岗亭C(进2)", "536eda52372645ed9088acbc2f70e65d"),
    EAST_EXIT_1("东岗亭C（出1）", "67facb68fe264d86a3ac6e7c7a839317"),
    EAST_EXIT_2("东岗亭C（出2）", "461b32eeb7224692a8ba4394f9bfb13c"),
    EAST_ENTRANCE_1("东岗亭C(进1)", "25be9a9b60f8430ba7709b21dd00cb8c");

    // 设备显示名称
    private final String displayName;

    // 设备ID
    private final String deviceId;

    VisitorDeviceEnum(String displayName, String deviceId) {
        this.displayName = displayName;
        this.deviceId = deviceId;
    }

    // 获取设备ID
    public String getDeviceId() {
        return deviceId;
    }

    // 获取显示名称
    public String getDisplayName() {
        return displayName;
    }

    // 根据设备ID查找枚举
    public static VisitorDeviceEnum getByDeviceId(String deviceId) {
        for (VisitorDeviceEnum item : values()) {
            if (item.deviceId.equals(deviceId)) {
                return item;
            }
        }
        return null;
    }

    // 根据显示名称查找枚举
    public static VisitorDeviceEnum getByDisplayName(String displayName) {
        for (VisitorDeviceEnum item : values()) {
            if (item.displayName.equals(displayName)) {
                return item;
            }
        }
        return null;
    }

    // 检查是否有效设备ID
    public static boolean isValidDeviceId(String deviceId) {
        return getByDeviceId(deviceId) != null;
    }

    @Override
    public String toString() {
        return displayName + ":" + deviceId;
    }
}

package com.sn.platform.module.cockpit.enums;

/**
 * 从化项目租户枚举
 * @author LLD
 * @date 2024/12/31
 */
public enum ChPlatformTenantEnum {

    /**
     * 洞库
     */
    D("D",1862435540252979201L),
    /**
     * 房建
     */
    F("F",1862435255707201537L);

    private final String code;
    private final Long tenantId;

    ChPlatformTenantEnum(String code, Long tenantId) {
        this.code = code;
        this.tenantId = tenantId;
    }

    /**
     * 根据code获取租户Id
     * @param code F D
     * @return 租户id
     */
    public static Long findByCode(String code) {
        ChPlatformTenantEnum[] values = ChPlatformTenantEnum.values();
        for (ChPlatformTenantEnum value : values) {
            if (value.code.equals(code)) {
                return value.tenantId;
            }
        }
        return null;
    }

    /**
     * 获取租户ID
     * @return 租户ID
     */
    public Long getTenantId() {
        return this.tenantId;
    }

    /**
     * 获取编码
     * @return 编码
     */
    public String getCode() {
        return this.code;
    }
}

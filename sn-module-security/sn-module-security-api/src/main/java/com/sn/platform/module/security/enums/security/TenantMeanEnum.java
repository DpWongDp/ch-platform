package com.sn.platform.module.security.enums.security;

import lombok.Getter;

@Getter
public enum TenantMeanEnum {

    D("1862435540252979201", "洞库"),
    F("1862435255707201537", "房建");

    private final String tenantId;

    private final String tenantName;

    TenantMeanEnum(String tenantId, String tenantName) {
        this.tenantId = tenantId;
        this.tenantName = tenantName;
    }

    public static String getTenantIdByCode(String code) {
        for (TenantMeanEnum tenantMeanEnum : TenantMeanEnum.values()) {
            if (tenantMeanEnum.name().equals(code)) {
                return tenantMeanEnum.getTenantId();
            }
        }
        return code;
    }

    public static String getTenantNameByTenantId(String tenantId) {
        for (TenantMeanEnum tenantMeanEnum : TenantMeanEnum.values()) {
            if (tenantMeanEnum.getTenantId().equals(tenantId)) {
                return tenantMeanEnum.getTenantName();
            }
        }
        return tenantId;
    }
}


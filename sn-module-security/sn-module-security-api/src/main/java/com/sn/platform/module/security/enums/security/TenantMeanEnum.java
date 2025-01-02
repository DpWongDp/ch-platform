package com.sn.platform.module.security.enums.security;

import lombok.Getter;

@Getter
public enum TenantMeanEnum {

    D("1862435540252979201"),
    F("1862435255707201537");

    private final String tenantId;

    TenantMeanEnum(String tenantId) {
        this.tenantId = tenantId;
    }

    public static String getTenantIdByCode(String code) {
        for (TenantMeanEnum tenantMeanEnum : TenantMeanEnum.values()) {
            if (tenantMeanEnum.name().equals(code)) {
                return tenantMeanEnum.getTenantId();
            }
        }
        return null;
    }
}


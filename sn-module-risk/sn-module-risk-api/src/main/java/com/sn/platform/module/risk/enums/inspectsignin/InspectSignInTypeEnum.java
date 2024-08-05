package com.sn.platform.module.risk.enums.inspectsignin;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>人员签到类型</h1>
 * 0未报到,1已签到,2请假
 * @author laona
 * @since 2024/1/19
 */
@Getter
@AllArgsConstructor
public enum InspectSignInTypeEnum {
    
    /**
     * 未报到
     */
    unregistered,
    /**
     * 已签到
     */
    checked,
    /**
     * 请假
     */
    vacate;
    
    
    @Override
    public String toString() {
        return name();
    }
}

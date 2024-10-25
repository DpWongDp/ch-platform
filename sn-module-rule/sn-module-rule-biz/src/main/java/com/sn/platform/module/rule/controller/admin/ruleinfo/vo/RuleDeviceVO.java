package com.sn.platform.module.rule.controller.admin.ruleinfo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>规则设备 VO</h1>
 * @author laona
 * @since 2024-10-08
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RuleDeviceVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -9068032791610509817L;
    /**
     * 设备ID
     */
    private Long id;
    /**
     * 设备编码
     */
    private String code;
    /**
     * 设备名称
     */
    private String name;
}

package com.sn.platform.module.rule.dal.domain.scene;

import lombok.Data;

import java.io.Serializable;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class Scene implements Serializable {

    private String id;
    /**
     * 场景名称
     */
    private String name;
    /**
     * 场景类型(device,timer,manual)
     */
    private String type;
    /**
     * 场景类型名称
     */
    private String typeName;
    /**
     * 产品ID
     */
    private String productId;
    /**
     * 备注信息
     */
    private String remarks;
    /**
     * 是否启用
     */
    private Integer enabled;
    /**
     * 租户ID
     */
    private Long tenantId;
}

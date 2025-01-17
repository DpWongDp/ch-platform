package com.sn.platform.module.rule.controller.admin.sceneaction.bo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class ActionBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -8337364878214254455L;
    /**
     * 主键ID
     */
    private String id;
    /**
     * 场景ID
     */
    private String sceneId;
    /**
     * 触发器ID
     */
    private String triggerId;
    /**
     * 是否并行执行动作
     */
    private Integer parallel;
    /**
     * 拓展字段
     */
    private String options;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 执行器(json)
     */
    private List<DeviceActionBO> executors;
}

package com.sn.platform.module.rule.controller.admin.scene.bo;

import com.sn.platform.module.rule.controller.admin.sceneaction.bo.ActionBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TriggerBO;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class SceneBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6294856954873228365L;
    /**
     * 主键ID
     */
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
     * 备注信息
     */
    private String remarks;
    /**
     * 是否启用
     */
    private Integer enabled;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 触发器
     */
    private TriggerBO trigger;
    /**
     * 执行动作
     */
    private ActionBO action;
}

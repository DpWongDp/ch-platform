package com.sn.platform.module.rule.dal.dataobject.sceneaction;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 场景执行器 DO
 *
 * @author 超级管理员
 */
@TableName("rule_scene_action")
@KeySequence("rule_scene_action_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneActionDO extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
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
    private String executors;

}
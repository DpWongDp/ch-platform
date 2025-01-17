package com.sn.platform.module.rule.dal.dataobject.sceneaction;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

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
public class SceneActionDO extends BaseDO {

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
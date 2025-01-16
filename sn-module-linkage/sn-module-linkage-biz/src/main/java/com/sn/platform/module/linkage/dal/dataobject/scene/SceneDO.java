package com.sn.platform.module.linkage.dal.dataobject.scene;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 场景联动 DO
 *
 * @author 超级管理员
 */
@TableName("linkage_scene")
@KeySequence("linkage_scene_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警名称
     */
    private String name;
    /**
     * 触发器类型
     */
    private String triggerType;
    /**
     * 触发器
     */
    private String trigger;
    /**
     * 触发条件
     */
    private String terms;
    /**
     * 是否并行执行动作
     */
    private Integer parallel;
    /**
     * 执行动作
     */
    private String actions;
    /**
     * 动作分支
     */
    private String branches;
    /**
     * 状态
     */
    private String state;
    /**
     * 扩展配置
     */
    private String options;
    /**
     * 说明
     */
    private String remarks;
    /**
     * 启动时间
     */
    private LocalDateTime startTime;

}
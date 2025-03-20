package com.sn.platform.module.rule.dal.dataobject.scenetrigger;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 场景触发器 DO
 *
 * @author 超级管理员
 */
@TableName("rule_scene_trigger")
@KeySequence("rule_scene_trigger_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneTriggerDO extends TenantBaseDO {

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
     * 类型名称
     */
    private String name;
    /**
     * 设备触发(json,[type]为[device]时不能为空)
     */
    private String device;
    /**
     * 定时器触发(json,[type]为[timer]时不能为空)
     */
    private String timer;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 类型(device,timer,manual)
     */
    private String type;

    /**
     * 产品分类编码
     */
    private String categoryCode;
    /**
     * 产品ID
     */
    private String productId;
    /**
     * 手动触发(json,[type]为[manual时不能为空])
     */
    private String manual;
    /**
     * 防抖配置(n秒内只处理第一次)
     */
    private Long shakeLimit;

}
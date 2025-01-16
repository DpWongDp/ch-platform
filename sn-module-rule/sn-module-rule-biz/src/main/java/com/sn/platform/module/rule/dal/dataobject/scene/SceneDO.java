package com.sn.platform.module.rule.dal.dataobject.scene;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 场景信息 DO
 *
 * @author 超级管理员
 */
@TableName("rule_scene")
@KeySequence("rule_scene_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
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

}
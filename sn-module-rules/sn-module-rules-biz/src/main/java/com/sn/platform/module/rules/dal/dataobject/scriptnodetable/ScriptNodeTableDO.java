package com.sn.platform.module.rules.dal.dataobject.scriptnodetable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 规则引擎脚本节点 DO
 *
 * @author 超级管理员
 */
@TableName("rules_script_node_table")
@KeySequence("rules_script_node_table_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScriptNodeTableDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 应用名称
     */
    private String applicationName;
    /**
     * 脚本节点ID
     */
    private String scriptNodeId;
    /**
     * 脚本节点名称
     */
    private String scriptNodeName;
    /**
     * 脚本节点类型
     */
    private String scriptNodeType;
    /**
     * 脚本节点数据
     */
    private String scriptNodeData;
    /**
     * 脚本语言
     */
    private String scriptLanguage;

}

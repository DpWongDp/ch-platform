package com.sn.platform.module.rules.dal.dataobject.eltable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 规格引擎EL表达式 DO
 *
 * @author 超级管理员
 */
@TableName("rules_el_table")
@KeySequence("rules_el_table_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElTableDO {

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
     * 链路名称
     */
    private String chainName;
    /**
     * EL表达式
     */
    private String elData;

}

package com.sn.platform.module.energy.dal.dataobject.subitemlevel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 分项层级配置 DO
 *
 * @author 超级管理员
 */
@TableName("energy_subitem_level")
@KeySequence("energy_subitem_level_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubitemLevelDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 分项名称
     */
    private String name;
    /**
     * 分项编号
     */
    private String code;
    /**
     * 父级ID
     */
    private Long parentId;
    /**
     * 父级名称
     */
    private String parentName;
    /**
     * 父级编号
     */
    private String parentCode;
    /**
     * 描述(200字)
     */
    private String remarks;
    /**
     * 租户ID
     */
    private String tenantId;

}

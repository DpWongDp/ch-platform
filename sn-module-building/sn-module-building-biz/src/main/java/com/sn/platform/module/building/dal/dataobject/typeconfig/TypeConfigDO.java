package com.sn.platform.module.building.dal.dataobject.typeconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 资产类型信息管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_type_config")
@KeySequence("building_type_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TypeConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 类型code
     */
    private String typeCode;
    /**
     * 类型名称
     */
    private String typeName;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 父名称
     */
    private String parentName;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 启用状态
     */
    private Integer status;

}
package com.sn.platform.module.energy.dal.dataobject.location;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 能源区域维度 DO
 *
 * @author 超级管理员
 */
@TableName("energy_location")
@KeySequence("energy_location_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 区域名称
     */
    private String name;
    /**
     * 排序号
     */
    private Long sort;
    /**
     * 父id
     */
    private String parentId;

}
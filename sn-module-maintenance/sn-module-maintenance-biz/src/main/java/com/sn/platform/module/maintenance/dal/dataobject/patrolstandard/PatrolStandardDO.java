package com.sn.platform.module.maintenance.dal.dataobject.patrolstandard;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import lombok.*;

import java.util.List;

/**
 * 巡检标准配置 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_patrol_standard")
@KeySequence("maintenance_patrol_standard_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatrolStandardDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 标准编号
     */
    private String templateCode;
    /**
     * 标准名称
     */
    private String templateName;
    /**
     * 适用设备类型
     */
    private Long deviceTypeId;
    /**
     * 适用设备类型名字
     */
    @TableField(exist = false)
    private Long deviceTypeName;
    /**
     * 备注
     */
    private String remark;
    @TableField(exist = false)
    private List<PatrolStandardItemsDO> patrolStandardItemsDOList;

}

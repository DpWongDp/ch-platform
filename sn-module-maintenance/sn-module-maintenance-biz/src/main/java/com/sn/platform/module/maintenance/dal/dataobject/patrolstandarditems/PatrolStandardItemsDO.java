package com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 维保标准关联项目表(保养,巡检) DO
 *
 * @author 广西文船
 */
@TableName("maintenance_patrol_standard_items")
@KeySequence("maintenance_patrol_standard_items_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatrolStandardItemsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 巡检项目标题
     */
    private String emergencyProjectName;
    /**
     * 巡检标准id
     */
    private Long templateId;
    /**
     * 答案C
     */
    private String column3;
    /**
     * 答案D
     */
    private String column4;
    /**
     * 答案E
     */
    private String column5;
    /**
     * 答案A
     */
    private String column1;
    /**
     * 答案B
     */
    private String column2;

}

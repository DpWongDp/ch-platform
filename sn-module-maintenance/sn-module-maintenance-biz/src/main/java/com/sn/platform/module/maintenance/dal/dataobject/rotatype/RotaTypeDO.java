package com.sn.platform.module.maintenance.dal.dataobject.rotatype;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.sql.Time;

/**
 * 班次类型管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_rota_type")
@KeySequence("maintenance_rota_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RotaTypeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 班次名字
     */
    private String name;
    /**
     * 开始时间
     */
    private Time startTime;
    /**
     * 结束时间
     */
    private Time endTime;
    /**
     * 是否启用(0:不启用,1:启用)
     */
    private Byte isEnable;

}

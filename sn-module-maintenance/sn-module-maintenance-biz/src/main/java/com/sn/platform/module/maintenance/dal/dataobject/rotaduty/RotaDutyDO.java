package com.sn.platform.module.maintenance.dal.dataobject.rotaduty;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.util.Date;

/**
 * 值班管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_rota_duty")
@KeySequence("maintenance_rota_duty_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RotaDutyDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 值班人员id
     */
    private Long dutyUser;
    /**
     * 值班类型id
     */
    private String typeId;
    /**
     * 创建时间
     */
    private Date dutyTime;
    /**
     * 值班人员号码
     */
    @TableField(exist = false)
    private String dutyUserNumber;
    /**
     * 值班人员名字
     */
    @TableField(exist = false)
    private String dutyUserName;
    /**
     * 值班人员岗位
     */
    @TableField(exist = false)
    private String dutyUserDepartment;
}

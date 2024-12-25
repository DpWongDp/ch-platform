package com.sn.platform.module.building.dal.dataobject.checkplandevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 盘点计划设备 DO
 *
 * @author 顺德农商行
 */
@TableName("property_check_plan_device")
@KeySequence("property_check_plan_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckPlanDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 计划编号
     */
    private Long planId;
    /**
     * 巡更资产id
     */
    private String propertyId;
    /**
     * 备注
     */
    private String remarks;

}
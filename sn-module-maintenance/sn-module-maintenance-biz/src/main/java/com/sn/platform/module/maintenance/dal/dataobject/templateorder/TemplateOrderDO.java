package com.sn.platform.module.maintenance.dal.dataobject.templateorder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import lombok.*;

import java.util.Date;
import java.util.List;

/**
 * 工单记录管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template_order")
@KeySequence("maintenance_template_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplateOrderDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 计划id
     */
    private Long planId;
    /**
     * 工单编号
     */
    private String orderCode;
    /**
     * 名称
     */
    private String name;
    /**
     * 保养开始时间
     */
    private Date completeStartTime;
    /**
     * 有限时间期限
     */
    private Date periodEndTime;
    /**
     * 巡检完整结束时间
     */
    private Date completeEndTime;
    /**
     * 当前处理人id
     */
    private Long userId;
    /**
     * 状态 工单状态系统参数maintenanceOrderStatus
     */
    private Integer status;
    /**
     * bpm流程编号
     */
    private String instanceId;
    /**
     * 设备总数
     */
    @TableField(exist = false)
    private Integer totalDeviceSize;

    /**
     * 已检验设备数
     */
    @TableField(exist = false)
    private Integer checkedDeviceSize;

    /**
     * 未检验设备数
     */
    @TableField(exist = false)
    private Integer ontCheckedDeviceSize;
    /**
     * 所关联的设备
     */
    @TableField(exist = false)
    private List<TemplateOrderDeviceDO> templateDeviceList;
    @TableField(exist = false)
    private String userName;
    /**
     * 状态 系统参数maintenanceOrderStatus 中文名
     */
    @TableField(exist = false)
    private String statusName;

    /**
     * 租户id
     */
    private String tenantId;

}

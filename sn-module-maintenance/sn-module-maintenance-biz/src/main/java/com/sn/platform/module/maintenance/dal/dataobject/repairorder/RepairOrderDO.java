package com.sn.platform.module.maintenance.dal.dataobject.repairorder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 报修工单管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_repair_order")
@KeySequence("maintenance_repair_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairOrderDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 工单单号
     */
    private String caseNo;
    /**
     * 报修类型
     */
    private Integer repairType;
    /**
     * 报修人员
     */
    private Long repairUserId;
    /**
     * 报修时间
     */
    private LocalDateTime repairTime;
    /**
     * 报修人电话
     */
    private String repairUserPhone;
    /**
     * 报修设备id
     */
    private Long repairDeviceId;
    /**
     * 故障详情描述
     */
    private String repairTitle;
    /**
     * 工单状态：0.待受理 1.已受理 2.已派单 3.已接单 4.维修中 5.已修复 6.结单 7.撤销
     */
    private String orderStatus;
    /**
     * 故障照片
     */
    private String repairImages;
    /**
     * 工单来源: 1 电话客服  2 日常巡检  3 移动APP
     */
    private String orderSource;
    /**
     * 维修人员
     */
    private String repairPersonnel;
    /**
     * 维修完成时间
     */
    private LocalDateTime finishedTime;
    /**
     * 维修完的照片
     */
    private String finishedImages;
    /**
     * 维修完成的描述
     */
    private String finishedRemarks;
    /**
     * 故障详细位置
     */
    private String address;
    /**
     * 故障所在区域
     */
    private String deviceLocationId;
    /**
     * 返修原因
     */
    private String reworkingReason;
    /**
     * 设备ID
     */
    private String deviceId;
    /**
     * bpm工单编号
     */
    private String instanceId;
    /**
     * 报修类型名字
     */
    @TableField(exist = false)
    private String repairTypeName;
    /**
     * 报修人员名字
     */
    @TableField(exist = false)
    private String repairUserName;
    /**
     * 工单状态
     */
    @TableField(exist = false)
    private String orderStatusName;
}

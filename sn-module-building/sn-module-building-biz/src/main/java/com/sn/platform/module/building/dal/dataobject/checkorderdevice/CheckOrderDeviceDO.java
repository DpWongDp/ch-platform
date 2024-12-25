package com.sn.platform.module.building.dal.dataobject.checkorderdevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 资产盘点设备 DO
 *
 * @author 顺德农商行
 */
@TableName("property_check_order_device")
@KeySequence("property_check_order_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckOrderDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 计划编号
     */
    private Long orderId;
    /**
     * 巡更资产id
     */
    private String propertyId;
    /**
     * 开始执行时间
     */
    private LocalDateTime startTime;
    /**
     * 结束执行时间
     */
    private LocalDateTime endTime;
    /**
     * 状态(0:待盘,1:已盘,2:盘赢,3:盘亏)
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 盘点任务
     */
    @TableField(exist = false)
    private CheckOrderDO checkOrderDO;
    /**
     * 资产信息
     */
    @TableField(exist = false)
    private AccountDO accountDO;
    /**
     * 状态(是否盘点 0:否,1:是)
     */
    @TableField(exist = false)
    private Integer checkStatus;
}
package com.sn.platform.module.event.dal.dataobject.centerorder;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 事件中心 DO
 *
 * @author ZHH
 */
@TableName("event_center_order")
@KeySequence("event_center_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CenterOrderDO extends BaseDO {

    /**
     * 事件id
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 事件产生时间
     */
    private LocalDateTime eventTime;
    /**
     * 事件类型(详见字典event_type)
     */
    private Integer eventType;
    /**
     * 事件编码
     */
    private String eventCode;
    /**
     * 处理状态 0待处理 1处理中 2已处理
     */
    private Integer status;
    /**
     * 发起人id
     */
    private String originId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 发起人部门id
     */
    private String originDeptId;

    /**
     * 发起人名称
     */
    private String originName;

    /**
     * 发起人部门名称
     */
    private String originDeptName;

    /**
     * 业务的唯一标识
     */
    private String businessKey;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件级别
     */
    private Integer eventLevel;
    /**
     * 扩展字段
     */
    private String extended;

}

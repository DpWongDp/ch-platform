package com.sn.platform.module.event.dal.dataobject.eventtohik;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 事件类型-海康事件编码映射 DO
 *
 * @author ZHH
 */
@TableName("event_to_hik")
@KeySequence("event_to_hik_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventToHikDO extends BaseDO {

    /**
     * 事件编码id
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 平台编码
     */
    private String code;
    /**
     * 海康编码
     */
    private String hikCode;
    /**
     * 描述
     */
    private String description;
    /**
     * 装换类型
     */
    private Integer changeType;
    /**
     * 细化告警类别
     */
    private Integer alarmType;
    /**
     * 宏观告警类型
     */
    private Integer orderType;
    /**
     * 处理状态 0停用 1启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 是否接收（0否 1是）
     */
    private Integer isReceive;

}

package com.sn.platform.module.building.dal.dataobject.checkeventalarm;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 盘点告警信息管理 DO
 *
 * @author 管理员
 */
@TableName("building_check_event_alarm")
@KeySequence("building_check_event_alarm_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckEventAlarmDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 任务编号
     */
    private String orderCode;
    /**
     * 告警编号
     */
    private String alarmCode;
    /**
     * 任务名称
     */
    private String orderName;
    /**
     * 告警时间
     */
    private LocalDateTime alarmTime;
    /**
     * 盘点时间
     */
    private LocalDateTime keepWatchTime;
    /**
     * 告警内容
     */
    private String alarmContent;
    /**
     * 告警工单状态
     */
    private Integer status;
    /**
     * 资产编号
     */
    private String assetNumber;
    /**
     * 资产名称
     */
    private String assetName;
    /**
     * 处理人
     */
    private String handleUser;
    /**
     * 处理人名字
     */
    @TableField(exist = false)
    private String handleUserName;
    /**
     * 处理人电话
     */
    private String handlePhone;
    /**
     * 处理图片URL
     */
    private String handleUrl;
    /**
     * 说明
     */
    private String handleRemarks;
    /**
     * 盘点人
     */
    @TableField(exist = false)
    private String checkUserName;
    /**
     * 工单状态
     */
    @TableField(exist = false)
    private String statusName;
}
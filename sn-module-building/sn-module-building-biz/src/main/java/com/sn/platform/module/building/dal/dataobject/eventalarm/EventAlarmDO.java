package com.sn.platform.module.building.dal.dataobject.eventalarm;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产类型信息管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_event_alarm")
@KeySequence("building_event_alarm_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventAlarmDO extends BaseDO {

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
     * 任务名称
     */
    private String orderName;
    /**
     * 告警编号
     */
    private String alarmCode;
    /**
     * 告警类型
     */
    private Integer alarmType;
    /**
     * 告警时间
     */
    private LocalDateTime alarmTime;
    /**
     * 告警等级
     */
    private Integer alarmLevel;
    /**
     * 巡更时间
     */
    private LocalDateTime keepWatchTime;
    /**
     * 抓拍时间
     */
    private LocalDateTime snapTime;
    /**
     * 汇报时间
     */
    private LocalDateTime reportTime;
    /**
     * 汇报人
     */
    private String reportUser;
    /**
     * 汇报人名字
     */
    @TableField(exist = false)
    private String reportUserName;
    /**
     * 告警内容
     */
    private String alarmContent;
    /**
     * 抓拍图片
     */
    private String snapPicture;
    /**
     * 告警工单状态
     */
    private String status;
    /**
     * 资产id
     */
    private Long assetId;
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

    @TableField(exist = false)
    private List<DeviceRespDTO> list;
}
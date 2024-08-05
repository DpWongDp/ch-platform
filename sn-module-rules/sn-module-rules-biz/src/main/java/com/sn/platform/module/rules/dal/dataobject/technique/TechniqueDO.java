package com.sn.platform.module.rules.dal.dataobject.technique;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 生产工艺 DO
 *
 * @author 超级管理员
 */
@TableName("rules_technique")
@KeySequence("rules_technique_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TechniqueDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 工程编号
     */
    private String code;
    /**
     * 工程名称
     */
    private String name;
    /**
     * 工程种类
     */
    private String projectCategoryCode;
    /**
     * 经营订单编号
     */
    private String orderCode;
    /**
     * 经营订单名称
     */
    private String orderName;
    /**
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 计划名称
     */
    private String planDetailName;
    /**
     * 计划审核状态
     */
    private String approvalStatus;
    /**
     * 计划执行状态
     */
    private String planDetailStatus;
    /**
     * 机位号
     */
    private String seatCode;
    /**
     * 管段号
     */
    private String pipeCode;
    /**
     * 管节号
     */
    private String pipeJointCode;
    /**
     * 关联工序
     */
    private String projectTechnology;
    /**
     * 关联设备名称（多个）
     */
    private String correlationDeviceName;
    /**
     * 计划开始日期
     */
    private LocalDateTime startTime;
    /**
     * 计划完成日期
     */
    private LocalDateTime endTime;
    /**
     * 实际开始日期
     */
    private LocalDateTime respStartTime;
    /**
     * 实际完成日期
     */
    private LocalDateTime respEndTime;
    /**
     * 周期（天）
     */
    private Integer cycle;
    /**
     * 责任人
     */
    private String respUserName;
    /**
     * 责任部门
     */
    private String responsibleDept;
    /**
     * 主物量名称
     */
    private String mainVolumeFlag;
    /**
     * 关联设备id（多个）
     */
    private String correlationDeviceId;

}

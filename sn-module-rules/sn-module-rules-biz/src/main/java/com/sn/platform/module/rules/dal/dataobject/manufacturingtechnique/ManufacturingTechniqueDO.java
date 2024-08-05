package com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * MES生产工艺 DO
 *
 * @author 超级管理员
 */
@TableName("rules_manufacturing_technique")
@KeySequence("rules_manufacturing_technique_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManufacturingTechniqueDO {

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
     * 关联设备id（多个）
     */
    private String correlationDeviceId;
    /**
     * 关联设备名称
     */
    private String correlationDeviceName;
    /**
     * 设备属性id
     */
    private String deviceId;
    /**
     * 属性标识符
     */
    private String attributeCode;
    /**
     * 属性名称
     */
    private String attributeName;
    /**
     * 数据类型
     */
    private String deviceDataType;
    /**
     * 单位
     */
    private String unit;
    /**
     * 属性值
     */
    private String attribute;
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
     * 计划物量
     */
    private String volume;
    /**
     * 计划物量单位
     */
    private String volumeUnit;
    /**
     * 计划物量类型
     */
    private String volumeType;
    /**
     * 是否主物量
     */
    private String mainVolumeFlag;
    /**
     * 反馈完成物量
     */
    private String feedbackVolume;
    /**
     * 反馈完成物量单位
     */
    private String feedbackVolumeUnit;
    /**
     * 反馈完成物量类型
     */
    private String feedbackVolumeType;
    /**
     * 反馈完成时间
     */
    private LocalDateTime feedbackTime;
    /**
     * 完成人
     */
    private String feedbackUserName;
    /**
     * 剩余待反馈物量
     */
    private String leftVolume;
    /**
     * 剩余待反馈物量单位
     */
    private String leftVolumeUnit;
    /**
     * 剩余待反馈物量类型
     */
    private String leftVolumeType;

}

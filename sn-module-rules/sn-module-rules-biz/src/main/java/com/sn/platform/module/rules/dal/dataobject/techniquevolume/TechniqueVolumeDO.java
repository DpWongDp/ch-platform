package com.sn.platform.module.rules.dal.dataobject.techniquevolume;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 生产工艺物量 DO
 *
 * @author 超级管理员
 */
@TableName("rules_technique_volume")
@KeySequence("rules_technique_volume_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TechniqueVolumeDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 计划名称
     */
    private String planDetailName;
    /**
     * 物量名称
     */
    private String volume;
    /**
     * 物量单位
     */
    private String volumeUnit;
    /**
     * 物量类型
     */
    private String volumeType;
    /**
     * 完成量/反馈量
     */
    private String feedbackVolumeTypeValue;
    /**
     * 剩余量
     */
    private String leftVolumeTypeValue;
    /**
     * 计划量
     */
    private String planVolumeTypeValue;

}

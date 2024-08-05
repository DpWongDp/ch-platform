package com.sn.platform.module.rules.dal.dataobject.techniquedevice;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 生产工艺设备 DO
 *
 * @author 超级管理员
 */
@TableName("rules_technique_device")
@KeySequence("rules_technique_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TechniqueDeviceDO {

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
     * 设备id
     */
    private String deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 关联设备名称
     */
    private String correlationDeviceName;
    /**
     * 设备属性ID
     */
    private String attributeId;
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

}

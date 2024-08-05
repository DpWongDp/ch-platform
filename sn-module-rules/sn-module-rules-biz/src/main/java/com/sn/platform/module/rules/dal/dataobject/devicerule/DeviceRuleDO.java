package com.sn.platform.module.rules.dal.dataobject.devicerule;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 设备规则 DO
 *
 * @author 超级管理员
 */
@TableName("rules_device_rule")
@KeySequence("rules_device_rule_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRuleDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 告警编码
     */
    private String code;
    /**
     * 规则名称
     */
    private String name;
    /**
     * 关联设备ID
     */
    private Long deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 关联设备名称
     */
    private String deviceName;
    /**
     * 状态
     */
    private Integer enabled;

}

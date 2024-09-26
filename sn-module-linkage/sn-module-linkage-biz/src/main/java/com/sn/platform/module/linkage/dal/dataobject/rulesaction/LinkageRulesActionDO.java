package com.sn.platform.module.linkage.dal.dataobject.rulesaction;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 设备联动动作执行 DO
 *
 * @author ZHH
 */
@TableName("el_rules_action")
@KeySequence("el_rules_action_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LinkageRulesActionDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 配置关系关联id
     */
    private String refId;
    /**
     * 执行动作数据内容
     */
    private String actionDetail;
    /**
     * 属性执行动作的对比符号
     */
    private String attributeActionCompare;
    /**
     * 属性执行动作的目标值
     */
    private String attributeActionValue;
    /**
     * 属性标识符
     */
    private String attributeCode;
    /**
     * 属性名称
     */
    private String attributeName;
    /**
     * 属性类型
     */
    private String attributeType;
    /**
     * 属性描述
     */
    private String attributeTypeDescribe;
    /**
     * 设备类型
     */
    private String deviceCategory;
    /**
     * 设备编码
     */
    private String deviceId;
    /**
     * 设备第三方标识
     */
    private String deviceIdentification;
    /**
     * 设备安装位置
     */
    private String deviceLocation;
    /**
     * 事件执行动作对比符号
     */
    private String eventActionCompare;
    /**
     * 事件执行动作目标值
     */
    private String eventActionValue;
    /**
     * 事件编码
     */
    private String eventCode;
    /**
     * 事件描述
     */
    private String eventDescribe;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件类型
     */
    private String eventParamType;
    /**
     * 服务执行动作对比符号
     */
    private String serviceActionCompare;
    /**
     * 服务执行动作目标值
     */
    private String serviceActionValue;
    /**
     * 服务编码
     */
    private String serviceCode;
    /**
     * 服务描述
     */
    private String serviceDescribe;
    /**
     * 服务名称
     */
    private String serviceName;
    /**
     * 服务入参类型
     */
    private String serviceParamType;
    /**
     * 子系统名称
     */
    private String subSystemName;

}
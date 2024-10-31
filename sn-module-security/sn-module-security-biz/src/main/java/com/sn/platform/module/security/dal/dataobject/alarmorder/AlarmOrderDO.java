package com.sn.platform.module.security.dal.dataobject.alarmorder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 告警工单 DO
 *
 * @author 京广超管
 */
@TableName("security_alarm_order")
@KeySequence("security_alarm_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmOrderDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警记录ID
     */
    private String alarmRecordId;
    /**
     * 工单名称
     */
    private String name;
    /**
     * 工单编号
     */
    private String code;
    /**
     * 工单内容
     */
    private String content;
    /**
     * 处理人ID
     */
    private String handlerId;
    /**
     * 处理人名称
     */
    private String handlerName;
    /**
     * 处理人电话
     */
    private String handlerMobile;
    /**
     * 附件url
     */
    private String fileUrl;
    /**
     * 流程实例ID
     */
    private String instanceId;
    /**
     * 工单状态，详见字典(security_alarm_order_state)
     */
    private Integer state;
    /**
     * 备注
     */
    private String remarks;

}
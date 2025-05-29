package com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig;

import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 工单超时配置 DO
 *
 * @author 超级管理员
 */
@TableName("order_overtime_remind_config")
@KeySequence("order_overtime_remind_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OvertimeRemindConfigDO extends BaseNotDeletedDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 模块名称
     */
    private String orderName;
    /**
     * 状态（0：关闭，1：开启）
     */
    private Integer status;
    /**
     * 超时提醒时间（分钟）
     */
    private Integer remindTime;

}
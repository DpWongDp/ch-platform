package com.sn.platform.module.security.dal.dataobject.alarmhandler;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 告警处理人 DO
 *
 * @author 系统管理员
 */
@TableName("security_alarm_handler")
@KeySequence("security_alarm_handler_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmHandlerDO {

    /**
     * 主键ID
     */
    @TableId
    private String id;
    /**
     * 人员Id
     */
    private Long userId;
    /**
     * 昵称
     */
    private String nickname;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 手机号码
     */
    private String mobile;
    /**
     * 备注(200字)
     */
    private String remarks;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;
}
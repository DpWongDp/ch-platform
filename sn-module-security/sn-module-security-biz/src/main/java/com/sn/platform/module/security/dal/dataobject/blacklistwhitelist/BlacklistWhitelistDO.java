package com.sn.platform.module.security.dal.dataobject.blacklistwhitelist;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 黑白名单管理 DO
 *
 * @author 超级管理员
 */
@TableName("security_blacklist_whitelist")
@KeySequence("security_blacklist_whitelist_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlacklistWhitelistDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 抓拍照片
     */
    private String photoUrl;
    /**
     * 分组名称
     */
    private String groupName;
    /**
     * 事件编码
     */
    private String alarmEventCode;
    /**
     * 事件名称
     */
    private String alarmEventName;
    /**
     * 告警类型 ID
     */
    private String alarmType;
    /**
     * 告警类型名称
     */
    private String alarmTypeName;
    /**
     * event_alarm 记录 ID 
     */
    private String alarmRecordId;
    /**
     * 事件 ID
     */
    private Long alarmEventId;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别(male,female,unknown)
     */
    private String gender;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 证件类型(idCard,other)
     */
    private String idCardType;
    /**
     * 证件号码
     */
    private String idCard;
    /**
     * 单位
     */
    private String workUnit;
    /**
     * 部门
     */
    private String dept;
    /**
     * 岗位
     */
    private String job;

}

package com.sn.platform.module.building.dal.dataobject.accountback;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 资产归还 DO
 *
 * @author 超级管理员
 */
@TableName("building_account_back")
@KeySequence("building_account_back_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountBackDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 借调编码
     */
    private String code;
    /**
     * 关联借调单
     */
    private String lendId;
    /**
     * 资产数量
     */
    private Long total;
    /**
     * 登记人ID
     */
    private Long registrant;
    /**
     * 登记人
     */
    private String registrantName;
    /**
     * 登记时间
     */
    private LocalDateTime registrationTime;
    /**
     * 接收人ID
     */
    private Long recipient;
    /**
     * 接收人
     */
    private String recipientName;
    /**
     * 情况说明
     */
    private String remarks;

}
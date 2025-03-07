package com.sn.platform.module.building.dal.dataobject.accountlend;

import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 资产借调 DO
 *
 * @author 超级管理员
 */
@TableName("building_account_lend")
@KeySequence("building_account_lend_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountLendDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 编号
     */
    private String code;
    /**
     * 登记人ID
     */
    private Long registrant;
    /**
     * 登记人姓名
     */
    private String registrantName;
    /**
     * 资产数量
     */
    private Long total;
    /**
     * 借出人ID
     */
    private Long lender;
    /**
     * 借出人
     */
    private String lenderName;
    /**
     * 情况说明(500字)
     */
    private String remarks;
    /**
     * 审核人ID
     */
    private Long auditor;
    /**
     * 审核人
     */
    private String auditName;
    /**
     * 登记时间
     */
    private LocalDateTime registrationTime;
    /**
     * 预计归还时间
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private LocalDateTime expectedTime;
    /**
     * 资产列表
     */
    private String accounts;
    /**
     * 状态(0待审批,1审批驳回,2待借调,3已借调)
     */
    private Integer status;

    /**
     * 审批意见
     */
    private String results;

    /**
     * 审批时间
     */
    private LocalDateTime approveTime;
}
package com.sn.platform.module.building.dal.dataobject.purchase;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

/**
 * 采购 DO
 *
 * @author 超级管理员
 */
@TableName("building_purchase")
@KeySequence("building_purchase_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseDO extends BaseDO {

    /**
     * id主键
     */
    @TableId
    private Long id;
    /**
     * 采购单编号
     */
    private String purchaseNumber;
    /**
     * 资产数量
     */
    private Integer quantity;
    /**
     * 资产总值
     */
    private Long amount;
    /**
     * 采购申请人id
     */
    private Long applicantId;
    /**
     * 采购申请人姓名
     */
    private String applicantName;
    /**
     * 采购申请说明
     */
    private String remark;
    /**
     * 申请时间/提单时间
     */
    private LocalDateTime applyTime;
    /**
     * 采购单状态(0:待审核；1：批准；2：驳回)
     */
    private Integer status;
    /**
     * 审批人id
     */
    private Long approverId;
    /**
     * 审批人姓名
     */
    private String approverName;
    /**
     * 审批内容
     */
    private String result;
    /**
     * 审批时间
     */
    private LocalDateTime approveTime;

}
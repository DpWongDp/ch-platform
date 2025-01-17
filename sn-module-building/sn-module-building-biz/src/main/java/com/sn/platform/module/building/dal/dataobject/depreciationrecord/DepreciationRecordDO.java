package com.sn.platform.module.building.dal.dataobject.depreciationrecord;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资产折旧处置记录 DO
 *
 * @author 超级管理员
 */
@TableName("building_depreciation_record")
@KeySequence("building_depreciation_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepreciationRecordDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 处置单编号
     */
    private String code;
    /**
     * 处置金额
     */
    private BigDecimal total;
    /**
     * 处置原因
     */
    private String reason;
    /**
     * 登记人
     */
    private Long registrant;
    /**
     * 登记时间
     */
    private LocalDateTime registerTime;
    /**
     * 状态(0待审批,1审批通过,2审批驳回)
     */
    private Integer status;
    /**
     * 审批人ID
     */
    private Long approver;
    /**
     * 审批人姓名
     */
    private String approverName;
    /**
     * 资产ID(逗号分隔)
     */
    private String accounts;
    /**
     * 审批时间
     */
    private LocalDateTime approveTime;
    /**
     * 审批备注
     */
    private String approveRemarks;
}
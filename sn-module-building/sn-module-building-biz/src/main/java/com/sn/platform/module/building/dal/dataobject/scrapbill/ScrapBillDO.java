package com.sn.platform.module.building.dal.dataobject.scrapbill;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产报废报丢转移管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_scrap_bill")
@KeySequence("building_scrap_bill_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScrapBillDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 报废/报丢/转移编号
     */
    private String useNumber;

    /**
     * 登记类型
     */
    private Long scrapType;

    /**
     * 登记类型名称
     */
    @TableField(exist = false)
    private String scrapTypeName;

    /**
     * 资产数量
     */
    private Integer numbers;

    /**
     * 类型(0:报废,1:报丢,2:资产转移)
     */
    private Integer type;

    /**
     * 情况说明
     */
    private String remarks;

    /**
     * 审批人id
     */
    private Long approverId;

    /**
     * 审批人姓名
     */
    private String approverName;

    /**
     * 审批时间
     */
    private LocalDateTime approveTime;

    /**
     * 审核结果
     */
    private String results;

    /**
     * 工单状态 scrap_bill_order_status
     */
    private Integer status;

    /**
     * 工单状态名称
     */
    @TableField(exist = false)
    private String statusName;

    /**
     * bpm编号
     */
    private String instanceId;

    @TableField(exist = false)
    private String creatorName;

    /**
     *资产列表
     */
    @TableField(exist = false)
    private List<AccountDO> accountDOList;
}
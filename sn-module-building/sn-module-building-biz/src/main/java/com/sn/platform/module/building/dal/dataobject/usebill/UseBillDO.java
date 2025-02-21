package com.sn.platform.module.building.dal.dataobject.usebill;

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
 * 资产领用退库管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_use_bill")
@KeySequence("building_use_bill_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UseBillDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 领用编号
     */
    private String useNumber;
    /**
     * 领用人/退库人id
     */
    private Long useUserId;
    /**
     * 领用人/退库人名字
     */
    private String useUserName;
    /**
     * 资产数量
     */
    private Integer numbers;
    /**
     * 审核结果
     */
    private String results;
    /**
     * 领用日期(退库日期)
     */
    private LocalDateTime useTime;
    /**
     * 类型(参考枚举property_use_type)
     */
    private Integer type;

    /**
     * 情况说明
     */
    private String remarks;
    /**
     * 工单状态 scrap_bill_order_status
     */
    private Integer status;
    /**
     * bpm编号
     */
    private String instanceId;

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
     * 关联工单code(退库工单需关联领用工单)
     */
    private String linkCode;

    /**
     * 登记人名字
     */
    @TableField(exist = false)
    private String creatorName;
    /**
     * 工单名字
     */
    @TableField(exist = false)
    private String statusName;

    /**
     *资产列表
     */
    @TableField(exist = false)
    private List<AccountDO> accountDOList;

}
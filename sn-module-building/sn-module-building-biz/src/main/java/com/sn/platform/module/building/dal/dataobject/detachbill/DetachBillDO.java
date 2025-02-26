package com.sn.platform.module.building.dal.dataobject.detachbill;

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
 * 资产安装拆卸管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_detach_bill")
@KeySequence("building_detach_bill_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetachBillDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 安装编号
     */
    private String installNumber;
    /**
     * 安装类型
     */
    private Long installType;

    /**
     * 安装类型名称
     */
    @TableField(exist = false)
    private String installTypeName;
    /**
     * 资产数量
     */
    private Integer numbers;
    /**
     * 安装日期(拆卸日期)
     */
    private LocalDateTime storeTime;
    /**
     * 类型(参考枚举property_use_type)
     */
    private Integer type;
    /**
     * 情况说明
     */
    private String remarks;
    /**
     *资产列表
     */
    @TableField(exist = false)
    private List<AccountDO> accountDOList;

    @TableField(exist = false)
    private String creatorName;
}
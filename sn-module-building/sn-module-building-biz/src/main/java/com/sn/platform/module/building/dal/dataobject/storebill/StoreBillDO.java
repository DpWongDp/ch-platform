package com.sn.platform.module.building.dal.dataobject.storebill;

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
 * 资产入库出库管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_store_bill")
@KeySequence("building_store_bill_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreBillDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 出入库单号
     */
    private String storeNumber;
    /**
     * 出入库类型
     */
    private Integer storageType;
    /**
     * 出入库类型字典
     */
    @TableField(exist = false)
    private String storageTypeName;
    /**
     * 出入库仓库id
     */
    private Long storageStoreId;
    /**
     * 出入库仓库id
     */
    private String storageStoreName;
    /**
     * 出入库时间
     */
    private LocalDateTime storeTime;
    /**
     * 类型(参考枚举property_use_type)
     */
    private Integer type;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 领用工单/借调工单id
     */
    private Long useBillId;
    /**
     * 领用工单/借调工单code
     */
    private String useBillCode;
    /**
     * 资产列表
     */
    @TableField(exist = false)
    private List<AccountDO> accountDOList;
    /**
     * 经办人
     */
    @TableField(exist = false)
    private String creatorName;
}
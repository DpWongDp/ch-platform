package com.sn.platform.module.building.dal.dataobject.depreciationdetail;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;
import org.apache.ibatis.type.JdbcType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资产折旧明细记录 DO
 *
 * @author 超级管理员
 */
@TableName("building_depreciation_detail")
@KeySequence("building_depreciation_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepreciationDetailDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 资产处置编号
     */
    private String code;
    /**
     * 资产ID
     */
    private Long accountId;
    /**
     * 资产编号
     */
    private String accountCode;
    /**
     * 资产名称
     */
    private String accountName;
    /**
     * 资产品类ID
     */
    private Long accountCategoryId;
    /**
     * 资产品类名称
     */
    private String accountCategoryName;
    /**
     * 部门ID
     */
    private String deptId;
    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 折旧类型(0每月折旧，1处置折旧)
     */
    private Integer type;
    /**
     * 位置ID
     */
    private Long spaceId;
    /**
     * 位置
     */
    private String spaceName;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 规格型号
     */
    private String specificationModel;
    /**
     * 最低残值
     */
    private BigDecimal lowerValue;
    /**
     * 折旧额
     */
    private BigDecimal depreciationValue;
    /**
     * 月折旧率
     */
    private BigDecimal rate;
    /**
     * 残值
     */
    private BigDecimal residualValue;
    /**
     * 已使用时长(月)
     */
    private Integer usageMonth;
    /**
     * 折旧时间
     */
    private LocalDateTime depreciationTime;
    /**
     * 原总值
     */
    private BigDecimal originalValue;
    /**
     * 上次残值
     */
    private BigDecimal latestValue;
    /**
     * 剩余使用时长(月)
     */
    private Integer remainingMonths;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT, jdbcType = JdbcType.VARCHAR)
    private String creator;
    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;
}
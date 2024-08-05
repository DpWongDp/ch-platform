package com.sn.platform.module.emergency.dal.dataobject.supplies;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 应急物资 DO
 *
 * @author 广西文船
 */
@TableName("emergency_supplies")
@KeySequence("emergency_supplies_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuppliesDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 物资名字
     */
    private String materialsName;
    /**
     * 物资类型
     */
    private int materialsType;
    /**
     * 物资类型
     */
    @TableField(exist = false)
    private String materialsTypeName;
    /**
     * 规格类型
     */
    private String specificationsType;
    /**
     * 物资数量
     */
    private Long materialsNum;
    /**
     * 存放位置
     */
    private String location;
    /**
     * 部门id
     */
    private Long departmentId;
    /**
     * 主负责人id
     */
    private Long majorPeopleId;
    /**
     * 主负责人电话
     */
    private String majorPeopleTel;
    /**
     * 主负责人名字
     */
    @TableField(exist = false)
    private String majorPeopleName;
    /**
     * 副负责人id
     */
    private Long deputyPeopleId;
    /**
     * 副负责人电话
     */
    private String deputyPeopleTel;
    /**
     * 备注
     */
    private String remark;
    @TableField(exist = false)
    private String emergencyProposalId;
    @TableField(exist = false)
    private String emergencyProposalName;

}

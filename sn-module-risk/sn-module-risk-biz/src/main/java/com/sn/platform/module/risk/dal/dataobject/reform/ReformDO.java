package com.sn.platform.module.risk.dal.dataobject.reform;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 风险-隐患整改 DO
 *
 * @author 广西文船
 */
@TableName("risk_reform")
@KeySequence("risk_reform_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReformDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 部门id
     */
    private Long deptId;
    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 整改负责人ID
     */
    private Long reformId;
    /**
     * 整改负责人姓名
     */
    private String reformName;
    /**
     * 验收负责人ID
     */
    private Long acceptanceId;
    /**
     * 验收负责人姓名
     */
    private String acceptanceName;
    /**
     * 复查负责人ID
     */
    private Long reviewId;
    /**
     * 复查负责人姓名
     */
    private String reviewName;
    /**
     * 整改期限(1,3,7,10天)
     */
    private Integer timeLimit;
    /**
     * 描述(200字)
     */
    private String description;

}

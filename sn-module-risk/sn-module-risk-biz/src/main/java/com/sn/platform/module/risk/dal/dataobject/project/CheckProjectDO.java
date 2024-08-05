package com.sn.platform.module.risk.dal.dataobject.project;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 风险-检查项目 DO
 *
 * @author 广西文船
 */
@TableName("risk_check_project")
@KeySequence("risk_check_project_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckProjectDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目名称
     */
    private String name;
    /**
     * 隐患类型ID
     */
    private Long vulnerabilityTypeId;
    /**
     * 隐患类型名称
     */
    private String vulnerabilityTypeName;
    /**
     * 达到标准(200字)
     */
    private String standard;
    /**
     * 检查依据(200字)
     */
    private String inspectBasis;
    /**
     * 隐患级别(0一般隐患 1严重隐患)
     */
    private Integer vulnerabilityLevel;
    /**
     * 重大隐患判断依据(200字)
     */
    private String judgingReference;
    /**
     * 检查结果选项1
     */
    private String checkbox1;
    /**
     * 检查结果选项2
     */
    private String checkbox2;
    /**
     * 检查结果选项3
     */
    private String checkbox3;

}

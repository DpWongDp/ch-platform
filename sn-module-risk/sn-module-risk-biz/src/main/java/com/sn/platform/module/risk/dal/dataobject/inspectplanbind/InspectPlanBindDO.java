package com.sn.platform.module.risk.dal.dataobject.inspectplanbind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 安全检查计划&检查项目关系 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_plan_bind")
@KeySequence("risk_inspect_plan_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectPlanBindDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查计划ID(risk_inspect_plan.id)
     */
    private Long planId;
    /**
     * 检查计划名称
     */
    private String planName;
    /**
     * 检查项目ID(risk_check_project.id)
     */
    private Long projectId;
    /**
     * 检查项目名称
     */
    private String projectName;
    // /**
    //  * 隐患级别
    //  */
    // private Integer vulnerabilityLevel;
    /**
     * 隐患类型
     */
    private Long vulnerabilityTypeId;
    /**
     * 隐患类型
     */
    private String vulnerabilityTypeName;
    // /**
    //  * 达到标准(200字)
    //  */
    // private String standard;
    // /**
    //  * 检查依据(200字)
    //  */
    // private String inspectBasis;
    // /**
    //  * 检查结果(1合格, 0不合格)
    //  */
    // private Integer inspectResult;
    // /**
    //  * 隐患问题描述(200字)
    //  */
    // private String description;
    // /**
    //  * 整改前照片(url,json数组: ['url1', 'url2'], 空为:null or [])
    //  */
    // private String beforeReform;
    // /**
    //  * 安全检查记录 ID
    //  */
    // private Long inspectRecordId;
    // /**
    //  * 安全检查记录名称
    //  */
    // private String inspectRecordName;
}

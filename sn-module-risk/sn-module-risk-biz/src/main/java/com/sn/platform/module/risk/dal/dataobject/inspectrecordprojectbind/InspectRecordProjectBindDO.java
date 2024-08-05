package com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 安全检查记录关系 DO
 *
 * @author 超级管理员
 */
@TableName("risk_inspect_record_project_bind")
@KeySequence("risk_inspect_record_project_bind_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectRecordProjectBindDO extends BaseWithoutLogicDelDO {
    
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
    /**
     * 安全检查记录ID(risk_inspect_record.id)
     */
    private Long inspectRecordId;
    /**
     * 安全检查记录名称
     */
    private String inspectRecordName;
    /**
     * 隐患级别(0一般隐患 1严重隐患)
     */
    private Integer vulnerabilityLevel;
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
     * 检查结果(1合格, 0不合格)
     */
    private Integer inspectResult;
    /**
     * 隐患问题描述(200字)
     */
    private String description;
    /**
     * 整改前照片(url,json数组: ['url1', 'url2'], 空为:null or [])
     */
    private String beforeReform;
    /**
     * 整改人 ID
     */
    private Long reformId;
    /**
     * 整改人姓名
     */
    private String reformName;
}

package com.sn.platform.module.emergency.dal.dataobject.drillplan;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import lombok.*;

import java.util.Date;
import java.util.List;

/**
 * 应急演练计划管理 DO
 *
 * @author 广西文船
 */
@TableName("emergency_drill_plan")
@KeySequence("emergency_drill_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrillPlanDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 应急演练计划名称
     */
    private String emergencyDrilName;
    /**
     * 演练日期
     */
    private Date emergencyDrilTime;
    /**
     * 演练日期列表展示字段
     */
    @TableField(exist = false)
    private String emergencyDrilTimeName;
    /**
     * 应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案
     */
    private int emergencyProposalType;
    /**
     * 应急预案类型名称
     */
    @TableField(exist = false)
    private String emergencyProposalTypeName;
    /**
     * 发布状态(emergency_drill_state)0 停止,1 发布
     */
    private int status;
    /**
     * 负责部门id
     */
    private Long departmentId;
    /**
     * 负责部门名字
     */
    @TableField(exist = false)
    private String departmentName;
    /**
     * 负责人id
     */
    private Long majorPeopleId;
    /**
     * 负责人名字
     */
    @TableField(exist = false)
    private String majorPeopleName;
    /**
     * 演练项目
     */
    private String emergencyDrilProject;
    /**
     * 演练方式
     */
    private String emergencyDrilWay;
    /**
     * 应急预案id
     */
    private Long emergencyProposalId;
    /**
     * 备注
     */
    private String remark;
    /**
     * 演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级
     */
    private int emergencyDrilType;
    /**
     * 演练频率(emergency_drill_frequency_type) 0 每年,1 每月,2 临时
     */
    private int emergencyDrilFrequencyType;
    /**
     * 演练频率cron表达式
     */
    private String emergencyDrilCron;
    /**
     * 应急预案文件
     */
    @TableField(exist = false)
    private List<FileResultRespVO> fileList;
    /**
     * xxl_job对应的任务id
     */
    private String xxlJobId;
}

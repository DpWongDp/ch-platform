package com.sn.platform.module.knowl.dal.dataobject.examineinfo;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 培训考试计划 DO
 *
 * @author 广西文船
 */
@TableName("knowl_examine_info")
@KeySequence("knowl_examine_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamineInfoDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 考试名称
     */
    private String name;
    /**
     * 考试类型
     */
    private Integer type;
    /**
     * 考试开始时间
     */
    private LocalDateTime startTime;
    /**
     * 考试结束时间
     */
    private LocalDateTime endTime;
    /**
     * 考试时限(单位:分钟)
     */
    private Integer timeLimit;
    /**
     * 组织部门Id
     */
    private Long deptId;
    /**
     * 组织部门名称
     */
    private String deptName;
    /**
     * 是否为内部员工，0否 1是
     */
    private Integer employee;
    /**
     * 试卷Id
     */
    private Long papersId;
    /**
     * 发布状态，0未发布 1已发布 
     */
    private Integer publishState;
    /**
     * 考核状态，0未开始 1进行中 2已结束
     */
    private Integer examineState;
    /**
     * 摆渡同步状态, 0 未同步 1 已同步
     */
    private Integer ferrySync;
    /**
     * 考试总人数
     */
    private Integer peopleTotal;

}

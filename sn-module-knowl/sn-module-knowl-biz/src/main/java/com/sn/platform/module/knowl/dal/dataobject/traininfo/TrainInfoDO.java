package com.sn.platform.module.knowl.dal.dataobject.traininfo;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 培训计划 DO
 *
 * @author 广西文船
 */
@TableName(value = "knowl_train_info", autoResultMap = true)
@KeySequence("knowl_train_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainInfoDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 培训名称
     */
    private String name;
    /**
     * 培训类型
     */
    private Integer type;
    /**
     * 培训级别
     */
    private Integer level;
    /**
     * 培训部门
     */
    private Long deptId;
    /**
     * 培训部门名称
     */
    private String deptName;
    /**
     * 培训开始时间
     */
    private LocalDateTime startTime;
    /**
     * 培训结束时间
     */
    private LocalDateTime endTime;
    /**
     * 学习时长
     */
    private String learnTime;
    /**
     * 培训内容, 使用json字符串
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> content;
    /**
     * 培训介绍
     */
    private String introduce;
    /**
     * 培训形式
     */
    private Integer trainForm;
    /**
     * 培训地址
     */
    private String trainAddr;
    /**
     * 是否为内部员工，0否 1是
     */
    private Integer employee;
    /**
     * 是否考核，0 否 1是
     */
    private Integer examine;
    /**
     * 发布状态，0未发布 1已发布
     */
    private Integer publishState;
    /**
     * 培训状态，0未开始 1进行中 2已结束
     */
    private Integer trainState;
    /**
     * 考核计划id
     */
    private Long examineInfoId;
    /**
     * 摆渡同步状态, 0 未同步 1 已同步
     */
    private Integer ferrySync;

}

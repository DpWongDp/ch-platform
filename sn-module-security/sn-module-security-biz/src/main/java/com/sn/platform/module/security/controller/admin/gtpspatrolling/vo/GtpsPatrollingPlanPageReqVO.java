package com.sn.platform.module.security.controller.admin.gtpspatrolling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPersonDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanTimeDO;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GtpsPatrollingPlanPageReqVO extends PageParam {

    /**
     * id
     */
    private String id;

    /**
     * 巡更计划id
     */
    private String planId;

    /**
     * 巡更计划名称
     */
    private String planName;

    /**
     * 巡更开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime beginDate;

    /**
     * 巡更结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endDate;

    /**
     * 路线id
     */
    private String routeId;

    /**
     * 路线名称
     */
    private String routeName;

    /**
     * 巡更周期（0：每天，1：每周，2：每月）
     */
    private Integer cycle;

    /**
     * 巡更周期内容
     */
    private String cycleContent;

    /**
     * 巡更计划有效期：0：长期有效，1：自定义有效期范围
     */
    private String isPermanent;

    /**
     * 备注
     */
    private String remark;

    /************************************************************************
     * 以下属性不属于 Entity/Bean (即数据库表中没有该字段)
     ************************************************************************/

    /**
     * 巡更时段列表
     */
    private List<GtpsPatrollingPlanTimeDO> patrolTimeList;

    /**
     * 巡更员列表
     */
    private List<GtpsPatrollingPersonDO> personInfoList;

    /**
     * 巡更开始时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] beginDateQuery;

    /**
     * 巡更结束时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] endDateQuery;


}

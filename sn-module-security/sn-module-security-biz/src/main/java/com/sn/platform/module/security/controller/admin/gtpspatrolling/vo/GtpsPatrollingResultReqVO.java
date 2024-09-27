package com.sn.platform.module.security.controller.admin.gtpspatrolling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.framework.common.pojo.PageParam;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 电子巡更结果
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GtpsPatrollingResultReqVO extends PageParam {

    /**
     * id
     */
    private String id;

    /**
     * 路线ID
     */
    private String routeId;

    /**
     * 巡更路线名称
     */
    private String routeName;

    /**
     * 巡更计划ID
     */
    private String planId;

    /**
     * 巡更计划名称
     */
    private String planName;

    /**
     * 计划开始巡更时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] planBeginTime;

    /**
     * 实际开始巡更时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime[] actualBeginTime;

    /**
     * 计划巡更时长
     */
    private Integer planDuration;

    /**
     * 实际巡更时长
     */
    private Integer actualDuration;

    /**
     * 巡更员姓名
     */
    private String personName;

    /**
     * 巡更状态（0-结束,1-开始,2-未开始）
     */
    private Integer status;

    /**
     * 巡更路线结果（0-准时,1-早巡,2-晚巡,3-补漏巡,4-漏巡）
     */
    private Integer routeResult;

    /************************************************************************
     * 以下属性不属于 Entity/Bean (即数据库表中没有该字段)
     ************************************************************************/

    /**
     * 巡更结果ID
     */
    @TableField(exist = false)
    private String scheduleId;

    /**
     * 巡更点
     */
    @TableField(exist = false)
    private String routePoints;

    /**
     * 开始时间
     */
    @TableField(exist = false)
    private String startTime;

    /**
     * 结束时间
     */
    @TableField(exist = false)
    private String endTime;
}

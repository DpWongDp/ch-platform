package com.sn.platform.module.security.dal.dataobject.gtpspatrolling;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 电子巡更计划时段
 */
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("security_gtps_plan_time")
public class GtpsPatrollingPlanTimeDO {

    /**
     * id
     */
    private String id;

    /**
     * 时间段开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime beginTime;

    /**
     * 时间段结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /**
     * 是否为次日时段：0：是，1：否
     */
    private Integer nextDay;
}

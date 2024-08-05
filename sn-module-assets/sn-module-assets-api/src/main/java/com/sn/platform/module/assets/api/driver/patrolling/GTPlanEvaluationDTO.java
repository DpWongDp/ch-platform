package com.sn.platform.module.assets.api.driver.patrolling;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GTPlanEvaluationDTO {
    //当前第几页
    private int pageNum;
    //每页行数
    private int pageSize;
    //实际巡更开始时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;
    //实际巡更结束时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;
    //巡检地点名称
    private String placeName;
    //实际巡检人员
    private String userName;

}

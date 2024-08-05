package com.sn.platform.module.assets.api.driver.patrolling;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GTPlanEvaluation {
    //主键ID
    private Integer ID;
    //计划开始时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime planStartTime;
    //计划结束时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime planEndTime;
    //巡检时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime patrolTime;
    //线路名称
    private String lineName;
    //巡检地点名称
    private String placeName;
    //计划绑定人员
    private String bindUser;
    //实际巡检人员
    private String userName;
    //计划绑定设备
    private String bindDevice;
    //实际巡检设备
    private String deviceName;
    //巡检记录ID
    private Integer dataID;
    //计划考核状态
    private String planState;
    //停留时间
    private String stayTime;
    //计划绑定班组
    private String bindTeam;
    //实际巡检班组
    private String teamName;
    //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    //部门号
    private String departMentNumber;
    //计划类型
    private String planType;
    //线路顺序
    private Integer lineOrder;
    //计划模式
    private Integer planMode;
    //计划ID
    private Integer planid;
    //是否报警（0否1是）
    private Integer Dflag;
    //误差时间
    private Integer errorTime;
    //电量
    private String powerNumber;
    //计划轮次
    private String planTimes;
}

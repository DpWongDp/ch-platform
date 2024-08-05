package com.sn.platform.module.assets.api.driver.patrolling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
//巡检记录
public class GTPatrolData {
    //id
    private Integer id;
    //巡检时间
    private LocalDateTime patrolTime;
    //用户卡号
    private String userNumber;
    //用户名称
    private String userName;
    //班组名称
    private String teamName;
    //巡检器编号
    private String deviceNumber;
    //巡检器名称
    private String deviceName;
    //地点卡号
    private String placeNumber;
    //地点名称
    private String placeName;
    //部门号
    private String departMentNumber;
    //考核处理进度标记
    private String dflag;
    //创建时间
    private LocalDateTime createTime;
    //原始记录ID
    private String infoID;
    //电量
    private String powerNumber;

}

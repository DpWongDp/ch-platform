package com.sn.platform.module.assets.api.driver.patrolling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
//巡检器
public class GTDevice {
    //主键ID
    private Integer id;
    //巡检器名称
    private String devicename;
    //巡检器编号
    private String deviceNumber;
    //部门号
    private String departMentNumber;
    //巡检器工作状态
    private String deviceState;
    //绑定的人员ID
    private String bindUser;
    //是否隐藏
    private String visible;
    //上传（设置）时间
    private LocalDateTime uploadTime;
}

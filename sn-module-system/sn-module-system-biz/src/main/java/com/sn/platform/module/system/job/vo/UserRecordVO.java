package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 用户记录VO类
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-用户记录vo类")
public class UserRecordVO {

    private String staffId;

    private String staffUsId;

    private String staffName;

    private String pinyin;

    private String staffDeptId;

    private String staffPostId;

    private String staffPostName;

    private String staffNo;

    private String staffHiredate;

    private String staffType;

    private String staffPhone;

    private String staffEmail;

    private String staffSex;

    private String staffHead;

    private String staffStatus;

    private String entId;

    private String entName;

    private String deptName;

    private String staffDepartureDate;

    private String sourceIdentifier;

    private String sourceDeptId;

    private String usName;

    private String staffSort;

    private String partTimes;

    private List<String> roles;

    private List<String> roleIds;

}

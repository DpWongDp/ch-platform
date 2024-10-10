package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 用户信息模板vo类
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-用户信息模板vo类")
public class UserInfoTemplateVO extends PageTemplateVO {

    private List<UserRecordVO> records;

}

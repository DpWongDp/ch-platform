package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/9/29
 */
@Data
@Schema(description = "定时任务-集团信息响应vo类")
public class GroupInfoRespVO extends RespTemplateVO{

    @Schema(description = "集团信息")
    private GroupInfoVO data;

}

package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 集团架构详细信息响应VO类
 * @date 2024/9/30
 */
@Data
@Schema(description = "定时任务-集团架构详细信息响应VO类")
public class FrameworkInfoRespVO extends RespTemplateVO{

    @Schema(description = "集团架构信息")
    private FrameworkInfoTemplateVO data;

}

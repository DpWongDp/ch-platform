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
public class GroupInfoRespVO {

    @Schema(description = "响应码")
    private String code;

    @Schema(description = "集团信息")
    private GroupInfoVO data;

    @Schema(description = "时间")
    private Long time;

    @Schema(description = "信息")
    private String msg;

    @Schema(description = "附件")
    private Object annex;

    @Schema(description = "是否成功")
    private Boolean success;

    @Schema(description = "是否完成")
    private Boolean ok;




}

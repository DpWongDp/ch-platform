package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-飞企响应VO类")
public class RespTemplateVO {

    @Schema(description = "响应码")
    private String code;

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

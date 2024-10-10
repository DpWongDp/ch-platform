package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 集团信息vo类
 * @date 2024/9/29
 */
@Data
@Schema(description = "定时任务-集团信息VO类")
public class GroupInfoVO {

    @Schema(description = "集团编号")
    private String id;

    @Schema(description = "类型")
    private String type;

    @Schema(description = "集团名称")
    private String name;

    @Schema(description = "集团编码")
    private String code;

    @Schema(description = "创建的企业id")
    private String createEntId;

    @Schema(description = "本部id")
    private String ownerEntId;

    @Schema(description = "状态【0:未启用;1:启用】")
    private String status;

    @Schema(description = "本部企业名称")
    private String ownerEntName;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "修改人")
    private String updateBy;

    @Schema(description = "修改时间")
    private String updateTime;

}

package com.sn.platform.module.building.controller.admin.usebill.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 资产领用退库管理分页 Request VO")
@Data
@ToString(callSuper = true)
public class UseBillHandleReqVO{

    @Schema(description = "id")
    private Long id;

    @Schema(description = "bpm任务编号")
    private String procTaskId;
    @Schema(description = "审核意见")
    private String result;
    @Schema(description = "状态(0:同意,1:拒绝)")
    private Integer status;
}
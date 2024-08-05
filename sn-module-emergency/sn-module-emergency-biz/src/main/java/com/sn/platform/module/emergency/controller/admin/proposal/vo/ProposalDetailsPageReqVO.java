package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 详情应急队伍和应急物资分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalDetailsPageReqVO extends PageParam {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3")
    private Long id;
    @Schema(description = "请求类型",example = "emergency_supplies_type")
    private String type;

}

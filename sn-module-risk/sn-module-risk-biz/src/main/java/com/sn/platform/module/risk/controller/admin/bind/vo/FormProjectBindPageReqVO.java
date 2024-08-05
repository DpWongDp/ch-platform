package com.sn.platform.module.risk.controller.admin.bind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 风险-项目检查表&检查项目关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FormProjectBindPageReqVO extends PageParam {

    @Schema(description = "检查表ID", example = "6386")
    private Long infoId;

    @Schema(description = "检查项目ID(_risk_check_project.id)", example = "28235")
    private Long itemId;

}

package com.sn.platform.module.risk.controller.admin.accident.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全风险管理-事故类型分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccidentTypePageReqVO extends PageParam {

    @Schema(description = "事故类型编号")
    private String code;

    @Schema(description = "事故类型名称", example = "芋艿")
    private String name;

    @Schema(description = "事故发生应急处理措施(200字)")
    private String measure;

}

package com.sn.platform.module.risk.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 安全风险管理-事故类型 Excel 导出 Request VO，参数和 AccidentTypePageReqVO 是一致的")
@Data
public class AccidentTypeExportReqVO {

    @Schema(description = "事故类型编号")
    private String code;

    @Schema(description = "事故类型名称", example = "芋艿")
    private String name;

    @Schema(description = "事故发生应急处理措施(200字)")
    private String measure;

}

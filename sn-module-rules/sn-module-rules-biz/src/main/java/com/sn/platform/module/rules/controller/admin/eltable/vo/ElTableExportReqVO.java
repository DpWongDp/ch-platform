package com.sn.platform.module.rules.controller.admin.eltable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 规格引擎EL表达式 Excel 导出 Request VO，参数和 ElTablePageReqVO 是一致的")
@Data
public class ElTableExportReqVO {
    
    @Schema(description = "应用名称", example = "芋艿")
    private String applicationName;

    @Schema(description = "链路名称", example = "张三")
    private String chainName;

    @Schema(description = "EL表达式")
    private String elData;

}

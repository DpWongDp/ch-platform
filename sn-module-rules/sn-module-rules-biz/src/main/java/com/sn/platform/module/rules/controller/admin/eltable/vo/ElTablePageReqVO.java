package com.sn.platform.module.rules.controller.admin.eltable.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规格引擎EL表达式分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ElTablePageReqVO extends PageParam {
    
    @Schema(description = "应用名称", example = "芋艿")
    private String applicationName;

    @Schema(description = "链路名称", example = "张三")
    private String chainName;

    @Schema(description = "EL表达式")
    private String elData;

}

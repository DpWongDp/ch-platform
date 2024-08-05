package com.sn.platform.module.rules.controller.admin.scriptnodetable.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则引擎脚本节点分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScriptNodeTablePageReqVO extends PageParam {
    
    @Schema(description = "应用名称", example = "芋艿")
    private String applicationName;
    
    @Schema(description = "脚本节点ID", example = "13143")
    private String scriptNodeId;

    @Schema(description = "脚本节点名称", example = "芋艿")
    private String scriptNodeName;
    
    @Schema(description = "脚本节点类型", example = "2")
    private String scriptNodeType;

    @Schema(description = "脚本节点数据")
    private String scriptNodeData;

    @Schema(description = "脚本语言")
    private String scriptLanguage;

}

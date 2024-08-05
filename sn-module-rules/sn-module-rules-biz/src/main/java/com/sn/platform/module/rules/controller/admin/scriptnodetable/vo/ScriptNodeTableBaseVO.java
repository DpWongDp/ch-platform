package com.sn.platform.module.rules.controller.admin.scriptnodetable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 规则引擎脚本节点 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ScriptNodeTableBaseVO {
    
    @Schema(description = "应用名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "应用名称不能为空")
    private String applicationName;
    
    @Schema(description = "脚本节点ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13143")
    @NotNull(message = "脚本节点ID不能为空")
    private String scriptNodeId;

    @Schema(description = "脚本节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "脚本节点名称不能为空")
    private String scriptNodeName;
    
    @Schema(description = "脚本节点类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "脚本节点类型不能为空")
    private String scriptNodeType;

    @Schema(description = "脚本节点数据", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "脚本节点数据不能为空")
    private String scriptNodeData;

    @Schema(description = "脚本语言", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "脚本语言不能为空")
    private String scriptLanguage;

}

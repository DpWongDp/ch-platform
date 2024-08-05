package com.sn.platform.module.energy.controller.admin.subitemlevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分项层级配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SubitemLevelBaseVO {

    @Schema(description = "分项名称")
    private String name;

    @Schema(description = "分项编号")
    private String code;
    
    @Schema(description = "父级ID")
    private Long parentId;
    
    @Schema(description = "父级名称")
    private String parentName;

    @Schema(description = "父级编号")
    private String parentCode;

    @Schema(description = "描述(200字)")
    private String remarks;

}

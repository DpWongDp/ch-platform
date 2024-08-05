package com.sn.platform.module.energy.controller.admin.subitemlevel.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 分项层级配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SubitemLevelPageReqVO extends PageParam {

    @Schema(description = "分项名称", example = "芋艿")
    private String name;

    @Schema(description = "分项编号")
    private String code;
    
    @Schema(description = "父级分项Id")
    private Long parentId;

    @Schema(description = "父级名称", example = "张三")
    private String parentName;

    @Schema(description = "父级编号")
    private String parentCode;

    @Schema(description = "描述(200字)")
    private String remarks;

}

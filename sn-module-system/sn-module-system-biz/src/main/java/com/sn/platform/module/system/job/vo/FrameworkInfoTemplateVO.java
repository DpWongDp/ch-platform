package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 定时任务-框架信息模板vo类"
 * @date 2024/9/29
 */
@Data
@Schema(description = "定时任务-框架信息模板vo类")
public class FrameworkInfoTemplateVO {

    @Schema(description = "编号")
    private String id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "父节点编号")
    private String parentId;

    @Schema(description = "类型【集团:0;运营公司:2;园区:3】")
    private Integer type;

    @Schema(description = "排序")
    private Integer rank;

    @Schema(description = "关联编号")
    private String linkId;

    @Schema(description = "是否有子集")
    private Boolean hasChild;

    @Schema(description = "是否为本部")
    private Boolean part;

    @Schema(description = "子集")
    private List<FrameworkInfoTemplateVO> children;
}

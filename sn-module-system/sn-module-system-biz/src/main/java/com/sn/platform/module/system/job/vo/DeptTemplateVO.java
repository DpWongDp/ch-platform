package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 部门信息模板VO类
 * @date 2024/10/8
 */
@Data
@Schema(description = "定时任务-部门信息模板vo类")
public class DeptTemplateVO {

    @Schema(description = "编号")
    private String id;

    @Schema(description = "类型")
    private Integer type;

    @Schema(description = "名称")
    private String label;

    @Schema(description = "父节点编号")
    private String parentId;

    @Schema(description = "企业编号")
    private String entId;

    @Schema(description = "是否有子集")
    private Boolean hasChild;

    @Schema(description = "图片")
    private String img;

    @Schema(description = "子集")
    private List<DeptTemplateVO> children;
}

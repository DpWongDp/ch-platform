package com.sn.platform.module.system.job.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企分页模板VO类
 * @date 2024/10/9
 */
@Data
@Schema(description = "定时任务-飞企分页模板vo类")
public class PageTemplateVO {

    @Schema(description = "总量")
    private Integer total;

    @Schema(description = "容量")
    private Integer size;

    @Schema(description = "当前页")
    private Integer current;

    @Schema(description = "顺序")
    private List<String> orders;

    @Schema(description = "优化计数sql")
    private Boolean optimizeCountSql;

    @Schema(description = "搜索计数")
    private Boolean searchCount;

    @Schema(description = "最大限量")
    private Integer maxLimit;

    @Schema(description = "计数id")
    private Integer countId;

    @Schema(description = "当前页面编号")
    private Integer pages;

}

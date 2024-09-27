package com.sn.platform.module.linkage.controller.admin.scene.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场景分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LinkageScenePageReqVO extends PageParam {

    @Schema(description = "场景名称", example = "张三")
    private String name;

    @Schema(description = "场景类型（0单场景1混合场景）", example = "1")
    private Integer type;

    @Schema(description = "混合场景ids")
    private String sceneIds;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "场景有效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] sceneEffectiveTime;

    @Schema(description = "场景失效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] sceneExpiresTime;

    @Schema(description = "场景状态(0:禁用;1:启用)", example = "2")
    private int status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

    @Schema(description = "分类编号")
    private String categoryCode;

}
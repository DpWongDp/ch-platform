package com.sn.platform.module.rules.controller.admin.techniquevolume.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 生产工艺物量分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TechniqueVolumePageReqVO extends PageParam {

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "芋艿")
    private String planDetailName;

    @Schema(description = "物量名称")
    private String volume;

    @Schema(description = "物量单位")
    private String volumeUnit;

    @Schema(description = "物量类型", example = "2")
    private String volumeType;

    @Schema(description = "完成量/反馈量")
    private String feedbackVolumeTypeValue;

    @Schema(description = "剩余量")
    private String leftVolumeTypeValue;

    @Schema(description = "计划量")
    private String planVolumeTypeValue;

}

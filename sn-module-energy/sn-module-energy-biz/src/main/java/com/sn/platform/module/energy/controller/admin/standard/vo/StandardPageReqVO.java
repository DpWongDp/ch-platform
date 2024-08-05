package com.sn.platform.module.energy.controller.admin.standard.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 基准值配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StandardPageReqVO extends PageParam {

    @Schema(description = "基准名称", example = "芋艿")
    private String standardName;

    @Schema(description = "基准值")
    private Double standardValue;

    @Schema(description = "基准单位")
    private String unit;

    @Schema(description = "启用状态", example = "2")
    private int status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "时间类型", example = "2")
    private Integer timeType;

    @Schema(description = "基准值统计对象", example = "2")
    private Integer standardType;
    /**
     * 基准值类型(standard_child_type)
     */
    private Integer standardChildType;
}

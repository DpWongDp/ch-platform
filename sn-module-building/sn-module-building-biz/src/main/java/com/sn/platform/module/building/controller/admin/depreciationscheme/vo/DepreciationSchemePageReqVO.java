package com.sn.platform.module.building.controller.admin.depreciationscheme.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产折旧方案分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DepreciationSchemePageReqVO extends PageParam {

    @Schema(description = "方案名称", example = "赵六")
    private String name;

    @Schema(description = "首次折旧时间(0采购登记当月，1采购登记次月)")
    private Integer firstTimeDepreciation;

    @Schema(description = "折旧率(百分数值，默认0)")
    private BigDecimal rate;

    @Schema(description = "使用品率(使用逗号分割)")
    private String category;

    @Schema(description = "是否启用")
    private Integer enabled;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
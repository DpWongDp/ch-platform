package com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳中和CCER明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonCcerDetailPageReqVO extends PageParam {

    @Schema(description = "项目ID", example = "16307")
    private Long projectId;

    @Schema(description = "项目名称", example = "李四")
    private String projectName;

    @Schema(description = "签发时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] signTime;

    @Schema(description = "核验单位名称")
    private String verifiUnit;

    @Schema(description = "报告文件")
    private String reportFile;

    @Schema(description = "签发碳减排量")
    private BigDecimal carbon;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

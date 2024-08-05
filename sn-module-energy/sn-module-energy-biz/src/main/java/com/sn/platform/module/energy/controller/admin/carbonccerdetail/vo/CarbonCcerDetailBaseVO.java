package com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳中和CCER明细 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonCcerDetailBaseVO {

    @Schema(description = "项目ID", example = "16307")
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    @Schema(description = "项目名称", example = "李四")
    @NotEmpty(message = "项目名称不能为空")
    private String projectName;

    @Schema(description = "签发时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime signTime;

    @Schema(description = "核验单位名称")
    private String verifiUnit;

    @Schema(description = "报告文件")
    private String reportFile;

    @Schema(description = "签发碳减排量")
    private BigDecimal carbon;

}

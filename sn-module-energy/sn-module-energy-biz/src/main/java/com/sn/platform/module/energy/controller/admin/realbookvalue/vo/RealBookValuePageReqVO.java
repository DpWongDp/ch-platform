package com.sn.platform.module.energy.controller.admin.realbookvalue.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 实际产值分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RealBookValuePageReqVO extends PageParam {

    @Schema(description = "实际产值(万元,两位小数)", example = "2000.55")
    private BigDecimal bookValue;

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] statisticDate;

    @Schema(description = "备注(200字)", example = "备注信息(200字)")
    private String remark;

    @Schema(description = "区域ID", example = "6018")
    private Long locationId;

    @Schema(description = "区域名称", example = "李四")
    private String locationName;

}

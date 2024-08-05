package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "事件管理 - 事件中心-事件趋势查询")
@Data
@ToString(callSuper = true)
public class CenterOrderCountReqVO{

    @Schema(description = "统计类型")
    @NotNull
    private Integer countType;

    @Schema(description = "统计时间区间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @NotEmpty
    private LocalDateTime[] createTime;


}

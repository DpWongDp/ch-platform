package com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳交易平台分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonTradingPlatformPageReqVO extends PageParam {

    @Schema(description = "平台名称", example = "张三")
    private String name;

    @Schema(description = "运营单位名称", example = "芋艿")
    private String unitName;

    @Schema(description = "成立时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] setupTime;

    @Schema(description = "交易地址", example = "https://www.iocoder.cn")
    private String platformUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

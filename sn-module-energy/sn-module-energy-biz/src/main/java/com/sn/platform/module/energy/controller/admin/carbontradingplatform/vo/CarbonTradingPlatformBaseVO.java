package com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳交易平台 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonTradingPlatformBaseVO {

    @Schema(description = "平台名称", example = "张三")
    private String name;

    @Schema(description = "运营单位名称", example = "芋艿")
    private String unitName;

    @Schema(description = "成立时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime setupTime;

    @Schema(description = "交易地址", example = "https://www.iocoder.cn")
    private String platformUrl;

}

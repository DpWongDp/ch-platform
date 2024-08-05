package com.sn.platform.module.assets.controller.admin.tooladjusting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 计量工具校准 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ToolAdjustingBaseVO {

    @Schema(description = "计量工具id", example = "25896")
    private Long meteringToolId;

    @Schema(description = "工单编号")
    private String workCode;

    @Schema(description = "证书编号")
    private String certificateCode;

    @Schema(description = "有效日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime validTime;

    @Schema(description = "校准时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime adjustingTime;

    @Schema(description = "接收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime receiptTime;

    @Schema(description = "签发时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime signTime;

    @Schema(description = "签发人id", example = "13085")
    private Long signerId;

    @Schema(description = "签发人名称", example = "芋艿")
    private String signerName;

    @Schema(description = "校验人id", example = "2962")
    private Long verifierId;

    @Schema(description = "校验人名称", example = "王五")
    private String verifierName;

    @Schema(description = "校准人id", example = "9706")
    private Long authorizerId;

    @Schema(description = "校准人名称", example = "李四")
    private String authorizerName;

    @Schema(description = "校验报告附件url", example = "https://www.iocoder.cn")
    private String reportUrl;

    @Schema(description = "处理状态，0 待处理 1 处理中 2 已处理")
    private Integer state;

}

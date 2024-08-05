package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 计量工具创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringToolCreateReqVO extends MeteringToolBaseVO {

    @Schema(description = "证书编号")
    @NotBlank(message = "证书编号不能为空")
    @Size(max = 50, message = "证书编号长度不能超过50个字符")
    private String certificateCode;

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
    @NotNull(message = "签发人id不能为空")
    private Long signerId;

    @Schema(description = "签发人名称", example = "芋艿")
    @NotBlank(message = "签发人名称不能为空")
    private String signerName;

    @Schema(description = "校验人id", example = "2962")
    @NotNull(message = "校验人id不能为空")
    private Long verifierId;

    @Schema(description = "校验人名称", example = "王五")
    @NotBlank(message = "校验人名称不能为空")
    private String verifierName;

    @Schema(description = "校准人id", example = "9706")
    @NotNull(message = "校准人id不能为空")
    private Long authorizerId;

    @Schema(description = "校准人名称", example = "李四")
    @NotBlank(message = "校准人名称不能为空")
    private String authorizerName;

    @Schema(description = "校验报告附件url", example = "https://www.iocoder.cn")
    @NotBlank(message = "校验报告附件url不能为空")
    private String reportUrl;
}

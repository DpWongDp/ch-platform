package com.sn.platform.module.risk.controller.admin.inspectsignin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 检查人员签到 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class InspectSignInBaseVO {

    @Schema(description = "检查记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21792")
    @NotNull(message = "检查计划ID不能为空")
    private Long recordId;

    @Schema(description = "检查记录名称", example = "芋艿")
    private String recordName;

    @Schema(description = "类型(0未报到,1已签到,2请假)", example = "2")
    private Integer type;

    @Schema(description = "检查人员ID", example = "31052")
    private String inspectorId;

    @Schema(description = "检查人员姓名", example = "李四")
    private String inspectorName;

    @Schema(description = "签发人签名图片")
    private String signInPic;

    @Schema(description = "签到时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime signInTime;

}

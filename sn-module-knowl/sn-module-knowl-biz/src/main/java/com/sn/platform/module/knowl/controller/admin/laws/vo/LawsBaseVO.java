package com.sn.platform.module.knowl.controller.admin.laws.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 安全知识法规库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class LawsBaseVO {

    @Schema(description = "状态，0 失效 1生效")
    private Integer state;

    @Schema(description = "附件编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "附件编号不能为空")
    private String attachCode;

    @Schema(description = "附件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "附件名称不能为空")
    private String attachName;

    @Schema(description = "发布时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发布时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime issuedTime;

    @Schema(description = "生效时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生效时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime effectiveTime;

    @Schema(description = "发布单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发布单位不能为空")
    private String issuedUnit;

    @Schema(description = "效力级别, 0 国家法律 1 国家标准 2 部门规章", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "效力级别, 0 国家法律 1 国家标准 2 部门规章不能为空")
    private Integer potencyLevel;

    @Schema(description = "附件Url", requiredMode = Schema.RequiredMode.REQUIRED, example = "8693")
    @NotNull(message = "附件Url不能为空")
    private String fileUrl;

}

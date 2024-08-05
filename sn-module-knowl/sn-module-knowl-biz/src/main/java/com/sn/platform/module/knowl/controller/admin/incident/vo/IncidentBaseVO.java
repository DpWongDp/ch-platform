package com.sn.platform.module.knowl.controller.admin.incident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 安全知识事故案例库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class IncidentBaseVO {

    @Schema(description = "事故名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "事故名称不能为空")
    private String name;

    @Schema(description = "事故编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事故编号不能为空")
    private String code;

    @Schema(description = "发生时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发生时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime happenTime;

    @Schema(description = "事故类型(knowl_incident_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "事故类型(knowl_incident_type)不能为空")
    private Integer incidentType;

    @Schema(description = "事故等级(knowl_incident_level)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事故等级(knowl_incident_level)不能为空")
    private Integer incidentLevel;

    @Schema(description = "附件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "事故描述", requiredMode = Schema.RequiredMode.REQUIRED, example = "随便")
    @NotNull(message = "事故描述不能为空")
    private String description;

}

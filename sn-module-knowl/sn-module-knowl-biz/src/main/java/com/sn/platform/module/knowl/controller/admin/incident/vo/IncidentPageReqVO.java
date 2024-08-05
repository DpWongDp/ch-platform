package com.sn.platform.module.knowl.controller.admin.incident.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全知识事故案例库分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class IncidentPageReqVO extends PageParam {

    @Schema(description = "事故名称", example = "张三")
    private String name;

    @Schema(description = "事故编号")
    private String code;

    @Schema(description = "发生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] happenTime;

    @Schema(description = "事故类型(knowl_incident_type)", example = "2")
    private Integer incidentType;

    @Schema(description = "事故等级(knowl_incident_level)")
    private Integer incidentLevel;

    @Schema(description = "附件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "事故描述", example = "随便")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

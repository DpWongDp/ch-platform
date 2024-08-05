package com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全检查记录关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectRecordProjectBindPageReqVO extends PageParam {

    @Schema(description = "检查计划ID(risk_inspect_plan.id)", example = "9574")
    private Long planId;

    @Schema(description = "检查计划名称", example = "王五")
    private String planName;

    @Schema(description = "检查项目ID(risk_check_project.id)", example = "32404")
    private Long projectId;

    @Schema(description = "检查项目名称", example = "芋艿")
    private String projectName;

    @Schema(description = "安全检查记录ID(risk_inspect_record.id)", example = "28309")
    private Long inspectRecordId;

    @Schema(description = "安全检查记录名称", example = "赵六")
    private String inspectRecordName;

    @Schema(description = "隐患级别(0一般隐患 1严重隐患)")
    private Integer vulnerabilityLevel;

    @Schema(description = "隐患类型ID", example = "11918")
    private Long vulnerabilityTypeId;

    @Schema(description = "隐患类型名称", example = "王五")
    private String vulnerabilityTypeName;

    @Schema(description = "达到标准(200字)")
    private String standard;

    @Schema(description = "检查依据(200字)")
    private String inspectBasis;

    @Schema(description = "检查结果(1合格, 0不合格)")
    private Integer inspectResult;

    @Schema(description = "隐患问题描述(200字)", example = "你猜")
    private String description;

    @Schema(description = "整改前照片(url,json数组: ['url1', 'url2'], 空为:null or [])")
    private String beforeReform;
    
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "创建人")
    private Long creator;
    /**
     * 整改人ID
     */
    @Schema(description = "整改人ID")
    private Long reformId;
    /**
     * 整改人姓名
     */
    @Schema(description = "整改人姓名")
    private String reformName;
}

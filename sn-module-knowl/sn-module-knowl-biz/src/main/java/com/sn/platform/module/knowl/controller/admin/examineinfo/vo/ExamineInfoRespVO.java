package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 培训考试计划 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ExamineInfoRespVO extends ExamineInfoBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8181")
    private Long id;

    @Schema(description = "考核人数")
    private Long userNumber;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "实际考核人数")
    private Long realityTotal;

    @Schema(description = "合格人数")
    private Long qualifiedTotal;

    @Schema(description = "平均分")
    private BigDecimal avgNumber;

}

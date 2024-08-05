package com.sn.platform.module.knowl.controller.admin.trainpapers.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训试卷分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainPapersPageReqVO extends PageParam {

    @Schema(description = "试卷名称", example = "芋艿")
    private String name;

    @Schema(description = "试卷类型(knowl_papers_type)", example = "2")
    private Integer type;

    @Schema(description = "总分")
    private Integer total;

    @Schema(description = "启停状态(flow_status)，0停用 1启用")
    private Integer state;

    @Schema(description = "合格分")
    private Integer passTotal;

    @Schema(description = "题目内容json字符串")
    private String content;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

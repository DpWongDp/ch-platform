package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/12/8
 */
@Schema(description = "管理后台 - 考核考试状态统计VO")
@Data
public class ExamineTypeCountVO {

    @Schema(description = "待参加数量")
    private Long awaitExamine;

    @Schema(description = "已参加数量")
    private Long finishedExamine;

    @Schema(description = "缺考数量")
    private Long unfinishedExamine;
}

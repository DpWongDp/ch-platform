package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 培训计划 Excel 导出 Request VO，参数和 TrainInfoPageReqVO 是一致的")
@Data
public class TrainInfoExportReqVO {

    @Schema(description = "培训ID", example = "1")
    private Long id;
}

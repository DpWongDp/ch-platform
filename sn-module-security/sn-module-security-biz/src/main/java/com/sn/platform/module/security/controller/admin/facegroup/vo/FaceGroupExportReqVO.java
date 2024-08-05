package com.sn.platform.module.security.controller.admin.facegroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 人脸组管理 Excel 导出 Request VO，参数和 FaceGroupPageReqVO 是一致的")
@Data
public class FaceGroupExportReqVO {

    @Schema(description = "名称", example = "芋艿")
    private String name;

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "对侧返回的人脸唯一标识")
    private String indexCode;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

}

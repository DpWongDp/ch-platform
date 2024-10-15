package com.sn.platform.module.visitor.controller.admin.visitrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 访客到访记录新增/修改 Request VO")
@Data
public class VisitRecordSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5240")
    private String id;

    @Schema(description = "访客预约ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2378")
    @NotEmpty(message = "访客预约ID不能为空")
    private String appointmentId;

    @Schema(description = "通行地址")
    private String passAddress;

    @Schema(description = "通行时间")
    private LocalDateTime passTime;

}
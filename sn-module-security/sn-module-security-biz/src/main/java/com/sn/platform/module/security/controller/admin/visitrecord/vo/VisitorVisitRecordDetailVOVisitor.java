package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author LLD
 */
@Schema(description = "管理后台 - 访客到访记录 详情 VO")
@Data
public class VisitorVisitRecordDetailVOVisitor extends VisitorAppointmentRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5240")
    private String id;

    @Schema(description = "访客预约ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2378")
    private String appointmentId;

    @Schema(description = "通行地址")
    private String passAddress;

    @Schema(description = "通行时间")
    private LocalDateTime passTime;

    @Schema(description = "通行方式")
    private Integer type;
}
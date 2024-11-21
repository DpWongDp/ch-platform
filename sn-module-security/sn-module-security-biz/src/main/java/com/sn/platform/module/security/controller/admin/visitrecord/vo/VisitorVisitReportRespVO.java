package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "按租户统计预约和到访响应类")
public class VisitorVisitReportRespVO {

    @Schema(description = "时间节点")
    private String time;

    @Schema(description = "预约数")
    private Integer appointment;

    @Schema(description = "到访数")
    private Integer visit;

    public static VisitorVisitReportRespVO of(String time){
        return VisitorVisitReportRespVO.builder()
                .time(time)
                .appointment(0)
                .visit(0).build();
    }
}
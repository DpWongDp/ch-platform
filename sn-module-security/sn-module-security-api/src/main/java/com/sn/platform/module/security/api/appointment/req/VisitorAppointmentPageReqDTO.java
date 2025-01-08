package com.sn.platform.module.security.api.appointment.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客记录分页request DTO
 * @date 2025/1/7
 */
@Data
@Builder
public class VisitorAppointmentPageReqDTO {

    @Schema(description = "当前页码")
    private Integer pageNo;

    @Schema(description = "记录条数")
    private Integer pageSize;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "预约状态")
    private Integer state;

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "访客姓名")
    private String name;

}

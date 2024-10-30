package com.sn.platform.module.security.controller.admin.appointmentfollow.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 预约随访人员新增/修改 Request VO")
@Data
public class VisitorAppointmentFollowSaveReqVO {

    @Schema(description = "主键ID", example = "4640")
    private String id;

    @Schema(description = "访客预约ID", example = "31127")
    private String appointmentId;

    @Schema(description = "访客姓名", example = "芋艿")
    @NotEmpty(message = "访客姓名不能为空")
    private String name;

    @Schema(description = "访客电话")
    @NotEmpty(message = "访客电话不能为空")
    private String phone;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    @NotNull(message = "证件类型不能为空")
    private Integer certificateType;

    @Schema(description = "证件号码")
    @NotEmpty(message = "证件号码不能为空")
    private String certificateCode;

}
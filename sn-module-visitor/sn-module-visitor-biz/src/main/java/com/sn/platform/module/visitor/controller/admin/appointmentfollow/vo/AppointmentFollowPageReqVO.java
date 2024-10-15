package com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 预约随访人员分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AppointmentFollowPageReqVO extends PageParam {

    @Schema(description = "访客预约ID", example = "31127")
    private String appointmentId;

    @Schema(description = "访客姓名", example = "芋艿")
    private String name;

    @Schema(description = "访客电话")
    private String phone;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    private Integer certificateType;

    @Schema(description = "证件号码")
    private String certificateCode;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
package com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 预约随访人员 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AppointmentFollowRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4640")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "访客预约ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31127")
    @ExcelProperty("访客预约ID")
    private String appointmentId;

    @Schema(description = "访客姓名", example = "芋艿")
    @ExcelProperty("访客姓名")
    private String name;

    @Schema(description = "访客电话")
    @ExcelProperty("访客电话")
    private String phone;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    @ExcelProperty("访客照片")
    private String imageUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    @ExcelProperty("证件类型，详见字典(visitor_certificate_type)")
    private Integer certificateType;

    @Schema(description = "证件号码")
    @ExcelProperty("证件号码")
    private String certificateCode;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
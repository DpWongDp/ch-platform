package com.sn.platform.module.visitor.controller.admin.appointment.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 访客预约分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AppointmentPageReqVO extends PageParam {

    @Schema(description = "预约编号")
    private String code;

    @Schema(description = "访客姓名", example = "李四")
    private String name;

    @Schema(description = "访客电话")
    private String phone;

    @Schema(description = "所在公司")
    private String company;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "二维码图片地址", example = "https://www.iocoder.cn")
    private String qrcodeUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    private Integer certificateType;

    @Schema(description = "证件号码")
    private String certificateCode;

    @Schema(description = "车牌号码")
    private String licenseNumber;

    @Schema(description = "随访人数")
    private Integer followQuality;

    @Schema(description = "被访人姓名", example = "王五")
    private String passivityName;

    @Schema(description = "被访人电话")
    private String passivityPhone;

    @Schema(description = "来访事由，详见字典(visitor_reason_type)", example = "1")
    private Integer reasonType;

    @Schema(description = "来访地址")
    private String address;

    @Schema(description = "预约到访时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] passivityTime;

    @Schema(description = "预约状态，详见字典(visitor_appointment_state)")
    private Integer state;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
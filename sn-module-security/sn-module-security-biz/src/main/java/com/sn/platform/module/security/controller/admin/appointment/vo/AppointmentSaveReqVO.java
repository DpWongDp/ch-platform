package com.sn.platform.module.security.controller.admin.appointment.vo;

import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 访客预约新增/修改 Request VO")
@Data
public class AppointmentSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13327")
    private String id;

    @Schema(description = "预约编号")
    private String code;

    @Schema(description = "访客姓名", example = "李四")
    @NotBlank(message = "访客姓名不能为空")
    private String name;

    @Schema(description = "访客电话")
    @NotBlank(message = "访客电话不能为空")
    private String phone;

    @Schema(description = "所在公司")
    private String company;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "二维码图片地址", example = "https://www.iocoder.cn")
    private String qrcodeUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    @NotNull(message = "证件类型不能为空")
    private Integer certificateType;

    @Schema(description = "证件号码")
    @NotBlank(message = "证件号码不能为空")
    private String certificateCode;

    @Schema(description = "车牌号码")
    private String licenseNumber;

    @Schema(description = "随访人数")
    private Integer followQuality;

    @Schema(description = "被访人姓名", example = "王五")
    @NotBlank(message = "被访人姓名不能为空")
    private String passivityName;

    @Schema(description = "被访人电话")
    @NotBlank(message = "被访人电话不能为空")
    private String passivityPhone;

    @Schema(description = "来访事由，详见字典(visitor_reason_type)", example = "1")
    @NotNull(message = "来访事由不能为空")
    private Integer reasonType;

    @Schema(description = "来访地址")
    @NotBlank(message = "来访地址不能为空")
    private String address;

    @Schema(description = "预约到访时间")
    @NotNull(message = "预约到访时间不能为空")
    private LocalDateTime passivityTime;

    @Schema(description = "预约状态，详见字典(visitor_appointment_state)")
    private Integer state;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "随访人员列表")
    private List<VisitorAppointmentFollowSaveReqVO> follows;

}
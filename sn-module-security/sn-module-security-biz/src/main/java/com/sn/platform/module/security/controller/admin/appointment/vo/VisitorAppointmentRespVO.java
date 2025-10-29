package com.sn.platform.module.security.controller.admin.appointment.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 访客预约 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VisitorAppointmentRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13327")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "预约编号")
    @ExcelProperty("预约编号")
    private String code;

    @Schema(description = "访客姓名", example = "李四")
    @ExcelProperty("访客姓名")
    private String name;

    @Schema(description = "访客电话")
    @ExcelProperty("访客电话")
    private String phone;

    @Schema(description = "所在公司")
    @ExcelProperty("所在公司")
    private String company;

    @Schema(description = "访客照片", example = "https://www.iocoder.cn")
    @ExcelProperty("访客照片")
    private String imageUrl;

    @Schema(description = "二维码图片地址", example = "https://www.iocoder.cn")
    @ExcelProperty("二维码图片地址")
    private String qrcodeUrl;

    @Schema(description = "证件类型，详见字典(visitor_certificate_type)", example = "1")
    @ExcelProperty("证件类型，详见字典(visitor_certificate_type)")
    private Integer certificateType;

    @Schema(description = "证件号码")
    @ExcelProperty("证件号码")
    private String certificateCode;

    @Schema(description = "车牌号码")
    @ExcelProperty("车牌号码")
    private String licenseNumber;

    @Schema(description = "随访人数")
    @ExcelProperty("随访人数")
    private Integer followQuality;

    @Schema(description = "被访人姓名", example = "王五")
    @ExcelProperty("被访人姓名")
    private String passivityName;

    @Schema(description = "被访人电话")
    @ExcelProperty("被访人电话")
    private String passivityPhone;

    @Schema(description = "来访事由，详见字典(visitor_reason_type)", example = "1")
    @ExcelProperty("来访事由，详见字典(visitor_reason_type)")
    private Integer reasonType;

    @Schema(description = "来访地址")
    @ExcelProperty("来访地址")
    private String address;

    @Schema(description = "预约到访时间")
    @ExcelProperty("预约到访时间")
    private LocalDateTime passivityTime;

    @Schema(description = "预约状态，详见字典(visitor_appointment_state)")
    @ExcelProperty("预约状态，详见字典(visitor_appointment_state)")
    private Integer state;

    @Schema(description = "流程实例ID")
    @ExcelIgnore
    private String instanceId;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "数据来源，详见字典(visitor_source_type)", example = "0")
    @ExcelProperty("数据来源，详见字典(visitor_source_type)")
    private Integer sourceType;
}
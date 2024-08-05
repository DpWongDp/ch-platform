package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 报修工单管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairOrderPageReqVO extends PageParam {

    @Schema(description = "工单单号")
    private String caseNo;

    @Schema(description = "报修类型", example = "1")
    private Integer repairType;

    @Schema(description = "报修人员", example = "5531")
    private Integer repairUserId;

    @Schema(description = "报修时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] repairTime;

    @Schema(description = "报修人电话")
    private String repairUserPhone;

    @Schema(description = "报修设备id", example = "25834")
    private Integer repairDeviceId;

    @Schema(description = "故障详情描述")
    private String repairTitle;

    @Schema(description = "工单状态：0.待受理 1.已受理 2.已派单 3.已接单 4.维修中 5.已修复 6.结单 7.撤销", example = "1")
    private String orderStatus;

    @Schema(description = "故障照片")
    private String repairImages;

    @Schema(description = "工单来源: 1 电话客服  2 日常巡检  3 移动APP")
    private String orderSource;

    @Schema(description = "维修人员")
    private String repairPersonnel;

    @Schema(description = "维修完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] finishedTime;
    @Schema(description = "维修完的照片")
    private String finishedImages;

    @Schema(description = "维修完成的描述")
    private String finishedRemarks;
    @Schema(description = "故障详细位置")
    private String address;

    @Schema(description = "故障所在区域", example = "6539")
    private String deviceLocationId;

    @Schema(description = "返修原因", example = "不香")
    private String reworkingReason;

    @Schema(description = "设备ID", example = "12100")
    private String deviceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "bpm工单编号", example = "15104")
    private String instanceId;

}

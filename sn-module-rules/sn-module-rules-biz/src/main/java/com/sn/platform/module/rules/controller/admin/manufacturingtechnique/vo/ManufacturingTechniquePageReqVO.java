package com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - MES生产工艺分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ManufacturingTechniquePageReqVO extends PageParam {

    @Schema(description = "工程编号")
    private String code;

    @Schema(description = "工程名称", example = "芋艿")
    private String name;

    @Schema(description = "工程种类")
    private String projectCategoryCode;

    @Schema(description = "经营订单编号")
    private String orderCode;

    @Schema(description = "经营订单名称", example = "赵六")
    private String orderName;

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "张三")
    private String planDetailName;

    @Schema(description = "计划审核状态", example = "2")
    private String approvalStatus;

    @Schema(description = "计划执行状态", example = "1")
    private String planDetailStatus;

    @Schema(description = "机位号")
    private String seatCode;

    @Schema(description = "管段号")
    private String pipeCode;

    @Schema(description = "管节号")
    private String pipeJointCode;

    @Schema(description = "关联工序")
    private String projectTechnology;

    @Schema(description = "关联设备id（多个）", example = "15792")
    private String correlationDeviceId;

    @Schema(description = "关联设备名称", example = "李四")
    private String correlationDeviceName;

    @Schema(description = "设备属性id", example = "5284")
    private String deviceId;

    @Schema(description = "属性标识符")
    private String attributeCode;

    @Schema(description = "属性名称", example = "王五")
    private String attributeName;

    @Schema(description = "数据类型", example = "1")
    private String deviceDataType;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "属性值")
    private String attribute;

    @Schema(description = "计划开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "计划完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "实际开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] respStartTime;

    @Schema(description = "实际完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] respEndTime;

    @Schema(description = "周期（天）")
    private Integer cycle;

    @Schema(description = "责任人", example = "赵六")
    private String respUserName;

    @Schema(description = "责任部门")
    private String responsibleDept;

    @Schema(description = "计划物量")
    private String volume;

    @Schema(description = "计划物量单位")
    private String volumeUnit;

    @Schema(description = "计划物量类型", example = "1")
    private String volumeType;

    @Schema(description = "是否主物量")
    private String mainVolumeFlag;

    @Schema(description = "反馈完成物量")
    private String feedbackVolume;

    @Schema(description = "反馈完成物量单位")
    private String feedbackVolumeUnit;

    @Schema(description = "反馈完成物量类型", example = "2")
    private String feedbackVolumeType;

    @Schema(description = "反馈完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] feedbackTime;

    @Schema(description = "完成人", example = "李四")
    private String feedbackUserName;

    @Schema(description = "剩余待反馈物量")
    private String leftVolume;

    @Schema(description = "剩余待反馈物量单位")
    private String leftVolumeUnit;

    @Schema(description = "剩余待反馈物量类型", example = "2")
    private String leftVolumeType;

}

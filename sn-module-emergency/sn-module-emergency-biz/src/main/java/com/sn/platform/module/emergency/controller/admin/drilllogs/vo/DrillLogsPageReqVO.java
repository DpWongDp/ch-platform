package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急演练记录管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DrillLogsPageReqVO extends PageParam {

    @Schema(description = "应急演练计划id", example = "20502")
    private String emergencyDrilId;
    @Schema(description = "应急演练计划名字", example = "20502")
    private String emergencyDrilName;
    @Schema(description = "演练计划(emergency_dril_logs_type) 0 未演练,1 演练", example = "2")
    private Integer emergencyDrilLogsType;

    @Schema(description = "实际演练时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] realityTime;

    @Schema(description = "演练地点")
    private String emergencyDrilLocation;

    @Schema(description = "演练人数")
    private Long emergencyDrilNum;

    @Schema(description = "演练内容")
    private String emergencyDrilContent;

    @Schema(description = "演练日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] emergencyDrilTime;

    @Schema(description = "演练照片上传id列表")
    private String emergencyDrilPicture;

    @Schema(description = "演练评估上传文件列表")
    private String emergencyDrilFile;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "id")
    private Long id;
}

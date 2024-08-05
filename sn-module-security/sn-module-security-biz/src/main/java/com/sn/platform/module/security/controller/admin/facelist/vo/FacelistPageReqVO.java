package com.sn.platform.module.security.controller.admin.facelist.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 人脸列分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FacelistPageReqVO extends PageParam {

    @Schema(description = "布控名称", example = "张三")
    private String name;

    @Schema(description = "任务类型", example = "2")
    private String taskType;

    @Schema(description = "黑/白名单组", example = "1")
    private Integer groupType;

    @Schema(description = "相似度(0-100)")
    private String similarity;

    @Schema(description = "告警级别")
    private String alarmLevel;

    @Schema(description = "告警类型", example = "2")
    private String alarmType;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "修改人")
    private String updateBy;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "黑/白名单组id", example = "25923")
    private String groupId;

    @Schema(description = "布控开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "布控结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "返回的人脸分组的唯一标识")
    private String indexCode;

    @Schema(description = "工号")
    private String jobNo;

    @Schema(description = "人脸组布控和摄像头关联关系")
    private String deployDeviceRelations;

}

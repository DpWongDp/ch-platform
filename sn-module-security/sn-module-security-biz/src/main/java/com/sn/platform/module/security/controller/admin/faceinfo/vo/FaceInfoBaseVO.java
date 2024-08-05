package com.sn.platform.module.security.controller.admin.faceinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 人脸信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class FaceInfoBaseVO {

    @Schema(description = "布控名称", example = "王五")
    private String name;

    @Schema(description = "任务类型", example = "1")
    private String taskType;

    @Schema(description = "人员信息id", example = "7595")
    private String personnelId;

    @Schema(description = "相似度(0-100)")
    private String similarity;

    @Schema(description = "告警级别")
    private String alarmLevel;

    @Schema(description = "告警类型", example = "1")
    private String alarmType;

    @Schema(description = "所属人脸组ID", example = "2854")
    private String listId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "黑名单组/白名单组", example = "1")
    private Integer groupType;

    @Schema(description = "布控开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "布控结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

}

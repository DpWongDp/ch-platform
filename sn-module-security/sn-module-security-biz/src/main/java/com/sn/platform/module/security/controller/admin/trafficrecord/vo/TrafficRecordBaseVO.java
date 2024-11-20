package com.sn.platform.module.security.controller.admin.trafficrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 通行记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrafficRecordBaseVO {

    @Schema(description = "事件名称", example = "芋艿")
    private String eventName;

    @Schema(description = "事件时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime eventTime;

    @Schema(description = "通行位置")
    private String crossPlace;

    @Schema(description = "门禁点位置", example = "王五")
    private String doorName;

    @Schema(description = "人员名称", example = "王五")
    private String personName;

    @Schema(description = "事件日期")
    private String eventDate;

    @Schema(description = "人员类型", example = "2")
    private Integer userType;

    @Schema(description = "进出类型（0出 1进）", example = "1")
    private Integer inAndOutType;

    @Schema(description = "抓拍图片url")
    private String picUri;

    @Schema(description = "所属部门")
    private String personDept;
    /**
     * 事件时间
     */
    private LocalDateTime receiveTime;

    @Schema(description = "设备Id")
    private String deviceId;

    @Schema(description = "所属部门ID")
    private String personDeptId;

    @Schema(description = "门禁点编码")
    private String doorIndexCode;

    private String logId;
}

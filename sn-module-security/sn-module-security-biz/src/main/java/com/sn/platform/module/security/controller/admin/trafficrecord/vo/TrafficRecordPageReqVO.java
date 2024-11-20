package com.sn.platform.module.security.controller.admin.trafficrecord.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 通行记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrafficRecordPageReqVO extends PageParam {

    @Schema(description = "事件名称", example = "芋艿")
    private String eventName;

    @Schema(description = "事件时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] eventTime;

    @Schema(description = "通行位置")
    private String crossPlace;

    @Schema(description = "门禁点位置", example = "王五")
    private String doorName;

    @Schema(description = "人员名称", example = "王五")
    private String personName;

    @Schema(description = "事件日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] eventDate;

    @Schema(description = "人员类型", example = "2")
    private Integer userType;

    @Schema(description = "进出类型（0出 1进）", example = "1")
    private Integer inAndOutType;

    @Schema(description = "抓拍图片url")
    private String picUri;

    @Schema(description = "所属部门")
    private String personDept;

    @Schema(description = "接收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] receiveTime;

    @Schema(description = "设备id")
    private String deviceId;

    @Schema(description = "所属部门id")
    private String personDeptId;

    @Schema(description = "滚动id")
    String scrollId;

}

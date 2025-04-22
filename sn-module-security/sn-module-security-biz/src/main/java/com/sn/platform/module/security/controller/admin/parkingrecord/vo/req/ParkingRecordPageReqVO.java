package com.sn.platform.module.security.controller.admin.parkingrecord.vo.req;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 停车场过车记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ParkingRecordPageReqVO extends PageParam {

    @Schema(description = "停车场名称", example = "李四")
    private String parkName;

    @Schema(description = "停车场编号")
    private String parkCode;

    @Schema(description = "车牌号")
    private String carNumber;

    @Schema(description = "车辆类型/停车类型(0:月保车辆;1:临时车辆)", example = "1")
    private Integer carType;

    @Schema(description = "进出类型(0:出;1:进)",example = "1")
    private Integer accessType;

    @Schema(description = "通行道闸编号")
    private String channelNumber;

    @Schema(description = "入场时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] inTime;

    @Schema(description = "入场图片路径")
    private String inCarPhoto;

    @Schema(description = "入场通行位置")
    private String inAccessLocation;

    @Schema(description = "出场时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] outTime;

    @Schema(description = "出场图片路径")
    private String outCarPhoto;

    @Schema(description = "出场通行位置")
    private String outAccessLocation;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 过车记录标准形式分页Response VO(业务需要的数据结构)
 * @date 2024/11/13
 */
@Data
@Builder
@Schema(description = "过车记录标准形式分页响应对象")
public class ParkingRecordStandardPageRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20689")
    private String id;

    @Schema(description = "停车场名称", example = "李四")
    private String parkName;

    @Schema(description = "停车场编号")
    private String parkCode;

    @Schema(description = "车牌号")
    private String carNumber;

    @Schema(description = "停车类型(0:月保车辆;1:临时车辆)", example = "1")
    private Integer carType;

    @Schema(description = "通行位置")
    private String accessLocation;

    @Schema(description = "入场时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime inTime;

    @Schema(description = "入场照片")
    private String inCarPhoto;

    @Schema(description = "通行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime outTime;

    @Schema(description = "出场照片")
    private String outCarPhoto;

    @Schema(description = "停车时长(xx小时xx分钟)")
    private String duration;

    @Schema(description = "状态(0:出;1:进)",example = "1")
    private Integer accessType;

    /**
     * 入场卡口相机通道编码
     */
    private String enterItcDevChnid;

    /**
     * 出场卡口相机通道编码
     */
    private String exitItcDevChnid;

    /**
     * 通道名称
     * */
    private String channelName;
}

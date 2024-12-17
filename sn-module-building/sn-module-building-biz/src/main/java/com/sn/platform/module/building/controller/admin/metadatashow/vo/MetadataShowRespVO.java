package com.sn.platform.module.building.controller.admin.metadatashow.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 信息发布节目 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MetadataShowRespVO {

    @Schema(description = "节目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27150")
    @ExcelProperty("节目ID")
    private String id;

    @Schema(description = "节目名称", example = "赵六")
    @ExcelProperty("节目名称")
    private String name;

    @Schema(description = "节目类型（1：轮播节目，2：插播节目）", example = "1")
    @ExcelProperty("节目类型（1：轮播节目，2：插播节目）")
    private Integer type;

    @Schema(description = "节目状态（0：待审核，1：待发布，2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）")
    @ExcelProperty("节目状态（0：待审核，1：待发布，2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）")
    private Integer dataState;

    @Schema(description = "副本状态（2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）")
    @ExcelProperty("副本状态（2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）")
    private Integer replicatedState;

    @Schema(description = "是否播放中（0：否，1：是）")
    @ExcelProperty("是否播放中（0：否，1：是）")
    private Integer playing;

    @Schema(description = "节目封面")
    @ExcelProperty("节目封面")
    private String cover;

    @Schema(description = "最后一次发布的终端SN列表")
    @ExcelProperty("最后一次发布的终端SN列表")
    private String terminalSns;

    @Schema(description = "设备名称")
    @ExcelProperty("设备名称")
    private String deviceNames;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime updateTime;
}
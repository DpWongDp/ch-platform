package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 事件类型-海康事件编码映射分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventToHikPageReqVO extends PageParam {

    @Schema(description = "平台编码")
    private String code;

    @Schema(description = "海康编码")
    private String hikCode;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "装换类型", example = "1")
    private Integer changeType;

    @Schema(description = "细化告警类别", example = "2")
    private Integer alarmType;

    @Schema(description = "宏观告警类型", example = "1")
    private Integer orderType;

    @Schema(description = "处理状态 0停用 1启用", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "是否接收（0否 1是）")
    private Integer isReceive;

}

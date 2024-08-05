package com.sn.platform.module.maintenance.controller.admin.rotatype.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 班次类型管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RotaTypePageReqVO extends PageParam {

    public static final String FORMAT_HOUR_MINUTE = "HH:mm";
    @Schema(description = "班次名字", example = "张三")
    private String name;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_HOUR_MINUTE)
    private String startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_HOUR_MINUTE)
    private String endTime;

    @Schema(description = "是否启用(0:不启用,1:启用)")
    private Byte isEnable;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "编辑时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] updateTime;
}

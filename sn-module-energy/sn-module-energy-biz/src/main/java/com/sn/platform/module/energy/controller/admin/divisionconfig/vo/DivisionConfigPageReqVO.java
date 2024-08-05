package com.sn.platform.module.energy.controller.admin.divisionconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产值录入管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DivisionConfigPageReqVO extends PageParam {

    @Schema(description = "产值")
    private Double divisionValue;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "统计时间")
    private String statisticsTime;
    @Schema(description = "转换时间(yyyy-MM)")
    private String convertTime;
    @Schema(description = "区域id", example = "299")
    private Long spaceId;

    @Schema(description = "启用状态(0禁用，1启动)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "开始时间(LocalDateTime)")
    private LocalDateTime startLocalTime;
    @Schema(description = "结束时间(LocalDateTime)")
    private LocalDateTime endLocalTime;
    @Schema(description = "能源类型", example = "1")
    private Integer type;
    @Schema(description = "查询类型1:产品,2:设备", example = "1")
    private Integer proType;
    @Schema(description = "设备id", example = "1")
    private Long deviceId;
    @Schema(description = "配置选项id(如区域id,设备id)", example = "6443")
    private Long configId;
}

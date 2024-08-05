package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳数据配置关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonDataConfigurationPageReqVO extends PageParam {

    @Schema(description = "适用时间")
    @JSONField(format = "yyyy-MM")
    @JsonFormat(pattern = "yyyy-MM", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM")
    private Date appliyTime;

    @Schema(description = "能源名称", example = "赵六")
    private String name;

    @Schema(description = "拆标准煤")
    private String standardCoal;

    @Schema(description = "碳排因子（二氧化碳）")
    private String carbonDioxide;

    @Schema(description = "碳排系数")
    private String carbonCoefficient;

    @Schema(description = "启停状态(0关闭,1启动)", example = "1")
    private Integer status;

    @Schema(description = "能源类型(1水表,2电表,3.气表)", example = "2")
    private Integer type;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;
    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}

package com.sn.platform.module.building.controller.admin.detachbill.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产安装拆卸管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DetachBillPageReqVO extends PageParam {

    @Schema(description = "安装编号")
    private String installNumber;

    @Schema(description = "安装类型", example = "2")
    private Long installType;

    @Schema(description = "资产数量")
    private Integer numbers;

    @Schema(description = "安装日期(拆卸日期)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] storeTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Integer type;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "登记人")
    private Long creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
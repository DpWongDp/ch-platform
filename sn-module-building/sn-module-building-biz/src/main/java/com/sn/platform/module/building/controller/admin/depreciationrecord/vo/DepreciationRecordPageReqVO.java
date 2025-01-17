package com.sn.platform.module.building.controller.admin.depreciationrecord.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产折旧处置记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DepreciationRecordPageReqVO extends PageParam {

    @Schema(description = "处置单编号")
    private String code;

    @Schema(description = "处置金额")
    private BigDecimal total;

    @Schema(description = "处置原因", example = "不香")
    private String reason;

    @Schema(description = "登记人")
    private Long registrant;

    @Schema(description = "登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] registerTime;

    @Schema(description = "状态(0待审批,1审批通过,2审批驳回)", example = "1")
    private Integer status;

    @Schema(description = "审批人ID")
    private Long approver;

    @Schema(description = "审批人姓名", example = "芋艿")
    private String approverName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] approveTime;
}
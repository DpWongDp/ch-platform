package com.sn.platform.module.building.controller.admin.accountback.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产归还分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccountBackPageReqVO extends PageParam {

    @Schema(description = "借调编码")
    private String code;

    @Schema(description = "关联借调单", example = "5098")
    private String lendId;

    @Schema(description = "资产数量")
    private Long total;

    @Schema(description = "登记人ID")
    private Long registrant;

    @Schema(description = "登记人", example = "张三")
    private String registrantName;

    @Schema(description = "登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] registrationTime;

    @Schema(description = "接收人ID")
    private Long recipient;

    @Schema(description = "接收人", example = "李四")
    private String recipientName;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
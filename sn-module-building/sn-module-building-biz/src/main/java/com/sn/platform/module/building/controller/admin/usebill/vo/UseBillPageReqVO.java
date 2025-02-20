package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产领用退库管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class UseBillPageReqVO extends PageParam {

    @Schema(description = "领用编号")
    private String useNumber;

    /**
     * 领用人/退库人id
     */
    @Schema(description = "领用人/退库人id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long useUserId;
    /**
     * 登记人
     */
    @Schema(description = "登记人", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long creator;
    /**
     * 领用人/退库人名字
     */
    @Schema(description = "领用人/退库人名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useUserName;
    /**
     * 资产数量
     */
    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer numbers;

    @Schema(description = "bpm编号", example = "1")
    private String instanceId;

    @Schema(description = "领用日期(退库日期)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] useTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "2")
    private Integer type;

    @Schema(description = "类型(参考枚举use_bill_order_status)", example = "2")
    private Integer status;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "bpm任务编号")
    private String procTaskId;

}
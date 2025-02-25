package com.sn.platform.module.building.controller.admin.scrapbill.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产报废报丢转移管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScrapBillPageReqVO extends PageParam {

    @Schema(description = "报废/报丢/转移编号")
    private String useNumber;

    @Schema(description = "登记类型", example = "2")
    private Long scrapType;

    @Schema(description = "资产数量")
    private Integer numbers;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Integer type;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private List<Integer> typeList;

    @Schema(description = "bpm编号", example = "1")
    private String instanceId;

    @Schema(description = "情况说明")
    private String remarks;

    @Schema(description = "登记人")
    private Long creator;

    @Schema(description = "工单状态")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
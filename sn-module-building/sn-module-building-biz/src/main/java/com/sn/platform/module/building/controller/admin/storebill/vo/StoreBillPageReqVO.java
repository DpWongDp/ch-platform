package com.sn.platform.module.building.controller.admin.storebill.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产入库出库管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StoreBillPageReqVO extends PageParam {

    @Schema(description = "出入库单号")
    private String storeNumber;

    @Schema(description = "出入库类型", example = "1")
    private Integer storageType;

    @Schema(description = "出入库仓库id", example = "5961")
    private Long storageStoreId;

    @Schema(description = "出入库仓库id", example = "王五")
    private String storageStoreName;

    @Schema(description = "领用单号/借调单号", example = "1")
    private String useBillCode;

    @Schema(description = "出入库时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] storeTime;

    @Schema(description = "类型(参考枚举property_use_type)", example = "1")
    private Integer type;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "经办人", example = "1")
    private Long creator;

}
package com.sn.platform.module.building.controller.admin.depreciationdetail.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产折旧明细记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DepreciationDetailPageReqVO extends PageParam {

    @Schema(description = "资产处置编号")
    private String code;

    @Schema(description = "资产ID", example = "8237")
    private Long accountId;

    @Schema(description = "资产编号")
    private String accountCode;

    @Schema(description = "资产名称", example = "芋艿")
    private String accountName;

    @Schema(description = "资产品类ID", example = "20555")
    private Long accountCategoryId;

    @Schema(description = "资产品类名称", example = "王五")
    private String accountCategoryName;

    @Schema(description = "部门ID", example = "25622")
    private String deptId;

    @Schema(description = "部门名称", example = "王五")
    private String deptName;

    @Schema(description = "折旧类型(0每月折旧，1处置折旧)", example = "1")
    private Integer type;

    @Schema(description = "位置ID", example = "1634")
    private Long spaceId;

    @Schema(description = "位置", example = "张三")
    private String spaceName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格型号")
    private String specificationModel;

    @Schema(description = "最低残值")
    private BigDecimal lowerValue;

    @Schema(description = "折旧额")
    private BigDecimal depreciationValue;

    @Schema(description = "月折旧率")
    private BigDecimal rate;

    @Schema(description = "残值")
    private BigDecimal residualValue;

    @Schema(description = "已使用时长(月)")
    private Integer usageMonth;

    @Schema(description = "折旧时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] depreciationTime;

    @Schema(description = "原总值")
    private BigDecimal originalValue;

    @Schema(description = "上次残值")
    private BigDecimal latestValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "剩余使用时长(月)")
    private Integer remainingMonths;

}
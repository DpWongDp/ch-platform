package com.sn.platform.module.building.controller.admin.rcategoryconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产品类管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RcategoryConfigPageReqVO extends PageParam {

    @Schema(description = "品类编号")
    private String rcategoryCode;

    @Schema(description = "品类名称", example = "赵六")
    private String rcategoryName;

    @Schema(description = "资产名称", example = "李四")
    private String propertyName;

    @Schema(description = "资产类型id", example = "9686")
    private Long typeId;

    @Schema(description = "资产类型名字", example = "赵六")
    private String typeName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格型号")
    private String specificationModel;

    @Schema(description = "安全库存上限")
    private Integer inventoryUpLimit;

    @Schema(description = "安全库存下限")
    private Integer inventoryLowerLimit;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "是否有折旧方案(0:否;1:是)")
    private Integer hasDepreciationScheme;

}
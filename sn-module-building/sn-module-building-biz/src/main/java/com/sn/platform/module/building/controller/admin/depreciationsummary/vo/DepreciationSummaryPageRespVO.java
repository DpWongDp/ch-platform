package com.sn.platform.module.building.controller.admin.depreciationsummary.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author laona
 * @since 2025/1/6
 */
@Data
@ExcelIgnoreUnannotated
public class DepreciationSummaryPageRespVO extends PageParam implements Serializable {
    @Serial
    private static final long serialVersionUID = -2847094900732883047L;
    /**
     * 资产品类ID
     */
    @Schema(description = "资产品类ID")
    // @ExcelProperty("资产品类ID")
    private Long categoryId;
    /**
     * 资产品类
     */
    @Schema(description = "资产品类")
    @ExcelProperty("资产品类")
    private String categoryName;
    /**
     * 资产数量
     */
    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private BigDecimal accountNum;
    /**
     * 原总值
     */
    @Schema(description = "原总值")
    @ExcelProperty("原总值")
    private BigDecimal totalOriginValue;
    /**
     * 累计折旧额
     */
    @Schema(description = "累计折旧额")
    @ExcelProperty("累计折旧额")
    private BigDecimal totalDepreciationValue;
    /**
     * 总残值
     */
    @Schema(description = "总残值")
    @ExcelProperty("总残值")
    private BigDecimal totalResidual;

    public static DepreciationSummaryPageRespVO of() {
        return new DepreciationSummaryPageRespVO();
    }

    public static DepreciationSummaryPageRespVO ofWithDefault(Long id, String name) {
        DepreciationSummaryPageRespVO result = DepreciationSummaryPageRespVO.of();
        result.setCategoryId(id);
        result.setCategoryName(name);
        result.setAccountNum(BigDecimal.ZERO);
        result.setTotalOriginValue(BigDecimal.ZERO);
        result.setTotalDepreciationValue(BigDecimal.ZERO);
        result.setTotalResidual(BigDecimal.ZERO);
        return result;
    }
}

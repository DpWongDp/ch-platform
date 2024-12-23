package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 能耗对比 Excel VO
 *
 * @author 广西文船
 */
@Data
public class MeteringComparisonReqVO {

    @Schema(description = "统计周期类型")
    private String dateType;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "位置编码")
    private List<List<String>> localIds;

    @Schema(description = "对比类型(1.电,2水,3气)")
    private Integer type;

    @Schema(description = "对比的产品编号")
    private String productsCode;
}

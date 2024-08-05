package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2024/1/16 14:22
 */
@Data
@ToString(callSuper = true)
public class GasRankDataRespVO {

    @Schema(description = "结果")
    private Map<String, List<BigDecimal>> chartdata;

    @Schema(description = "x")
    private List<String> xData;

}

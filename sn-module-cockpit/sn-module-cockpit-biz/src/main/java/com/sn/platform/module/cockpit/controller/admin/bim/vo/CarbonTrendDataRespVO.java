package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2024/1/16 14:22
 */
@Data
@ToString(callSuper = true)
public class CarbonTrendDataRespVO {

    @Schema(description = "结果")
    private CarbonTrendDataYRespVO data;

    @Schema(description = "x")
    private List<String> xData;
}

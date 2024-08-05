package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author lg
 * @description
 * @date 2024/1/17 14:22
 */
@Data
@ToString(callSuper = true)
public class EmergencyMiddleInfoRespVO {
    @Schema(description = "左上数量")
    private String leftTopAreaNum;
    @Schema(description = "类型名字")
    private String leftTopAreaName;
    @Schema(description = "左下数量")
    private String leftBotAreaNum;

    private String leftBotAreaUnit;
    @Schema(description = "类型名字")
    private String leftBotAreaName;
    private List<MiddleInfoRespVO> data;
}

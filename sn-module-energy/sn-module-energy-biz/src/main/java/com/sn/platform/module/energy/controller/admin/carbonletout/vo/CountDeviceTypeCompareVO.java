package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 报表- 统计碳排放设备类型
 * @author LLD
 * @date 2024/5/20
 */
@Data
public class CountDeviceTypeCompareVO {

    @Schema(description = "字典值")
    private String dictValue;

    @Schema(description = "字典描述")
    private String dictLabel;

    @Schema(description = "本期碳排值值")
    private BigDecimal thisCarbon;

    @Schema(description = "上期碳排值值")
    private BigDecimal lastCarbon;
}

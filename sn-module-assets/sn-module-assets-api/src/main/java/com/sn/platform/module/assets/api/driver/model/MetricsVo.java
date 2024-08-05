package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * mqtt指令对象
 */
@Data
public class MetricsVo extends Metrics{
    @Schema(name ="设备编号")
    private String[] deviceCodes;
    @Schema(name ="多个变量值")
    private Object values;
}

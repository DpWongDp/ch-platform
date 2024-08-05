package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * mqtt指令对象
 * @author zouguowei
 */
@Data
public class Metrics {
    @Schema(name ="设备编号")
    private String deviceCode;
    @Schema(name ="时间戳")
    private String timestamp;
    @Schema(name ="变量名")
    private String attr;
    @Schema(name ="变量值")
    private String value;
}

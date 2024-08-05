package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
public class PresentData {
    @Schema(name ="事件编号")
    private String id;
    @Schema(name ="驱动标识")
    private String driveIdentify;
    @Schema(name ="驱动名称")
    private String driveName;
    @Schema(name ="设备编号")
    private String deviceCode;
    @Schema(name ="变量名")
    private String attr;
    @Schema(name ="变量值")
    private String value;
    @Schema(name ="时间戳")
    private Date createTime;
}

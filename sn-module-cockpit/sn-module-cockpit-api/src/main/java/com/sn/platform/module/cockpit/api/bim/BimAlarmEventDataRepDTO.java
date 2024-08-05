package com.sn.platform.module.cockpit.api.bim;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "Bim-厂区概览-设备信息告警记录DTO")
@Data
public class BimAlarmEventDataRepDTO {

    @Schema(description = "表头列")
    private List<String> titleName;

    @Schema(description = "数据")
    private List<List<String>> rowData;

}

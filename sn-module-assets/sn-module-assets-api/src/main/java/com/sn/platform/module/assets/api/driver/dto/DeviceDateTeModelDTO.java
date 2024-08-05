package com.sn.platform.module.assets.api.driver.dto;

import com.sn.platform.module.assets.api.driver.model.DeviceReportModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

@Data
public class DeviceDateTeModelDTO extends DeviceDateModelDTO {

    @Schema(name = "test")
    private Map<String, DeviceReportModel> map;

}

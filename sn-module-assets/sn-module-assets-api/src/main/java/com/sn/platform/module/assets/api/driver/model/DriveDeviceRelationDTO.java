package com.sn.platform.module.assets.api.driver.model;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import lombok.Data;

import java.util.List;

@Data
public class DriveDeviceRelationDTO {
    private Drive drive;
    private List<DeviceRespDTO> devices;
}

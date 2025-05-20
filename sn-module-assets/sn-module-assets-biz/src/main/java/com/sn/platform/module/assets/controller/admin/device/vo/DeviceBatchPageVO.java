package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceBatchPageVO extends DeviceDO {

    private String productCode;
}

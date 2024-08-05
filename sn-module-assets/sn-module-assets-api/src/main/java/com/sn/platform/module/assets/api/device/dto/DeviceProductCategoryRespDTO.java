package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;

@Data
public class DeviceProductCategoryRespDTO {
    private String productCategory;
    private Integer online;
    private Integer offline;
    private Integer fault;
    private Integer total;
}

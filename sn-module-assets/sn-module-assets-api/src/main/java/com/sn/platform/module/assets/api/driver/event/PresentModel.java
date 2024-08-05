package com.sn.platform.module.assets.api.driver.event;

import lombok.Data;

import java.util.Map;

@Data
public class PresentModel {
    private String deviceCode;
    private Map<String,Object> data;
}

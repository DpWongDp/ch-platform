package com.sn.platform.module.security.api.security.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class SecurityAlarmCountRespDTO {
    /**
     * 统计类型
     */
    private String name;

    /**
     * 统计结果显示(name：x轴 value：y轴)
     */
    private List<Map<String, Object>>  data;
}

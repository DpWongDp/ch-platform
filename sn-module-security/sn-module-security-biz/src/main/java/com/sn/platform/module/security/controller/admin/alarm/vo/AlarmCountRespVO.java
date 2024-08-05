package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AlarmCountRespVO {

    @Schema(description = "统计类型")
    private String name;

    @Schema(description = "统计结果显示(name：x轴 value：y轴)")
    private List<Map<String, Object>>  data;
}

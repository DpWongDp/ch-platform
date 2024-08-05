package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TrafficRecordRespVO {

    @Schema(description = "结果")
    private List<TrafficRecordDataRespVO> data;

}

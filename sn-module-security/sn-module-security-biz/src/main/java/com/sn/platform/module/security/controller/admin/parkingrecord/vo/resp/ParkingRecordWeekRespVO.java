package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author LLD
 * @version 1.0
 * @description: 周入园数据对比 Response VO
 * @date 2024/11/20
 */
@Data
@Builder
@Schema(description = "过车记录趋势响应对象类")
public class ParkingRecordWeekRespVO {

    @Schema(description = "时间标签列表")
    private List<String> dimension;

    @Schema(description = "本期进场数列表")
    private List<Long> thisEnter;

    @Schema(description = "上期进场数列表")
    private List<Long> lastEnter;

}

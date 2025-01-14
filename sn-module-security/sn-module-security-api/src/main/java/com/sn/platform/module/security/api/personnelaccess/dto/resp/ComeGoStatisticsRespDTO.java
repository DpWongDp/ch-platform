package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 根据设备列表统计各类通行记录响应DTO对象
 * @date 2025/1/3
 */
@Data
@Builder
public class ComeGoStatisticsRespDTO {

    @Schema(description = "访客出园人数")
    private Long visitorGo;

    @Schema(description = "内部人员出园人数")
    private Long insiderGo;

    @Schema(description = "总出入人数(出园、入园)")
    private Long total;

    @Schema(description = "访客入园人数")
    private Long visitorCome;

    @Schema(description = "内部人员入园人数")
    private Long insiderCome;

    @Schema(description = "黑名单人员入园人数")
    private Long blacklistCome;

    @Schema(description = "黑名单人员出园人数")
    private Long blacklistGo;

    public static ComeGoStatisticsRespDTO of(){
        return ComeGoStatisticsRespDTO.builder()
                .visitorGo(0L)
                .insiderGo(0L)
                .total(0L)
                .visitorCome(0L)
                .insiderCome(0L)
                .blacklistCome(0L)
                .blacklistGo(0L).build();
    }

}

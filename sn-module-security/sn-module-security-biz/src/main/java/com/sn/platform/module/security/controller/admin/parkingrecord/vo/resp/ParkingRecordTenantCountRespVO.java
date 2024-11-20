package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 按租户统计进出场数量响应类
 * @date 2024/11/19
 */
@Data
@Builder
@Schema(description = "按租户统计进出场数量响应类")
public class ParkingRecordTenantCountRespVO {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "租户名称")
    private String tenantName;

    @Schema(description = "进场总数")
    private Long enter;

    @Schema(description = "出场总数")
    private Long exit;

    @Schema(description = "总数")
    private Long total;

    public static ParkingRecordTenantCountRespVO of(Long tenantId, String tenantName){
        return ParkingRecordTenantCountRespVO.builder()
                .tenantId(tenantId)
                .tenantName(tenantName)
                .enter(0L)
                .exit(0L)
                .total(0L).build();
    }

}

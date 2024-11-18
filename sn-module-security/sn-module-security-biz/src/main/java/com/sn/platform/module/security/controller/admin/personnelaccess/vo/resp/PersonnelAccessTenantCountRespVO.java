package com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 按租户统计进出园数量响应类
 * @date 2024/11/18
 */
@Data
@Builder
@Schema(description = "按租户统计进出园数量响应类")
public class PersonnelAccessTenantCountRespVO {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "租户名称")
    private String tenantName;

    @Schema(description = "进园总数")
    private Integer enter;

    @Schema(description = "出园总数")
    private Integer exit;

    @Schema(description = "总数")
    private Integer total;

    public static PersonnelAccessTenantCountRespVO of(Long tenantId, String tenantName){
        return PersonnelAccessTenantCountRespVO.builder()
                .tenantId(tenantId)
                .tenantName(tenantName)
                .enter(0)
                .exit(0)
                .total(0).build();
    }

}

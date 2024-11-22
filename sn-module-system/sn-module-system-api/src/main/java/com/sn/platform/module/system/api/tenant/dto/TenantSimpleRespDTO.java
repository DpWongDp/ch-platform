package com.sn.platform.module.system.api.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <h1>租户基础信息DTO</h1>
 *
 * @author laona
 * @since 2024-10-29
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TenantSimpleRespDTO implements Serializable {
    
    @Schema(description = "租户编号")
    private Long id;
    
    @Schema(description = "租户名")
    private String name;
    
    @Schema(description = "租户状态,详细见字典:common_status")
    private Integer status;
    
    @Schema(description = "类型【集团:0;运营公司:2;园区:3】")
    private Integer type;

    @Schema(description = "第三方id（飞企端id）")
    private String thirdId;

}

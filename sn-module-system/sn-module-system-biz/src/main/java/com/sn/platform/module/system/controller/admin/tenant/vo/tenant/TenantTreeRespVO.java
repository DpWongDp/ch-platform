package com.sn.platform.module.system.controller.admin.tenant.vo.tenant;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 获取租户树响应VO
 * @date 2024/10/29
 */
@Data
@Builder
@Schema(description = "管理后台 - 租户树 Response VO")
public class TenantTreeRespVO {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "租户名称")
    private String tenantName;

    @Schema(description = "父节点id")
    private String parentId;

    @Schema(description = "子租户集合")
    private List<TenantTreeRespVO> child;

}

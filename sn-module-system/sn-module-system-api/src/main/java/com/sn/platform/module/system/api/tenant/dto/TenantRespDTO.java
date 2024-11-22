package com.sn.platform.module.system.api.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 租户DTO对象
 * @date 2024/11/22
 */
@Data
@Schema(description = "租户DTO对象")
@AllArgsConstructor
@NoArgsConstructor
public class TenantRespDTO {

    @Schema(description = "租户id")
    private Long id;

    @Schema(description = "租户名称")
    private String name;

    @Schema(description = "联系人的用户编号")
    private Long contactUserId;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "联系手机")
    private String contactMobile;

    @Schema(description = "租户状态")
    private Integer status;

    @Schema(description = "绑定域名")
    private String website;

    @Schema(description = "租户套餐编号")
    private Long packageId;

    @Schema(description = "过期时间")
    private LocalDateTime expireTime;

    @Schema(description = "账号数量")
    private Integer accountCount;

    @Schema(description = "父节点")
    private String parentId;

    @Schema(description = "第三方id(飞企端id)")
    private String thirdId;

    @Schema(description = "类型【集团及运营公司:2;园区:3】")
    private Integer type;

}

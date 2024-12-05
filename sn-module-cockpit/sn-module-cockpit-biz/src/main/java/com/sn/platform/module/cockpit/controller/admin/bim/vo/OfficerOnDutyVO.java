package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 值班人员信息VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class OfficerOnDutyVO {

    @Schema(description = "值班人员所属部门")
    private String groupName;

    @Schema(description = "值班人员电话")
    private String userMobile;

    @Schema(description = "值班人员名字")
    private String username;

    @Schema(description = "值班人员归属区域信息")
    private String deviceLocation;
}

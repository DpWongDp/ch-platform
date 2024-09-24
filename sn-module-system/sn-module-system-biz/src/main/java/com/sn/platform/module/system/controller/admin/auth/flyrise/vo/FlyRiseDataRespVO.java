package com.sn.platform.module.system.controller.admin.auth.flyrise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author LLD
 * @date 2024/9/23
 **/
@Data
public class FlyRiseDataRespVO implements Serializable {

    @Serial
    private static final long serialVersionUID = -8587545841560799609L;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "用户邮箱")
    private String email;

    private Integer isAdmin;

    @Schema(description = "用户昵称")
    private String nickName;

    @Schema(description = "手机号码")
    private String phonenumber;

    @Schema(description = "用户性别（0男 1女 2未知）")
    private String sex;

    @Schema(description = "帐号状态（0正常 1停用 3注销）")
    private String status;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "用户账号")
    private String userName;

    @Schema(description="用户类型（00系统用户）")
    private String userType;

    @Schema(description = "企业信息")
    private FlyRiseEntEntityVO entEntity;

    @Schema(description = "员工信息")
    private FlyRiseStaffEntityVO staffEntity;

}

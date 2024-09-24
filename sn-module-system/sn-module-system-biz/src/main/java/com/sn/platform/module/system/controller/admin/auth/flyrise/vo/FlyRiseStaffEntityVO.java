package com.sn.platform.module.system.controller.admin.auth.flyrise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 员工信息
 * @author LLD
 * @date 2024/9/23
 **/
@Data
public class FlyRiseStaffEntityVO implements Serializable {

    @Serial
    private static final long serialVersionUID = -8587545841560799609L;

    @Schema(description = "部门ID")
    private String staffDeptId;

    @Schema(description = "部门名称")
    private String staffDeptName;

    @Schema(description = "邮箱")
    private String staffEmail;

    @Schema(description = "入职日期")
    private String staffHiredate;

    @Schema(description = "员工信息id")
    private String staffId;

    @Schema(description = "员工名称")
    private String staffName;

    @Schema(description = "员工编号")
    private String staffNo;

    @Schema(description = "手机号码")
    private String staffPhone;

    @Schema(description = "岗位ID")
    private String staffPostId;

    @Schema(description = "岗位名称")
    private String staffPostName;

    @Schema(description = "性别(0女、1男、2未知)")
    private String staffSex;
}

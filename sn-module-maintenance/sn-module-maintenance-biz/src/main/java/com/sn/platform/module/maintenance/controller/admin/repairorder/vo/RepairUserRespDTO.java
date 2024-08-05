package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
@Schema(description = "管理后台 - 报修工单维修人员信息 Response VO")
@Data
@ToString(callSuper = true)
public class RepairUserRespDTO {
    private Long id;
    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 部门ID
     */
    private String deptName;
    /**
     * 手机号码
     */
    private String mobile;
}

package com.sn.platform.module.maintenance.api.rotaduty.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 值班管理 Response VO")
@Data
@ToString(callSuper = true)
public class RotaDutyRespDTO {

    @Schema(description = "值班人员电话")
    private String dutyUserNumber;
    /**
     * 值班人员名字
     */
    @Schema(description = "值班人员名字")
    private String dutyUserName;
    /**
     * 值班人员部门
     */
    @Schema(description = "值班人员部门")
    private String dutyUserDepartment;

}

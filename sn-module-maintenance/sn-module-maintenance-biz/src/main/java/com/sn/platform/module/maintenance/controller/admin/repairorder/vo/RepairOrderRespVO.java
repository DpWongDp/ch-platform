package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 报修工单管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairOrderRespVO extends RepairOrderBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20462")
    private Long id;
    @Schema(description = "报修人员名字", example = "5531")
    private String repairUserName;
    @Schema(description = "所属区域名字", example = "5531")
    private String deviceLocationName;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "维修人员信息")
    private RepairUserRespDTO repairPersonnelUser ;
    @Schema(description = "设备信息")
    private DeviceRespDTO deviceRespDTO;

}

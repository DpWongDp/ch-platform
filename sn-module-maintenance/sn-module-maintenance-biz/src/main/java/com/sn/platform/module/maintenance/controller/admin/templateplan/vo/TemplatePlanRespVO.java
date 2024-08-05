package com.sn.platform.module.maintenance.controller.admin.templateplan.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 保养计划 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanRespVO extends TemplatePlanBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "25087")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "设备信息")
    private List<TemplatePlanDeviceDO> list;

}

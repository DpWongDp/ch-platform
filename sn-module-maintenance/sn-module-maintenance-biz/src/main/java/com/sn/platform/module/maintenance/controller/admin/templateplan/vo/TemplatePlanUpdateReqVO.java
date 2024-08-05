package com.sn.platform.module.maintenance.controller.admin.templateplan.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 保养计划更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanUpdateReqVO extends TemplatePlanBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "25087")
    @NotNull(message = "主键不能为空")
    private Long id;
    //计划关联的设备列表
    @Schema(description = "计划关联的设备列表")
    private List<TemplatePlanDeviceDO> list;

}

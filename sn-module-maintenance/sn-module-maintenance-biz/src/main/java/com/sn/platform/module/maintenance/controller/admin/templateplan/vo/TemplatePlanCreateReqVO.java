package com.sn.platform.module.maintenance.controller.admin.templateplan.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 保养计划创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanCreateReqVO extends TemplatePlanBaseVO {

    //计划关联的设备列表
    @Schema(description = "计划关联的设备列表")
    private List<TemplatePlanDeviceDO> list;
}

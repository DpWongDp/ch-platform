package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 工单记录管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderRespVO extends TemplateOrderBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32512")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    /**
     * 设备总数
     */
    @Schema(description = "设备总数")
    private int totalDeviceSize;

    /**
     * 已检验设备数
     */
    @Schema(description = "已检验设备数")
    private int checkedDeviceSize;

    /**
     * 未检验设备数
     */
    @Schema(description = "未检验设备数")
    private int ontCheckedDeviceSize;
    @Schema(description = "设备List")
    private List<TemplateOrderDeviceDO> templateDeviceList;

    @Schema(description = "关联计划信息")
    private TemplatePlanDO templatePlanDO;
}

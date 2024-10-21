package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 工单处理 Request VO")
@Data
@ToString(callSuper = true)
public class TemplateOrderHandleReqVO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32512")
    @NotNull(message = "主键不能为空")
    private String id;
    
    @Schema(description = "bpm任务编号", example = "16995")
    private String procTaskId;

    @Schema(description = "设备列表")
    private List<TemplateOrderDeviceDO> deviceDOList;
}

package com.sn.platform.module.maintenance.controller.admin.template.vo;

import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 维保标准配置(保养,巡检)创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateCreateReqVO extends TemplateBaseVO {
    @Schema(description = "标准关联项目列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TemplateItemsDO> projectDOList;
    @Schema(description = "资料图纸", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TemplateItemsDO> drawList;
    @Schema(description = "所需工具", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TemplateItemsDO> toolList;
    @Schema(description = "所需耗材", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TemplateItemsDO> materialList;
}

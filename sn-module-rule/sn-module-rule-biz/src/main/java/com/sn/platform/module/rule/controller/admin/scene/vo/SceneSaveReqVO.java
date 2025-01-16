package com.sn.platform.module.rule.controller.admin.scene.vo;

import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 场景信息新增/修改 Request VO")
@Data
public class SceneSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3638")
    private String id;

    @Schema(description = "场景名称", example = "张三")
    private String name;

    @Schema(description = "场景类型(device,timer,manul)", example = "2")
    private String type;

    @Schema(description = "场景类型名称", example = "李四")
    private String typeName;

    @Schema(description = "产品ID", example = "30319")
    private String productId;

    @Schema(description = "备注信息")
    private String remarks;

    @Schema(description = "是否启用")
    private Integer enabled;

    @Schema(description = "触发器VO")
    private SceneTriggerSaveReqVO triggerVO;

    @Schema(description = "执行器VO")
    private SceneActionSaveReqVO actionVO;
}
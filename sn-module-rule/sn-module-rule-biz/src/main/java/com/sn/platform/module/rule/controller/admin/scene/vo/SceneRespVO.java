package com.sn.platform.module.rule.controller.admin.scene.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionRespVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 场景信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SceneRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3638")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "场景名称", example = "张三")
    @ExcelProperty("场景名称")
    private String name;

    @Schema(description = "场景类型(device,timer,manual)", example = "2")
    @ExcelProperty("场景类型(device,timer,manual)")
    private String type;

    @Schema(description = "场景类型名称", example = "李四")
    @ExcelProperty("场景类型名称")
    private String typeName;

    @Schema(description = "备注信息")
    @ExcelProperty("备注信息")
    private String remarks;

    @Schema(description = "是否启用")
    @ExcelProperty("是否启用")
    private Integer enabled;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "触发器 VO")
    private SceneTriggerRespVO triggerRespVO;

    @Schema(description = "执行动作 VO")
    private SceneActionRespVO actionRespVO;
}
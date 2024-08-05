package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 工单关联设备填写管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TemplateOrderDeitemsBaseVO {

    @Schema(description = "工单设备列表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11946")
    @NotNull(message = "工单设备列表id不能为空")
    private String deviceInfId;

    @Schema(description = "标准项id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27910")
    @NotNull(message = "标准项id不能为空")
    private String itemId;

    @Schema(description = "标准项类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "标准项类型不能为空")
    private Integer itemsType;

    @Schema(description = "题目", example = "芋艿")
    private String itemsName;

    @Schema(description = "答案1")
    private String column1;

    @Schema(description = "答案2")
    private String column2;

    @Schema(description = "答案3")
    private String column3;

    @Schema(description = "答案4")
    private String column4;

    @Schema(description = "答案5")
    private String column5;

}

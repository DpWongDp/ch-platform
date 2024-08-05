package com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 巡检标准配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PatrolStandardBaseVO {

    @Schema(description = "标准编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "标准编号不能为空")
    private String templateCode;

    @Schema(description = "标准名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "标准名称不能为空")
    private String templateName;

    @Schema(description = "适用设备类型", example = "4556")
    private Long deviceTypeId;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}

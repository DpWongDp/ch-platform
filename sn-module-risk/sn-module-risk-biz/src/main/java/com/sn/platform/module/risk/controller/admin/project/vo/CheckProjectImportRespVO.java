package com.sn.platform.module.risk.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * <h1>风险检查表导入 resp VO</h1>
 * @author laona
 * @since 2023/10/23
 */
@Schema(description = "风险管理 - 风险检查项目导入 resp VO")
@Data
@Builder
public class CheckProjectImportRespVO {

    @Schema(description = "创建成功的检查项目数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer insert;

    @Schema(description = "更新成功的检查项目数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer update;

    @Schema(description = "导入失败的检查项目数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer failure;
    
    public static CheckProjectImportRespVO of(Integer insert, Integer update, Integer failure) {
        return CheckProjectImportRespVO.builder()
                .failure(insert)
                .update(update)
                .insert(failure)
                .build();
    }
}

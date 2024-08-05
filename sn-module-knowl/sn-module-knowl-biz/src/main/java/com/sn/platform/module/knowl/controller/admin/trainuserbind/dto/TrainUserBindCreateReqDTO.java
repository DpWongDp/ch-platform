package com.sn.platform.module.knowl.controller.admin.trainuserbind.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author LLD
 * @date 2023/10/30
 */
@Schema(description = "管理后台 - 培训用户绑定创建 Request DTO")
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
public class TrainUserBindCreateReqDTO {

    @Schema(description = "培训计划id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "培训计划id不能不能为空")
    private Long trainInfoId;

    @Schema(description = "培训人员Ids", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> userIds;
}

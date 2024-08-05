package com.sn.platform.module.emergency.controller.admin.supplies.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 应急物资 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SuppliesBaseVO {

    @Schema(description = "物资名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "物资名字不能为空")
    private String materialsName;

    @Schema(description = "物资类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "物资类型不能为空")
    private int materialsType;
    @Schema(description = "规格类型", example = "2")
    private String specificationsType;

    @Schema(description = "物资数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "物资数量不能为空")
    private Long materialsNum;

    @Schema(description = "存放位置")
    private String location;

    @Schema(description = "部门id", example = "7694")
    private Long departmentId;

    @Schema(description = "主负责人id", example = "13707")
    private Long majorPeopleId;
    @Schema(description = "主负责人电话")
    private String majorPeopleTel;

    @Schema(description = "副负责人id", example = "25134")
    private Long deputyPeopleId;

    @Schema(description = "副负责人电话")
    private String deputyPeopleTel;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}

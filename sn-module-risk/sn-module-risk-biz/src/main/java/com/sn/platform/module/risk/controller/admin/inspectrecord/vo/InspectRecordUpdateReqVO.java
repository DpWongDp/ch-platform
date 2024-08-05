package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 安全检查记录更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectRecordUpdateReqVO extends InspectRecordBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28233")
    @NotNull(message = "主键ID不能为空")
    private Long id;

    /**
     * 检查项目列表
     * 只需要传入检查项目ID + 检查结果
     */
    @Schema(description = "主键ID", example = "[{'projectId': '1', 'inspectResult': '0'}]")
    @NotEmpty(message = "检查项目不能为空")
    private List<InspectRecordProjectBindCreateReqVO> projectResultList;
}

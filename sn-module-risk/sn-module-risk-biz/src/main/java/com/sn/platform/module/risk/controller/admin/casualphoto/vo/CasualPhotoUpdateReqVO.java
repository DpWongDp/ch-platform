package com.sn.platform.module.risk.controller.admin.casualphoto.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 随手拍更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CasualPhotoUpdateReqVO extends CasualPhotoBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24902")
    @NotNull(message = "主键ID不能为空")
    private Long id;
    
    @Schema(description = "流程任务主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "asdkhjh")
    private String procTaskId;
}

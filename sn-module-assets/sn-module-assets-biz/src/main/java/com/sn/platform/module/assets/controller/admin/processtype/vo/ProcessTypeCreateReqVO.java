package com.sn.platform.module.assets.controller.admin.processtype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 生产工艺类型宏观创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProcessTypeCreateReqVO extends ProcessTypeBaseVO {

    @Schema(description = "工序id", example = "芋艿")
    private String processDetailId;

    @Schema(description = "工艺id", example = "芋艿")
    private String id;
}

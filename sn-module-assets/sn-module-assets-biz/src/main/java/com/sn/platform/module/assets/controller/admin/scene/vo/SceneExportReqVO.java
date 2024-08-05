package com.sn.platform.module.assets.controller.admin.scene.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产设备场景管理 Excel 导出 Request VO，参数和 ScenePageReqVO 是一致的")
@Data
public class SceneExportReqVO {

    @Schema(description = "生产设备场景名字", example = "赵六")
    private String assetsSceneName;

    @Schema(description = "状态 0 未启用,1 启用", example = "2")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

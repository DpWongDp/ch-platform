package com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 巡检工单关联设备填写管理 Excel 导出 Request VO，参数和 PatrolOrderDeitemsPageReqVO 是一致的")
@Data
public class PatrolOrderDeitemsExportReqVO {

    @Schema(description = "工单设备列表id", example = "17572")
    private String deviceInfId;

    @Schema(description = "标准项id", example = "22992")
    private String itemId;

    @Schema(description = "标准项类型", example = "2")
    private Integer itemsType;

    @Schema(description = "题目", example = "张三")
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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

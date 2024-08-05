package com.sn.platform.module.maintenance.controller.admin.template.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 维保标准配置(保养,巡检) Excel 导出 Request VO，参数和 TemplatePageReqVO 是一致的")
@Data
public class TemplateExportReqVO {

    @Schema(description = "标准名称", example = "李四")
    private String templateName;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "(maintenance_type)0->保养，1->巡检", example = "2")
    private String type;

    @Schema(description = "标准编号")
    private String templateCode;

    @Schema(description = "适用设备类型", example = "15819")
    private Long deviceTypeId;

}

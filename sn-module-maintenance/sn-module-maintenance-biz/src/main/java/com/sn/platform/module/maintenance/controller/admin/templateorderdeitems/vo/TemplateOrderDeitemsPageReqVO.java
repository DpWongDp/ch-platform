package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工单关联设备填写管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderDeitemsPageReqVO extends PageParam {

    @Schema(description = "工单设备列表id", example = "11946")
    private String deviceInfId;

    @Schema(description = "标准项id", example = "27910")
    private String itemId;

    @Schema(description = "标准项类型", example = "2")
    private Integer itemsType;

    @Schema(description = "题目", example = "芋艿")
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

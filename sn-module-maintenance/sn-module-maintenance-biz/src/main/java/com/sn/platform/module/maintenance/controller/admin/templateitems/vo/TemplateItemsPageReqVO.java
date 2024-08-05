package com.sn.platform.module.maintenance.controller.admin.templateitems.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养标准关联工具分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateItemsPageReqVO extends PageParam {

    @Schema(description = "标准id", example = "169")
    private Long templateId;

    @Schema(description = "名称", example = "芋艿")
    private String name;

    @Schema(description = "工具数量")
    private Integer toolNum;

    @Schema(description = "资料图纸编号", example = "20136")
    private Long drawId;

    @Schema(description = "(tool_type)0,资料图纸,1,工具,2,耗材,3,项目", example = "1")
    private String toolType;

    @Schema(description = "答案A")
    private String column1;

    @Schema(description = "答案C")
    private String column2;

    @Schema(description = "答案B")
    private String column3;

    @Schema(description = "答案D")
    private String column4;

    @Schema(description = "答案E")
    private String column5;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

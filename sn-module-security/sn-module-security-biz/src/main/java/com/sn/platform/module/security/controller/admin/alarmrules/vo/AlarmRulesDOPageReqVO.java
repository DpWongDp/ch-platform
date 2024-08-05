package com.sn.platform.module.security.controller.admin.alarmrules.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 告警规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmRulesDOPageReqVO extends PageParam {

    @Schema(description = "规则编码")
    private String ruleCode;

    @Schema(description = "规则名称", example = "赵六")
    private String ruleName;

    @Schema(description = "细化告警类别", example = "1")
    private Integer alarmType;

    @Schema(description = "宏观告警类型", example = "1")
    private Integer orderType;

    @Schema(description = "处理状态 0停用 1启用", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "告警级别")
    private Integer alarmLevel;

    @Schema(description = "是否接收（0否 1是）")
    private Integer isReceive;

    @Schema(description = "处理方式（0人工处理 1仅做记录）", example = "1")
    private Integer dealType;

    @Schema(description = "是否推送app（0否 1是）", example = "1")
    private Integer isPush;


}

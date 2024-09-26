package com.sn.platform.module.linkage.controller.admin.rules.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LinkageRulesPageReqVO extends PageParam {

    @Schema(description = "场景管理执行动作Id外键")
    private String sceneActionIds;

    @Schema(description = "定时器管理Cron表达式")
    private String cronTrigger;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "规则有效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] ruleEffectiveTime;

    @Schema(description = "规则失效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] ruleExpiresTime;

    @Schema(description = "规则名称", example = "王五")
    private String ruleName;

    @Schema(description = "规则状态(0:禁用;1:启用)", example = "1")
    private Integer ruleStatus;

    @Schema(description = "规则类型(0:设备控制;1:场景联动;2:混合场景)", example = "1")
    private Integer ruleType;

    @Schema(description = "触发器适配类型(0:任意一个符合即触发, 1:全部符合即触发, 2:全部不符合即触发)")
    private Integer triggerMatch;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "分类编号")
    private String categoryCode;

}
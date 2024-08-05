package com.sn.platform.module.rules.controller.admin.ruleexecute.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 规则配置执行记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleExecutePageReqVO extends PageParam {

    @Schema(description = "规则配置ID(rules_rule_config.id)", example = "28697")
    private String configId;

    @Schema(description = "规则配置名称(rules_rule_config.name)", example = "王五")
    private String configName;

    @Schema(description = "工艺参数(rules_rule_config.project_technology)")
    private String projectTechnology;

    @Schema(description = "计划编号(rules_rule_config.plan_detail_name)")
    private String planDetailCode;

    @Schema(description = "规则参数ID(rules_rule.id)", example = "18419")
    private String ruleId;

    @Schema(description = "规则参数名称(rules_rule.name)", example = "李四")
    private String ruleName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "设备code")
    private String deviceCode;
    
    @Schema(description = "物模型code")
    private String modelCode;
    
    @Schema(description = "设备名称", example = "李四")
    private String deviceName;
    
    @Schema(description = "物模型名称", example = "芋艿")
    private String modelName;
}

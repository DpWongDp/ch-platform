package com.sn.platform.module.rules.controller.admin.alarmtype.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 规则告警类型分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmTypePageReqVO extends PageParam {

    @Schema(description = "规则告警类型", example = "2")
    private String ruleAlarmType;

    @Schema(description = "备注描述")
    private String remarks;
    
    /**
     * 规则告警父级类型
     * 详细参考字典：rules_rule_parent_type
     */
    @Schema(description = "规则告警父级类型 详细参考字典：rules_rule_parent_type")
    private Integer parentType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

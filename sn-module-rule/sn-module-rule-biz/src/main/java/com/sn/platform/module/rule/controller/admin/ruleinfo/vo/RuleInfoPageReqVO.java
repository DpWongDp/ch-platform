package com.sn.platform.module.rule.controller.admin.ruleinfo.vo;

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
public class RuleInfoPageReqVO extends PageParam {

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "规则类型(所有设备product,节选设备device)")
    private String type;

    @Schema(description = "告警类型(1超规范报警、2故障报警)")
    private Integer alarmType;

    @Schema(description = "规则处理频率(只处理n秒内的第一次)")
    private Long frequency;

    @Schema(description = "产品ID")
    private Long productId;

    @Schema(description = "设备信息(取决于rule_type)")
    private String devices;

    @Schema(description = "触发条件(同时满足matchAll, 任意任一matchAny)")
    private String triggerType;

    @Schema(description = "触发属性(json数组)")
    private String triggers;

    @Schema(description = "告警级别ID")
    private String levelId;

    @Schema(description = "是否自动消警(1是,0否)")
    private Boolean autoCancel;

    @Schema(description = "规则描述(200字内)")
    private String remarks;

    @Schema(description = "是否启用(1启动,0停用;默认0)")
    private Boolean enabled;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] updateTime;

}
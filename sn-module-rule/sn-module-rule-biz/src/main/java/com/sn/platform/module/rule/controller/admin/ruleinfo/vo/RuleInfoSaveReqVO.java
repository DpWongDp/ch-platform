package com.sn.platform.module.rule.controller.admin.ruleinfo.vo;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 规则新增/修改 Request VO")
@Data
public class RuleInfoSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id;

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "规则类型(所有设备product,节选设备device)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "规则类型(所有设备product,节选设备device)不能为空")
    private String type;

    @Schema(description = "告警类型(1超规范报警、2故障报警)")
    private Integer alarmType;

    @Schema(description = "规则处理频率(只处理n秒内的第一次, 不需要则传-1)")
    private Long frequency;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "产品ID不能为空")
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

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
    
    /**
     * 获取执行设备列表
     * @return {@link RuleDeviceVO} 规则设备
     */
    public List<RuleDeviceVO> toRuleDeviceVOList() {
        if (StrUtil.isNullOrUndefined(getDevices())) {
            return null;
        }
        if (StrUtil.isEmpty(getDevices())) {
            return CollectionUtil.empty(List.class);
        }
        return JSONUtil.toList(getDevices(), RuleDeviceVO.class);
    }
    
    /**
     * 获取触发规则列表
     * @return {@link RuleTriggerVO} 触发规则
     */
    public List<RuleTriggerVO> toRuleTriggerVOList() {
        if (StrUtil.isNullOrUndefined(getTriggers())) {
            return null;
        }
        if (StrUtil.isEmpty(getTriggers())) {
            return CollectionUtil.empty(List.class);
        }
        return JSONUtil.toList(getTriggers(), RuleTriggerVO.class);
    }
}
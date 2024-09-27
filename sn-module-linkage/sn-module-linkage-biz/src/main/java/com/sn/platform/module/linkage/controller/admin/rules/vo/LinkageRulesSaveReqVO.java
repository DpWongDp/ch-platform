package com.sn.platform.module.linkage.controller.admin.rules.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespActionDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 规则新增/修改 Request VO")
@Data
public class LinkageRulesSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9933")
    private Long id;

    @Schema(description = "场景管理执行动作Id外键")
    private String sceneActionIds;

    @Schema(description = "定时器管理Cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "定时器管理Cron表达式不能为空")
    private String cronTrigger;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "规则有效时间")
    private Date ruleEffectiveTime;

    @Schema(description = "规则失效时间")
    private Date ruleExpiresTime;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "规则名称不能为空")
    private String ruleName;

    @Schema(description = "规则状态(0:禁用;1:启用)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "规则状态(0:禁用;1:启用)不能为空")
    private int ruleStatus;

    @Schema(description = "规则类型(0:设备控制;1:场景联动;2:混合场景)", example = "1")
    private int ruleType;

    @Schema(description = "触发器适配类型(0:任意一个符合即触发, 1:全部符合即触发, 2:全部不符合即触发)")
    private int triggerMatch;

    @Schema(description = "设备联动列表")
    private List<DeviceRespActionDTO> device;

    @Schema(description = "设备联动列表")
    private List<LinkageRulesActionSaveReqVO> actionList;

    @Schema(description = "分类编号")
    @NotEmpty(message = "分类编号不能为空")
    private String categoryCode;
}
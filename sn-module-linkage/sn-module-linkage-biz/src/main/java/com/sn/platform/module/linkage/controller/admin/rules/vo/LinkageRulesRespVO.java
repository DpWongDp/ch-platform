package com.sn.platform.module.linkage.controller.admin.rules.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.assets.api.device.dto.DeviceRespActionDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 规则 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LinkageRulesRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9933")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "场景管理执行动作Id外键")
    @ExcelProperty("场景管理执行动作Id外键")
    private String sceneActionIds;

    @Schema(description = "定时器管理Cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("定时器管理Cron表达式")
    private String cronTrigger;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "规则有效时间")
    @ExcelProperty("规则有效时间")
    private Date ruleEffectiveTime;

    @Schema(description = "规则失效时间")
    @ExcelProperty("规则失效时间")
    private Date ruleExpiresTime;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("规则名称")
    private String ruleName;

    @Schema(description = "规则状态(0:禁用;1:启用)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("规则状态(0:禁用;1:启用)")
    private int ruleStatus;

    @Schema(description = "规则类型(0:设备控制;1:场景联动;2:混合场景)", example = "1")
    @ExcelProperty("规则类型(0:设备控制;1:场景联动;2:混合场景)")
    private int ruleType;

    @Schema(description = "触发器适配类型(0:任意一个符合即触发, 1:全部符合即触发, 2:全部不符合即触发)")
    @ExcelProperty("触发器适配类型(0:任意一个符合即触发, 1:全部符合即触发, 2:全部不符合即触发)")
    private int triggerMatch;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private Date createTime;

    @Schema(description = "设备联动列表")
    private List<LinkageRulesActionSaveReqVO> actionList;

    @Schema(description = "设备联动列表")
    private List<DeviceRespActionDTO> device;

    @Schema(description = "场景联动列表")
    private List<LinkageSceneRespVO> sceneList;

    @Schema(description = "关联设备数", example = "2")
    @ExcelProperty("关联设备数")
    private int deviceNum;

    @Schema(description = "关联场景数", example = "2")
    @ExcelProperty("关联场景数")
    private int sceneNum;

    @Schema(description = "分类编号")
    private String categoryCode;

}
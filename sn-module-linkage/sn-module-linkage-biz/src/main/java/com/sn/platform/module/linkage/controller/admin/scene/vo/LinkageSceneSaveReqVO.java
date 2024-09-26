package com.sn.platform.module.linkage.controller.admin.scene.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 场景新增/修改 Request VO")
@Data
public class LinkageSceneSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8801")
    private Long id;

    @Schema(description = "场景名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "场景名称不能为空")
    private String name;

    @Schema(description = "场景类型（0单场景1混合场景）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "场景类型（0单场景1混合场景）不能为空")
    private Integer type;

    @Schema(description = "混合场景ids")
    private String sceneIds;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "场景有效时间")
    private Date sceneEffectiveTime;

    @Schema(description = "场景失效时间")
    private Date sceneExpiresTime;

    @Schema(description = "场景状态(0:禁用;1:启用)默认启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "场景状态(0:禁用;1:启用)不能为空")
    private int status;

    @Schema(description = "设备联动列表")
    private List<LinkageRulesActionSaveReqVO> actionList;

    @Schema(description = "设备联动列表")
    private List<DeviceRespDTO> device;

    @Schema(description = "分类编号")
    private String categoryCode;

}
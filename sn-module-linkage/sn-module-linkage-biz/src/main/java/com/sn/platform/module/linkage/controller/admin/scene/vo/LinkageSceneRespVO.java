package com.sn.platform.module.linkage.controller.admin.scene.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 场景 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LinkageSceneRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8801")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "场景名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("场景名称")
    private String name;

    @Schema(description = "场景类型（0单场景1混合场景）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("场景类型（0单场景1混合场景）")
    private Integer type;

    @Schema(description = "混合场景ids")
    @ExcelProperty("混合场景ids")
    private String sceneIds;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "场景有效时间")
    @ExcelProperty("场景有效时间")
    private Date sceneEffectiveTime;

    @Schema(description = "场景失效时间")
    @ExcelProperty("场景失效时间")
    private Date sceneExpiresTime;

    @Schema(description = "场景状态(0:禁用;1:启用)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("场景状态(0:禁用;1:启用)")
    private int status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private Date createTime;

    @Schema(description = "设备联动列表")
    private List<LinkageRulesActionSaveReqVO> actionList;

    @Schema(description = "设备联动列表")
    private List<DeviceRespDTO> device;

    @Schema(description = "场景列表")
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
package com.sn.platform.module.building.controller.admin.rfidconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - RFID信息管理新增/修改 Request VO")
@Data
public class RfidConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "30339")
    private Long id;

    @Schema(description = "RFID编号code", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "RFID编号code不能为空")
    private String rfidCode;

    @Schema(description = "RFID名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "RFID名称不能为空")
    private String rfidName;

    @Schema(description = "位置id", example = "4437")
    private Long spaceId;

    @Schema(description = "位置名字", example = "王五")
    private String spaceName;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "2")
    private Integer status;

}
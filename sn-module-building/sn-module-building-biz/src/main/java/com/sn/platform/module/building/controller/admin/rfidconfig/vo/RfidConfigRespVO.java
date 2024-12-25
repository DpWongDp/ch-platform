package com.sn.platform.module.building.controller.admin.rfidconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - RFID信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RfidConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "30339")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "RFID编号code", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("RFID编号code")
    private String rfidCode;

    @Schema(description = "RFID名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("RFID名称")
    private String rfidName;

    @Schema(description = "位置id", example = "4437")
    @ExcelProperty("位置id")
    private Long spaceId;

    @Schema(description = "位置名字", example = "王五")
    @ExcelProperty("位置名字")
    private String spaceName;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "启用状态", example = "2")
    @ExcelProperty("启用状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
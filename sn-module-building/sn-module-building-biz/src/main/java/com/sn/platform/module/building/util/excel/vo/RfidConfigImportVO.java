package com.sn.platform.module.building.util.excel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - RFID管理 Response VO")
public class RfidConfigImportVO {

    @Schema(description = "RFID编号code", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("RFID编号")
    private String rfidCode;

    @Schema(description = "RFID名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("RFID名称")
    private String rfidName;

    @Schema(description = "区域编码", example = "王五")
    @ExcelProperty("区域编码")
    private String spaceCode;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getRemarks() {
        return remarks;
    }

    public String getRfidCode() {
        return rfidCode;
    }

    public String getRfidName() {
        return rfidName;
    }
    public String getSpaceCode() {
        return spaceCode;
    }

    public void setRfidCode(String rfidCode) {
        this.rfidCode = rfidCode;
    }

    public void setRfidName(String rfidName) {
        this.rfidName = rfidName;
    }

    public void setSpaceCode(String spaceCode) {
        this.spaceCode = spaceCode;
    }
}
package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 历史抄表导入 Excel VO
 */
@Data
@ColumnWidth(20)
@Accessors(chain = false)
public class MeterDeviceHistoryImportExcelVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6079226640915558911L;

    @NotBlank(message = "设备编号不能为空")
    @ExcelProperty(value = "设备编号(必填)", index = 0)
    @ColumnWidth(25)
    private String deviceCode;

    @NotNull(message = "能源设备类型不能为空")
    @ExcelProperty(value = "能源设备类型(1.电表、2.水表、3.气表)(必填)",index = 1)
    @ColumnWidth(45)
    private String type;

    @NotNull(message = "能源仪表读数不能为空")
    @Min(value = 0, message = "能源仪表读数必须大于等于0")
    @ExcelProperty(value = "能源仪表读数(必填)",index = 2)
    @ColumnWidth(25)
    private BigDecimal meterReading;

    @ColumnWidth(30)
    @ExcelProperty(value = "安装位置",index = 3)
    private String installLocation;

    @NotNull(message = "抄表时间不能为空")
    @ExcelProperty(value = "抄表时间",index = 4)
    @ColumnWidth(25)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectionTime;

    @ExcelProperty(value = "备注",index = 5)
    @ColumnWidth(20)
    private String remarks;
}
package com.sn.platform.module.energy.controller.admin.devicedrawing.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 能源设备图纸关联 Excel VO
 *
 * @author 广西文船
 */
@Data
public class DeviceDrawingExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("图纸名称")
    private String energyDrawingName;

    @ExcelProperty("设备id")
    private Integer deviceId;

    @ExcelProperty("附件信息")
    private String file;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("产品分类")
    private Integer productType;

    @ExcelProperty("文件类型(information_file_type)")
    private Integer fileType;

}

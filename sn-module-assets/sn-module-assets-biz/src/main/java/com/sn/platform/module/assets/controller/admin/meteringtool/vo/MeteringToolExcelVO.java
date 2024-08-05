package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 计量工具 Excel VO
 *
 * @author 广西文船
 */
@Data
public class MeteringToolExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("仪器名称")
    private String name;

    @ExcelProperty("管理编号")
    private String manageCode;

    @ExcelProperty("机身编号")
    private String robotCode;

    @ExcelProperty("规格型号")
    private String spec;

    @ExcelProperty("制造厂家")
    private String makeName;

    @ExcelProperty("有效日期")
    private LocalDateTime vaildTime;

    @ExcelProperty("位置ID")
    private Long spaceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

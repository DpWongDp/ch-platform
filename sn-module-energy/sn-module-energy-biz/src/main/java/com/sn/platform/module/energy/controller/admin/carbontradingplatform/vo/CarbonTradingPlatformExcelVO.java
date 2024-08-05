package com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 碳交易平台 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonTradingPlatformExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("平台名称")
    private String name;

    @ExcelProperty("运营单位名称")
    private String unitName;

    @ExcelProperty("成立时间")
    private LocalDateTime setupTime;

    @ExcelProperty("交易地址")
    private String platformUrl;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

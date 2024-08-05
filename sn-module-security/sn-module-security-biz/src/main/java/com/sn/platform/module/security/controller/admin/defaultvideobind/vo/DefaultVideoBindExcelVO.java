package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全管理默认摄像选择 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class DefaultVideoBindExcelVO {

    @ExcelProperty("主键")
    private String id;

    @ExcelProperty("工单类型")
    private Integer orderType;

    @ExcelProperty("默认显示视频设备编号")
    private String defaultShowIds;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

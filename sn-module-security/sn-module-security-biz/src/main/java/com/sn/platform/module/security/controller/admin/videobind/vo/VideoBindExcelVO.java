package com.sn.platform.module.security.controller.admin.videobind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全管理摄像绑定 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class VideoBindExcelVO {

    @ExcelProperty("主键")
    private String id;

    @ExcelProperty("工单类型")
    private Integer orderType;

    @ExcelProperty("设备编号")
    private String deviceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

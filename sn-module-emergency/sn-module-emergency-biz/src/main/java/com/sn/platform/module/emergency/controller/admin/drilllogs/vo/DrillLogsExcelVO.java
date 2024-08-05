package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 应急演练记录管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class DrillLogsExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("应急演练计划id")
    private String emergencyDrilId;

    @ExcelProperty("演练计划(emergency_dril_logs_type) 0 未演练,1 演练")
    private int emergencyDrilLogsType;

    @ExcelProperty("实际演练时间")
    private LocalDateTime realityTime;

    @ExcelProperty("演练地点")
    private String emergencyDrilLocation;

    @ExcelProperty("演练人数")
    private Long emergencyDrilNum;

    @ExcelProperty("演练内容")
    private String emergencyDrilContent;

    @ExcelProperty("演练日期")
    private LocalDateTime emergencyDrilTime;

    @ExcelProperty("演练照片上传id列表")
    private String emergencyDrilPicture;

    @ExcelProperty("演练评估上传文件列表")
    private String emergencyDrilFile;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

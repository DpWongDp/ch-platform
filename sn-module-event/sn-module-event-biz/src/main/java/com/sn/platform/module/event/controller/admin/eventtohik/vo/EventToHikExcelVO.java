package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 事件类型-海康事件编码映射 Excel VO
 *
 * @author ZHH
 */
@Data
public class EventToHikExcelVO {

    @ExcelProperty("事件编码id")
    private String id;

    @ExcelProperty("平台编码")
    private String code;

    @ExcelProperty("海康编码")
    private String hikCode;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("装换类型")
    private Integer changeType;

    @ExcelProperty("细化告警类别")
    private Integer alarmType;

    @ExcelProperty("宏观告警类型")
    private Integer orderType;

    @ExcelProperty("处理状态 0停用 1启用")
    private Integer status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("是否接收（0否 1是）")
    private Integer isReceive;

}

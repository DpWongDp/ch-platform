package com.sn.platform.module.event.controller.admin.centerorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.event.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 事件中心 Excel VO
 *
 * @author ZHH
 */
@Data
public class CenterOrderExcelVO {

    @ExcelProperty("事件id")
    private String id;

    @ExcelProperty("事件产生时间")
    private LocalDateTime eventTime;

    @ExcelProperty(value ="事件类型(详见字典event_type)", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.EVENT_TYPE)
    private String eventType;

    @ExcelProperty("事件编码")
    private String eventCode;

    @ExcelProperty(value ="处理状态 0待处理 1处理中 2已处理", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.EVENT_STATUS)
    private String status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("发起人")
    private String originName;

    @ExcelProperty("发起人部门")
    private String originDeptName;

}

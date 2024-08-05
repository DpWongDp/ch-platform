package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 仪表层级配置管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class DeviceLevelExcelVO {

    private Long id;

    private Long deviceId;

    @ExcelProperty("设备名称")
    private String deviceName;

    private Long parentId;

    @ExcelProperty("父节点名称")
    private String parentName;
    @ExcelProperty("安装位置")
    private String spaceName;
    @ExcelProperty("设备类型(1电表，2水表,3.气表)")
    private Integer type;

    @ExcelProperty("备注")
    private String remarks;

    private LocalDateTime createTime;
    @ExcelProperty("抄表时间")
    private LocalDateTime collectionTime;

    @ExcelProperty("用量")
    private BigDecimal value;
    @ExcelProperty("设备code")
    private String deviceCode;
}

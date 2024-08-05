package com.sn.platform.module.assets.controller.admin.pendingdevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 运行时长待定设备 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class PendingDeviceExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("类型,1 60t半龙门桥式起重机 2 100t双梁桥式起重机 3 350t双梁桥式起重机 4 数控切割机 5 三辊卷板机 6 焊接设备 7 滚轮架 8 打砂设备 9 喷涂设备")
    private Integer type;

    @ExcelProperty("设备code")
    private String deviceCode;

}

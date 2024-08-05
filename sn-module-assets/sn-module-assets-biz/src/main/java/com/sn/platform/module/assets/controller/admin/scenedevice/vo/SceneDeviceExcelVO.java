package com.sn.platform.module.assets.controller.admin.scenedevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产设备场景关联设备管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class SceneDeviceExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("生产设备场景id")
    private Long assetsSceneId;

    @ExcelProperty("设备id")
    private Long deviceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

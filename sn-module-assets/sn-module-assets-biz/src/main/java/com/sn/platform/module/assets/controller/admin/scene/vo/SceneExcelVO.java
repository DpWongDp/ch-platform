package com.sn.platform.module.assets.controller.admin.scene.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产设备场景管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class SceneExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("生产设备场景名字")
    private String assetsSceneName;

    @ExcelProperty("状态 0 未启用,1 启用")
    private Integer status;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

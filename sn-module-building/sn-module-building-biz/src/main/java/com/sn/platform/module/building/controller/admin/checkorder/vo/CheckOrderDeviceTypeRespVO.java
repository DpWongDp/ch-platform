package com.sn.platform.module.building.controller.admin.checkorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 资产计划设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckOrderDeviceTypeRespVO {

    @Schema(description = "应盘点资产")
    @ExcelProperty("应盘点资产")
    private Integer patrolAssetsTotal;

    @Schema(description = "已盘点资产")
    @ExcelProperty("已盘点资产")
    private Integer patrolledAssetsTotal;

    @Schema(description = "待巡更资产")
    @ExcelProperty("待巡更资产")
    private Integer pendingPatrolAssetsTotal;

    @Schema(description = "完成率")
    @ExcelProperty("完成率")
    private Integer completionRate;

}
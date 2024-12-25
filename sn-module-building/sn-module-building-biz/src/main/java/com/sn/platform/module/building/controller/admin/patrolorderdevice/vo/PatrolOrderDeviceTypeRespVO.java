package com.sn.platform.module.building.controller.admin.patrolorderdevice.vo;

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
public class PatrolOrderDeviceTypeRespVO {

    @Schema(description = "应巡更资产")
    @ExcelProperty("应巡更资产")
    private Integer patrolAssetsTotal;

    @Schema(description = "已巡更资产")
    @ExcelProperty("已巡更资产")
    private Integer patrolledAssetsTotal;

    @Schema(description = "待巡更资产")
    @ExcelProperty("待巡更资产")
    private Integer pendingPatrolAssetsTotal;

    @Schema(description = "完成率")
    @ExcelProperty("完成率")
    private Integer completionRate;
    @Schema(description = "上报异常")
    @ExcelProperty("上报异常")
    private Integer reportExceptionsTotal;

}
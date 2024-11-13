package com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 停车场信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ParkingInfoRespVO {

    @Schema(description = "停车场编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24517")
    @ExcelProperty("停车场编号")
    private String id;

    @Schema(description = "停车场名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("停车场名称")
    private String name;

    @Schema(description = "停车场编号")
    @ExcelProperty("停车场编号")
    private String code;

    @Schema(description = "停车场第三方厂商唯一id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24763")
    @ExcelProperty("停车场第三方厂商唯一id")
    private String thirdId;

    @Schema(description = "总车位数")
    @ExcelProperty("总车位数")
    private Integer totalSpace;

    @Schema(description = "剩余车位数")
    @ExcelProperty("剩余车位数")
    private Integer remainSpace;

    @Schema(description = "总预定车位数")
    @ExcelProperty("总预定车位数")
    private Integer totalBookSpace;

    @Schema(description = "剩余预定车位数")
    @ExcelProperty("剩余预定车位数")
    private Integer remainBookSpace;

    @Schema(description = "停车场状态(0:正常;1:异常/已作废)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("停车场状态(0:正常;1:异常/已作废)")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "是否删除", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否删除")
    private Integer deleted;

}
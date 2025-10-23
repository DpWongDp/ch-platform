package com.sn.platform.module.security.controller.admin.parkinginfo.vo.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;


@Schema(description = "管理后台 - 停车场信息新增/修改 Request VO")
@Data
@Builder
public class ParkingInfoSaveReqVO {

    @Schema(description = "停车场编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24517")
    private String id;

    @Schema(description = "停车场名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "停车场名称不能为空")
    private String name;

    @Schema(description = "停车场编号")
    private String code;

    @Schema(description = "停车场第三方厂商唯一id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24763")
    @NotEmpty(message = "停车场第三方厂商唯一id不能为空")
    private String thirdId;

    @Schema(description = "总车位数")
    private Integer totalSpace;

    @Schema(description = "剩余车位数")
    private Integer remainSpace;

    @Schema(description = "总预定车位数")
    private Integer totalBookSpace;

    @Schema(description = "剩余预定车位数")
    private Integer remainBookSpace;

    @Schema(description = "停车场状态(0:正常;1:异常/已作废)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "停车场状态(0:正常;1:异常/已作废)不能为空")
    private Integer status;

    @Schema(description = "是否删除", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否删除不能为空")
    private Integer deleted;


    @Schema(description = "在场车辆数")
    private Integer curUsed;

}
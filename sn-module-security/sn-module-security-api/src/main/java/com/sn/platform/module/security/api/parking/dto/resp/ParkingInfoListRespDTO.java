package com.sn.platform.module.security.api.parking.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 停车场信息列表 response DTO
 * @date 2025/1/7
 */
@Data
@Builder
public class ParkingInfoListRespDTO {

    @Schema(description = "停车场编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24517")
    private String id;

    @Schema(description = "停车场名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    private String name;

    @Schema(description = "停车场编号")
    private String code;

    @Schema(description = "停车场第三方厂商唯一id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24763")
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
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "是否删除", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer deleted;

}

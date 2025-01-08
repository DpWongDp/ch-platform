package com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客出入情况 request VO对象
 * @date 2025/1/8
 */
@Data
@Builder
public class PersonnelComeGoByDayReqVO{

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "通行类型(1:进;2:出)")
    private String type;

    @Schema(description = "区域编码")
    private String deviceLocationCode;

    @Schema(description = "通行方式")
    private String passType;

}

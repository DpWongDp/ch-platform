package com.sn.platform.module.security.api.personnelaccess.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 按日统计人员通行数量Request DTO对象
 * @date 2025/1/6
 */
@Data
@Builder
public class ComeGoByDayReqDTO {

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "通行类型(0:出;1:进)")
    private Integer accessType;

    @Schema(description = "人员类型(0:园区内部人员;1:外部访客)")
    private Integer personnelType;

    @Schema(description = "设备id集合")
    private List<String> deviceIdList;

}

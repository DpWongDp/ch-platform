package com.sn.platform.module.security.api.parking.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 分段统计车辆通行记录
 * @date 2025/1/7
 */
@Data
@Builder
public class CountParkIntervalReqDTO {

    @Schema(description = "时间段集合")
    private List<LocalDateTime[]> dateRangeList;

    @Schema(description = "通行类型")
    private Integer accessType;

    @Schema(description = "日期格式")
    private String dateFormat;

    @Schema(description = "设备列表")
    private List<String> deviceIdList;
}

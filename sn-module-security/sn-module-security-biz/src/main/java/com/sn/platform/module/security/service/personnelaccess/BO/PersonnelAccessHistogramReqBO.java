package com.sn.platform.module.security.service.personnelaccess.BO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 日期直方图service层请求BO对象
 * @date 2024/11/8
 */
@Data
@Builder
@Schema(description = "日期直方图service层请求BO对象")
public class PersonnelAccessHistogramReqBO {

    @Schema(description = "时间间隔类型")
    private DateHistogramInterval interval;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "产品分类编码")
    private String categoryCode;

    @Schema(description = "入园设备id列表")
    private List<String> enterDeviceIdList;

    @Schema(description = "出园设备id列表")
    private List<String> exitDeviceIdList;

    @Schema(description = "通行类型")
    private Integer accessType;

    @Schema(description = "产品类型，用于判断是否是进出园记录")
    private Integer productType;

    @Schema(description = "用于模糊匹配deviceName")
    private String deviceNameKeyword;
}

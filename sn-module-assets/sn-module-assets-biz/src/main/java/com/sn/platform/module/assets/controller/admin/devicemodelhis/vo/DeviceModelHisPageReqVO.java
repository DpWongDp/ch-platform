package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备历史数据关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceModelHisPageReqVO extends PageParam {

    @Schema(description = "事件id", example = "16220")
    private String eventId;

    @Schema(description = "驱动唯一标识")
    private String driveIdentify;

    @Schema(description = "设备名称", example = "李四")
    private String deviceName;

    @Schema(description = "设备code	")
    private String deviceCode;

    @Schema(description = "属性名")
    private String attr;

    @Schema(description = "属性值")
    private String value;

    @Schema(description = "是否处理过,0否,1是")
    private String process;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

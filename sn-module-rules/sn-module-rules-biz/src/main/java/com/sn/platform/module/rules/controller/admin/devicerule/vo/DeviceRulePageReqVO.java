package com.sn.platform.module.rules.controller.admin.devicerule.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRulePageReqVO extends PageParam {

    @Schema(description = "告警编码")
    private String code;

    @Schema(description = "规则名称", example = "赵六")
    private String name;
    
    @Schema(description = "设备ID")
    private Long deviceId;
    
    @Schema(description = "设备编码")
    private String deviceCode;
    
    @Schema(description = "关联设备名称", example = "芋艿")
    private String deviceName;

    @Schema(description = "状态")
    private Byte enabled;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}

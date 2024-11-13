package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>能源集团统计 reqVO</h1>
 *
 * @author laona
 * 能源模块 全局入参
 * @since 2024-10-31
 */
@Schema(name = "能源集团统计 reqVO")
@Data
public class EnergyGroupCountReqVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 9192187235813031424L;

    //@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") 是前端->后端
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") 是后端->前端
    @Schema(description = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai", shape = JsonFormat.Shape.STRING)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai", shape = JsonFormat.Shape.STRING)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "日期格式 - 参见 com.sn.platform.framework.common.enums.DateIntervalEnum 时间间隔的枚举")
    @Trans(type = TransType.ENUM, ref = "interval")
    private DateIntervalEnum interval;

    @Schema(description = "能源类型 - 1:电 2:水 3:气")
    private Integer energyType;

    @Schema(description = "租户ID")
    private Long tenantId;

    @Schema(description = "统计用量类型 - 1:电量 2:水量")
    private Long usageType;

    @Schema(description = "统计费用类型 - 1:电费 2:水费")
    private Long priceType;

}

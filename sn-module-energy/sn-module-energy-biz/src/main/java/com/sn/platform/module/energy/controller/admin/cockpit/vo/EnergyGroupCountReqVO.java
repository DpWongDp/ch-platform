package com.sn.platform.module.energy.controller.admin.cockpit.vo;

import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>能源集团统计 reqVO</h1>
 * @author laona
 * @since 2024-10-31
 */
@Schema(name = "能源集团统计 reqVO")
@Data
public class EnergyGroupCountReqVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 9192187235813031424L;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
    /**
     * 日期格式
     * {@see com.sn.platform.framework.common.enums.DateIntervalEnum} 时间间隔的枚举
     */
    @Trans(type = TransType.ENUM, ref = "interval")
    private DateIntervalEnum interval;
}

package com.sn.platform.module.security.controller.admin.gtpspatrolling.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>能耗总览-今日安防事件(个)电子巡更任务(个)统计VO</h1>
 * @since 2024/2/26
 */
@Data
public class SecurityAndPatrolCountVO implements Serializable {
    /**
     * 总计
     */
    private BigDecimal total;
    /**
     * 未处理
     */
    private BigDecimal noDealWithTotal;

    /**
     * 处理中(个)
     */
    private BigDecimal handleTotal;
    /**
     *已完成(个)
     */
    private BigDecimal doneTotal;

}

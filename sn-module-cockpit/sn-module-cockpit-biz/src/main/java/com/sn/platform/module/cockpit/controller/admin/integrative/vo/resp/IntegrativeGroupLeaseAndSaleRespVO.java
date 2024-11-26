package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱-租赁合同/销售合同签约额 Response VO
 * @date 2024/11/25
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(集团侧)-租赁合同/销售合同签约额 Response VO")
public class IntegrativeGroupLeaseAndSaleRespVO {
    /**
     * 已完成数
     */
    private BigDecimal completed;

    /**
     * 未完成数
     */
    private BigDecimal uncompleted;

    /**
     * 总数
     */
    private BigDecimal total;

    /**
     * 趋势数据
     */
    private List<BigDecimal> data;

    public static IntegrativeGroupLeaseAndSaleRespVO of(){
        return IntegrativeGroupLeaseAndSaleRespVO.builder()
                .completed(BigDecimal.ZERO)
                .uncompleted(BigDecimal.ZERO)
                .total(BigDecimal.ZERO)
                .data(new ArrayList<>()).build();
    }
}

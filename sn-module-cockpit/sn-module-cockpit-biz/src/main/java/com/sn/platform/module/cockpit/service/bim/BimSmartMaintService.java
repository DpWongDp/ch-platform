package com.sn.platform.module.cockpit.service.bim;

import com.sn.platform.framework.common.pojo.CommonResult;

/**
 * @author lg
 * @date 2024/1/25
 */
public interface BimSmartMaintService {
    /**
     *bim-智慧运维-今日工单统计
     * @return 今日工单统计列表
     */
    public CommonResult  getOrderStatisticsByToday();
    /**
     *bim-智慧运维-今日工单类型
     * @return 今日工单类型列表
     */
    public CommonResult getOrderTypeStatisticsByToday();

    CommonResult getOrderVerticalChart();

    CommonResult getOrderListChart();
    CommonResult getOrderTrendServenDay();

    CommonResult getOrderTrendYear();
}

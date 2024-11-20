package com.sn.platform.module.cockpit.service.bim;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.OrderVerticalChartRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class BimSmartMaintServiceImpl implements BimSmartMaintService{
    @Resource
    private CenterOrderApi centerOrderApi;
    @Override
    public CommonResult getOrderStatisticsByToday() {
        return centerOrderApi.getOrderStatusByToday();
    }

    @Override
    public CommonResult getOrderTypeStatisticsByToday() {

        return centerOrderApi.getOrderTypeByToday();
    }

    @Override
    public CommonResult getOrderVerticalChart() {
        OrderVerticalChartRespDTO checkedData = centerOrderApi.getOrderVerticalChart().getCheckedData();
        if (checkedData.getXData() != null && checkedData.getXData().size() > 0) {
            List<String> xData = new ArrayList<>();
            for (String xDatum : checkedData.getXData()) {
                xData.add(xDatum.replace("告警", ""));
            }
            checkedData.setXData(xData);
        }
        return CommonResult.success(checkedData);
    }

    @Override
    public CommonResult getOrderListChart() {
        return  centerOrderApi.getOrderListChart();
    }

    @Override
    public CommonResult getOrderTrendServenDay() {
        return  centerOrderApi.getOrderTrendServenDay();
    }

    @Override
    public CommonResult getOrderTrendYear() {
        return  centerOrderApi.getOrderTrendYear();
    }
    //[
    //    {
    //        "value": 40,
    //        "name": "保养工单"
    //    },
    //    {
    //        "value": 40,
    //        "name": "告警工单"
    //    },
    //    {
    //        "value": 40,
    //        "name": "巡检工单"
    //    },
    //    {
    //        "value": 40,
    //        "name": "保修工单"
    //    }
    //]
}

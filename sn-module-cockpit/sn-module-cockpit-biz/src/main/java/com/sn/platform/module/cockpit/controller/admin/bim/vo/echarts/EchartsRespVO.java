package com.sn.platform.module.cockpit.controller.admin.bim.vo.echarts;

import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: Echarts响应对象
 * @date 2025/4/14
 */
@Data
@Builder
public class EchartsRespVO {

    private XAxis xAxis;

    private YAxis yAxis;

    private List<Series> series;

    public static EchartsRespVO of(List<String> xData, List<Object> yData) {
        XAxis x = new XAxis();
        x.setType("category");
        x.setData(xData);
        YAxis y = new YAxis();
        y.setType("value");
        Series s = new Series();
        s.setData(yData);
        s.setType("bar");
        List<Series> seriesList = List.of(s);
        return EchartsRespVO.builder()
                .xAxis(x)
                .yAxis(y)
                .series(seriesList).build();
    }

}

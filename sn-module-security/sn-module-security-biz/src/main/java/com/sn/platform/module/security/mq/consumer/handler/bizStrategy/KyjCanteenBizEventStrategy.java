package com.sn.platform.module.security.mq.consumer.handler.bizStrategy;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import com.sn.platform.module.assets.api.driver.event.biz.OrderBizEvent;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 客易捷智慧食堂事件报文
 */
@Component
public class KyjCanteenBizEventStrategy implements BizDataStrategy {

//    @Autowired
//    private BuildingFeign buildingFeign;

    @Override
    public void execute(BizDataChangeEvent event) {
        try {
            String response = event.getData();
            OrderBizEvent order = JSONUtil.toBean(response, OrderBizEvent.class);
//            this.buildingFeign.insert(order);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }





    @Override
    public String getDeviceType(){
        return "ARCH_CANTEEN";
    }


    @Override
    public void executeBatch(List<BizDataChangeEvent> event) {
        try {
            if (event.size()>0) {
                List<OrderBizEvent> insert = new ArrayList<>();
                for (BizDataChangeEvent bizDataChangeEvent : event) {
                    String response = bizDataChangeEvent.getData();
                    OrderBizEvent order = JSONUtil.toBean(response, OrderBizEvent.class);
                    insert.add(order);
                }
//                this.buildingFeign.insertBatch(insert);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
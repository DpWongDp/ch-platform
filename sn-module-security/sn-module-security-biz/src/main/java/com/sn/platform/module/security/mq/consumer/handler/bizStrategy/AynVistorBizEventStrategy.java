package com.sn.platform.module.security.mq.consumer.handler.bizStrategy;

import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class AynVistorBizEventStrategy implements BizDataStrategy {

//    @Autowired
//    private SecurityFeign securityFeign;

    @Override
    public void execute(BizDataChangeEvent event) {
        try {
//            String response = event.getData();
//            VisitorEvent visitor = JSONUtil.toBean(response, VisitorEvent.class);
//            this.securityFeign.insertVistorRecord(visitor);
        } catch (Exception e) {
            e.printStackTrace();

        }

    }


    @Override
    public String getDeviceType() {
        return "SCY_INVITE";
    }

    @Override
    public void executeBatch(List<BizDataChangeEvent> event) {
        try {
//            List<VisitorEvent> insertVisitorBatch = new ArrayList<>();
//            for (BizDataChangeEvent bizDataChangeEvent : event) {
//                String response = bizDataChangeEvent.getData();
//                VisitorEvent visitor = JSONUtil.toBean(response, VisitorEvent.class);
//                insertVisitorBatch.add(visitor);
//            }
//            this.securityFeign.insertVisitorBatch(insertVisitorBatch);
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

}

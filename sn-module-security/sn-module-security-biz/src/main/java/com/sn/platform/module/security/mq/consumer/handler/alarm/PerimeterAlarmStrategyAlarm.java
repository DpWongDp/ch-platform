// package com.sn.platform.module.security.mq.consumer.handler.alarm;
//
// import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
// import org.springframework.stereotype.Component;
//
// import java.util.List;
//
//
// @Component
// public class PerimeterAlarmStrategyAlarm implements AlarmDataStrategy {
//
// //    @Autowired
// //    PerimeterAlarmService perimeterAlarmService;
//
//     @Override
//     public void execute(AlarmDataEvent event) {
//         try {
// //            String response = event.getData();
// //            PerimeterAlarmEvent perimeterAlarmEvent = JSONUtil.toBean(response, PerimeterAlarmEvent.class);
// //            this.perimeterAlarmService.insert(perimeterAlarmEvent);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//
//     }
//
//     @Override
//     public String getDeviceType() {
//         return "SCY_INTRUSION_ALARM";
//     }
//
//     @Override
//     public void executeBatch(List<AlarmDataEvent> event) {
//         try {
// //            List<PerimeterAlarmEvent> insert = new ArrayList<>();
// //            if (event.size()>0) {
// //                for (AlarmDataEvent alarmDataEvent : event) {
// //                    String response = alarmDataEvent.getData();
// //                    PerimeterAlarmEvent perimeterAlarmEvent = JSONUtil.toBean(response, PerimeterAlarmEvent.class);
// //                    insert.add(perimeterAlarmEvent);
// //                }
// //            }
// //            this.perimeterAlarmService.insertBath(insert);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//     }
// }

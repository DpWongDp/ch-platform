// package com.sn.platform.module.security.mq.consumer.handler.alarm;
//
// import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
// import org.springframework.stereotype.Component;
//
// import java.util.List;
//
//
// @Component
// public class FrieAlarmStrategyAlarm implements AlarmDataStrategy {
//
// //    @Autowired
// //    FireAlarmService fireAlarmService;
//
//     @Override
//     public void execute(AlarmDataEvent event) {
//         try {
// //            String response = event.getData();
// //            AlarmFireEvent alarmFireEvent = JSONUtil.toBean(response, AlarmFireEvent.class);
// //            this.fireAlarmService.insert(alarmFireEvent);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//
//     }
//
//     @Override
//     public String getDeviceType() {
//         return "SCY_FIRE";
//     }
//
//     @Override
//     public void executeBatch(List<AlarmDataEvent> event) {
//         try {
// //            List<AlarmFireEvent> insert = new ArrayList<>();
// //            if (event.size() > 0) {
// //                for (AlarmDataEvent alarmDataEvent : event) {
// //                    String response = alarmDataEvent.getData();
// //                    AlarmFireEvent alarmFireEvent = JSONUtil.toBean(response, AlarmFireEvent.class);
// //                    insert.add(alarmFireEvent);
// //                }
// //            }
// //            this.fireAlarmService.insertBath(insert);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//     }
// }

// package com.sn.platform.module.security.mq.consumer.handler.alarm;
//
// import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
// import org.springframework.stereotype.Component;
//
// import java.util.List;
//
//
// @Component
// public class EmergencyAlarmStrategyAlarm implements AlarmDataStrategy {
//
// //    @Autowired
// //    EmergencyAlarmService emergencyAlarmService;
//
//     @Override
//     public void execute(AlarmDataEvent event) {
//         try {
// //            String response = event.getData();
// //            EmergencyAlarmEvent emergencyAlarmEvent = JSONUtil.toBean(response, EmergencyAlarmEvent.class);
// //            this.emergencyAlarmService.insert(emergencyAlarmEvent);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//
//     }
//
//     @Override
//     public String getDeviceType() {
//         return "SCY_EAS";
//     }
//
//     @Override
//     public void executeBatch(List<AlarmDataEvent> event) {
//         try {
// //            List<EmergencyAlarmEvent> insert = new ArrayList<>();
// //            if (event.size()>0) {
// //                for (AlarmDataEvent alarmDataEvent : event) {
// //                    String response = alarmDataEvent.getData();
// //                    EmergencyAlarmEvent emergencyAlarmEvent = JSONUtil.toBean(response, EmergencyAlarmEvent.class);
// //                    insert.add(emergencyAlarmEvent);
// //                }
// //            }
// //            this.emergencyAlarmService.insertBath(insert);
//         } catch (Exception e) {
//             e.printStackTrace();
//
//         }
//     }
// }

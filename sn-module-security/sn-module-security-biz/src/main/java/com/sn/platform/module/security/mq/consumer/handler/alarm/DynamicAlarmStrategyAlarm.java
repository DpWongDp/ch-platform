// package com.sn.platform.module.security.mq.consumer.handler.alarm;
//
// import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
// import org.springframework.stereotype.Component;
//
// import java.util.List;
//
// /**
//  * @author LLD
//  * @date 2023/6/5
//  */
// @Component
// public class DynamicAlarmStrategyAlarm implements AlarmDataStrategy {
//
// //    @Autowired
// //    private EventAlarmDao eventAlarmDao;
// //    @Autowired
// //    private AssetsFeign assetsFeign;
// //    @Autowired
// //    private RedisUtil redisUtil;
//
//     @Override
//     public void execute(AlarmDataEvent event) {
// //        JSONObject json = JSONUtil.parseObj(event.getData());
// //
// //        String deviceId = json.getStr("IdRtDevice");
// //        ResultBean<Device> result = assetsFeign.getLikeDeviceNameEn(deviceId);
// //        Device device = result.getData();
// //
// //        EventAlarm eventAlarm = new EventAlarm();
// //        eventAlarm.setId(IdGenerator.getGeneratorId());
// //        String eventCode = redisUtil.getCode("E");
// //        eventAlarm.setEventCode(eventCode);
// //        eventAlarm.setStatus("0");
// //        eventAlarm.setAlarmTime(DateUtil.parseDateTime(json.getStr("StartTime")));
// //        eventAlarm.setAlarmType("08");
// //        eventAlarm.setAlarmDevice(device);
// //        eventAlarm.setAlarmLevel(json.getStr("HigWarnLevel"));
// //        eventAlarm.setCreateBy("获取第三方生成");
// //        eventAlarm.setCreateTime(new Date());
// //        eventAlarm.setAlarmDesc(json.getStr("Content"));
// //
// //        eventAlarmDao.insert(eventAlarm);
//     }
//
//     @Override
//     public String getDeviceType() {
//         return "drive_http_zzsdynamic";
//     }
//
//     @Override
//     public void executeBatch(List<AlarmDataEvent> event) {
// //        List<EventAlarm> insert = new ArrayList<>();
// //        if (event.size()>0) {
// //            for (AlarmDataEvent alarmDataEvent : event) {
// //                JSONObject json = JSONUtil.parseObj(alarmDataEvent.getData());
// //
// //                String deviceId = json.getStr("IdRtDevice");
// //                ResultBean<Device> result = assetsFeign.getLikeDeviceNameEn(deviceId);
// //                Device device = result.getData();
// //
// //                EventAlarm eventAlarm = new EventAlarm();
// //                eventAlarm.setId(IdGenerator.getGeneratorId());
// //                String eventCode = redisUtil.getCode("E");
// //                eventAlarm.setEventCode(eventCode);
// //                eventAlarm.setStatus("0");
// //                eventAlarm.setAlarmTime(DateUtil.parseDateTime(json.getStr("StartTime")));
// //                eventAlarm.setAlarmType("08");
// //                eventAlarm.setAlarmDevice(device);
// //                eventAlarm.setAlarmLevel(json.getStr("HigWarnLevel"));
// //                eventAlarm.setCreateBy("获取第三方生成");
// //                eventAlarm.setCreateTime(new Date());
// //                eventAlarm.setAlarmDesc(json.getStr("Content"));
// //                insert.add(eventAlarm);
// //            }
// //        }
// //        eventAlarmDao.insertBath(insert);
//     }
// }

package com.sn.platform.module.security.mq.consumer.handler.bizStrategy;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import com.sn.platform.module.assets.api.driver.hik.entranceguard.*;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.convert.trafficrecord.TrafficRecordConvert;
import com.sn.platform.module.security.service.trafficrecord.TrafficRecordService;
import org.apache.commons.lang.StringUtils;
import org.joda.time.DateTime;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * 海康门禁事件报文
 */
@Component
public class HikEgBizEventStrategy implements BizDataStrategy {

//    @Autowired
//    private SecurityFeign securityFeign;
    //用于接收被动接收的业务数据
    String BUSINESS_DATA_PUSH = "BUSINESS_DATA_PUSH";
    //用于接收同步业务数据
    String BUSINESS_DATA_SYNC = "BUSINESS_DATA_SYNC";

    @Resource
    private TrafficRecordService trafficRecordService;

    @Override
    public void execute(BizDataChangeEvent event) {
        try {
            List<LatestTrafficRecord> latestTrafficRecords = new ArrayList<>();
            String type = event.getType();
            if (BUSINESS_DATA_PUSH.equals(type)) {
                String response = event.getData();
                Notify notify = JSONUtil.toBean(response, Notify.class);
                Params params = notify.getParams();
                List<Event> events = params.getEvents();
                for (Event e : events) {
                    LatestTrafficRecord latestTrafficRecord = createTrafficRecord(e);
                    latestTrafficRecords.add(latestTrafficRecord);
                }
            } else if (BUSINESS_DATA_SYNC.equals(type)) {
                String response = event.getData();
                List<DoorEventResponseVo> doorEventResponseVos = JSONUtil.toList(response, DoorEventResponseVo.class);
                for (DoorEventResponseVo e : doorEventResponseVos) {
                    LatestTrafficRecord trafficRecord = createTrafficRecord(e);
                    latestTrafficRecords.add(trafficRecord);
                }
            }
            if (latestTrafficRecords.size() >0) {
                List<TrafficRecordCreateReqVO> insert = TrafficRecordConvert.INSTANCE.convertDtoList(latestTrafficRecords);
                trafficRecordService.createTrafficRecordBatch(insert);
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private LatestTrafficRecord createTrafficRecord(Event e) {
        LatestTrafficRecord latestTrafficRecord = new LatestTrafficRecord();
        //事件详情数据
        String id = e.getEventId();
        Data data = e.getData();
        Integer userType = data.getUserType();
        //设置id
        latestTrafficRecord.setId(id);
        //设置人员类型
        latestTrafficRecord.setUserType(userType);
        latestTrafficRecord.setDevIndexCode(e.getSrcIndex());
        return latestTrafficRecord;
    }

    private LatestTrafficRecord createTrafficRecord(DoorEventResponseVo e) {
        LatestTrafficRecord latestTrafficRecord = new LatestTrafficRecord();
        BeanUtil.copyProperties(e, latestTrafficRecord);
        //事件详情数据
        String id = e.getEventId();
        latestTrafficRecord.setId(id);
        String eventTime = e.getEventTime();
        String receiveTime = e.getReceiveTime();
        if (StringUtils.isNotBlank(eventTime)){
            latestTrafficRecord.setEventTime(getDateByRFC3339(eventTime));
        }
        if (StringUtils.isNotBlank(receiveTime)){
            latestTrafficRecord.setReceiveTime(getDateByRFC3339(receiveTime));
        }
        return latestTrafficRecord;
    }
    public static LocalDateTime getDateByRFC3339(String dateStr) {
        DateTime dateTime = new DateTime(dateStr);
        long timeInMillis = dateTime.toCalendar(Locale.getDefault()).getTimeInMillis();
        Date date = new Date(timeInMillis);
        LocalDateTime re = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        return re;
    }

    @Override
    public String getDeviceType(){
        return "access";
    }

    @Override
    public void executeBatch(List<BizDataChangeEvent> event) {
        try {
            List<LatestTrafficRecord> latestTrafficRecords = new ArrayList<>();
            for (BizDataChangeEvent bizDataChangeEvent : event) {
                String type = bizDataChangeEvent.getType();
                if (BUSINESS_DATA_PUSH.equals(type)){
                    String response = bizDataChangeEvent.getData();
                    Notify notify = JSONUtil.toBean(response, Notify.class);
                    Params params = notify.getParams();
                    List<Event> events = params.getEvents();
                    for (Event e : events) {
                        LatestTrafficRecord latestTrafficRecord = createTrafficRecord(e);
                        latestTrafficRecords.add(latestTrafficRecord);
                    }
                }else if(BUSINESS_DATA_SYNC.equals(type)){
                    String response = bizDataChangeEvent.getData();
                    List<DoorEventResponseVo> doorEventResponseVos = JSONUtil.toList(response, DoorEventResponseVo.class);
                    for (DoorEventResponseVo e : doorEventResponseVos) {
                        LatestTrafficRecord trafficRecord = createTrafficRecord(e);
                        latestTrafficRecords.add(trafficRecord);
                    }
                }
            }
            if (latestTrafficRecords.size() >0) {
                List<TrafficRecordCreateReqVO> insert = TrafficRecordConvert.INSTANCE.convertDtoList(latestTrafficRecords);
                trafficRecordService.createTrafficRecordBatch(insert);
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}
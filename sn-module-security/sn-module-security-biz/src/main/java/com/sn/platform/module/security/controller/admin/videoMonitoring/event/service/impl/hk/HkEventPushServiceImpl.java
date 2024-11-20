package com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.impl.hk;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.EventCodeHikReqDTO;
import com.sn.platform.module.event.api.event.dto.EventCodeHikRespDTO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventCreateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory.EventPushFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.EventPushService;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.EventVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.Events;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.Params;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door.DoorEventData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door.ExtEventIdentityCardInfo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door.VisitorEventData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.intrusion.IntrusionEventData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson.KeyPersonData;
import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson.ResInfo;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.dal.mysql.trafficrecord.TrafficRecordMapper;
import com.sn.platform.module.security.enums.security.HKEventCode;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * 海康事件推送服务实现类
 * @author ZHH
 * @date 2023/8/4
 */

@Slf4j
@Service
public class HkEventPushServiceImpl implements EventPushService {
    @Autowired
    private AlarmEventService alarmEventService;

    @Autowired
    private DeviceApi deviceApi;

    @Autowired
    private CenterOrderApi centerOrderApi;

    @Autowired
    private TrafficRecordMapper trafficRecordS;

    @Autowired
    private AdminUserApi userApi;

    @Autowired
    private DeptApi deptApi;

    @Autowired
    private CarRecordService carRecordService;

    private final static String CODE = "HK";

    @PostConstruct
    private void init() {
        //注册类型
        EventPushFactory.register(CODE, this);
    }


    @Override
    public void intrusionEvent(EventVO eventVo) {
        try {
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            EventCodeHikReqDTO eventCodeHikReqDTO = new EventCodeHikReqDTO().setHikCode("131588").setIsReceive(1);
            CommonResult<List<EventCodeHikRespDTO>> eventToHik = centerOrderApi.findEventToHik(eventCodeHikReqDTO);
            if (eventToHik.getData().size()>0) {
                EventCodeHikRespDTO eventCodeHikRespDTO = eventToHik.getData().get(0);
                // 事件其它扩展信息
                events.forEach(security -> {
                    IntrusionEventData data = (IntrusionEventData) security.getData();
                    // 分析结果
                    List<Map<String, Object>> fielddetection = data.getFielddetection();
                    fielddetection.forEach(item -> {
                        //透传字段
                        Map<String, Object> targetAttrs = (Map<String, Object>) item.get("targetAttrs");
                        //构造告警记录
                        AlarmEventCreateReqVO createReqVO = new AlarmEventCreateReqVO();
                        createReqVO.setAlarmType(eventCodeHikRespDTO.getAlarmType());
                        createReqVO.setEventCode(security.getEventId());
                        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                        queryRespDTO.setDeviceCode((String) targetAttrs.get("deviceIndexCode"));
                        CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                        DeviceRespDTO deviceRespDTO = byDeviceCode.getData();
                        createReqVO.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                        createReqVO.setDeviceCode(deviceRespDTO.getDeviceCode());
                        createReqVO.setIsOrder(1);
                        createReqVO.setIsFalse(1);
                        createReqVO.setStatus(0);
                        String happenTime = security.getHappenTime();
                        createReqVO.setAlarmTime(LocalDateTime.now());
                        createReqVO.setAlarmLevel(security.getEventLvl());
                        createReqVO.setOrderCode(security.getEventId());
                        createReqVO.setOrderType(eventCodeHikRespDTO.getOrderType());
                        createReqVO.setOrderName(eventCodeHikRespDTO.getDescription());
                        createReqVO.setDevicePlace(deviceRespDTO.getDevicePlace());
                        createReqVO.setDevicePlaceId(deviceRespDTO.getDevicePlaceId());
                        createReqVO.setAlarmAddress(deviceRespDTO.getDevicePlace());
                        createReqVO.setDeviceNameEn(deviceRespDTO.getDeviceCode());
                        createReqVO.setDealType(0);
                        createReqVO.setDeviceName(deviceRespDTO.getDeviceName());
                        alarmEventService.createAlarmEvent(createReqVO);
                    });
                });
            }
        } catch (Exception e) {
            log.error("区域入侵告警事件推送异常", e);
        }
    }


    @Override
    public void keyPersonEvent(EventVO eventVo) {
        try {
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            EventCodeHikReqDTO eventCodeHikReqDTO = new EventCodeHikReqDTO().setHikCode("1644175361").setIsReceive(1);
            CommonResult<List<EventCodeHikRespDTO>> eventToHik = centerOrderApi.findEventToHik(eventCodeHikReqDTO);
            // 循环事件 获取抓拍信息等
            events.forEach(security -> {
                EventCodeHikRespDTO eventCodeHikRespDTO = eventToHik.getData().get(0);
                KeyPersonData data = (KeyPersonData) security.getData();
                // 触发重点人员识别事件的报警的抓拍点的信息
                List<ResInfo> resInfoList = data.getResInfoList();
                resInfoList.forEach(item->{
                    //构造告警记录
                    AlarmEventCreateReqVO createReqVO = new AlarmEventCreateReqVO();
                    createReqVO.setAlarmType(eventCodeHikRespDTO.getAlarmType());
                    createReqVO.setEventCode(security.getEventId());
                    DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                    queryRespDTO.setDeviceCode(item.getIndexCode());
                    CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                    DeviceRespDTO deviceRespDTO = byDeviceCode.getData();
                    createReqVO.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                    createReqVO.setDeviceCode(deviceRespDTO.getDeviceCode());
                    createReqVO.setIsOrder(1);
                    createReqVO.setIsFalse(1);
                    createReqVO.setStatus(0);
                    String happenTime = security.getHappenTime();
                    createReqVO.setAlarmTime(LocalDateTime.now());
                    createReqVO.setAlarmLevel(security.getEventLvl());
                    createReqVO.setOrderCode(security.getEventId());
                    createReqVO.setOrderType(eventCodeHikRespDTO.getOrderType());
                    createReqVO.setOrderName(eventCodeHikRespDTO.getDescription());
                    createReqVO.setDevicePlace(deviceRespDTO.getDevicePlace());
                    createReqVO.setDevicePlaceId(deviceRespDTO.getDevicePlaceId());
                    createReqVO.setAlarmAddress(deviceRespDTO.getDevicePlace());
                    createReqVO.setDeviceNameEn(deviceRespDTO.getDeviceCode());
                    createReqVO.setDealType(0);
                    createReqVO.setDeviceName(deviceRespDTO.getDeviceName());
                    alarmEventService.createAlarmEvent(createReqVO);
                });
            });
        } catch (Exception e) {
            log.error("重点人员事件推送异常", e);
        }
    }


    @Override
    public void monitoringPointOfflineEvent(EventVO eventVo) {
        try {
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            EventCodeHikReqDTO eventCodeHikReqDTO = new EventCodeHikReqDTO().setHikCode("TODO").setIsReceive(1);
            CommonResult<List<EventCodeHikRespDTO>> eventToHik = centerOrderApi.findEventToHik(eventCodeHikReqDTO);
            // 事件其它扩展信息
            events.forEach(security -> {
                EventCodeHikRespDTO eventCodeHikRespDTO = eventToHik.getData().get(0);
                //构造告警记录
                AlarmEventCreateReqVO createReqVO = new AlarmEventCreateReqVO();
                createReqVO.setAlarmType(eventCodeHikRespDTO.getAlarmType());
                createReqVO.setEventCode(security.getEventId());
                DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                queryRespDTO.setDeviceCode(security.getSrcIndex());
                CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                DeviceRespDTO deviceRespDTO = byDeviceCode.getData();
                createReqVO.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                createReqVO.setDeviceCode(deviceRespDTO.getDeviceCode());
                createReqVO.setIsOrder(1);
                createReqVO.setIsFalse(1);
                createReqVO.setStatus(0);
                String happenTime = security.getHappenTime();
                createReqVO.setAlarmTime(LocalDateTime.now());
                createReqVO.setAlarmLevel(security.getEventLvl());
                createReqVO.setOrderCode(security.getEventId());
                createReqVO.setOrderType(eventCodeHikRespDTO.getOrderType());
                createReqVO.setOrderName(eventCodeHikRespDTO.getDescription());
                createReqVO.setDevicePlace(deviceRespDTO.getDevicePlace());
                createReqVO.setDevicePlaceId(deviceRespDTO.getDevicePlaceId());
                createReqVO.setAlarmAddress(deviceRespDTO.getDevicePlace());
                createReqVO.setDeviceNameEn(deviceRespDTO.getDeviceCode());
                createReqVO.setDealType(0);
                createReqVO.setDeviceName(deviceRespDTO.getDeviceName());
                alarmEventService.createAlarmEvent(createReqVO);
            });
        } catch (Exception e) {
            log.error("监控点离线事件推送异常", e);
        }
    }

    @Override
    public void doorEvent(EventVO eventVo) {
        try {
            log.info("门禁事件推送数据====>" + eventVo);
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            // 事件其它扩展信息
            events.forEach(security -> {
                LinkedHashMap<String,Object> linkedHashMap = (LinkedHashMap<String, Object>) security.getData();
                JSONObject jsonObject = new JSONObject();
                for (String key : linkedHashMap.keySet()) {
                    jsonObject.put(key, linkedHashMap.get(key));
                }
                DoorEventData data = jsonObject.toJavaObject(DoorEventData.class);
//                DoorEventData data = (DoorEventData) security.getData();
                ExtEventIdentityCardInfo extEventIdentityCardInfo = data.getExtEventIdentityCardInfo();
                DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                queryRespDTO.setDeviceCode(security.getSrcIndex());
                CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                CommonResult<AdminUserRespDTO> userApiFromName = userApi.getFromName(extEventIdentityCardInfo.getName());
                TrafficRecordDO trafficRecord = TrafficRecordDO.builder()
                            .eventName("门禁记录")
                            .eventTime(LocalDateTime.parse(security.getHappenTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                            .crossPlace(byDeviceCode.getData().getDevicePlace())
                            .doorName(byDeviceCode.getData().getDeviceName())
                            .personName(extEventIdentityCardInfo.getName())
                            .eventDate(security.getHappenTime())
                            .userType(data.getUserType())
                            .inAndOutType(data.getExtEventInOut())
                            .picUri(data.getExtEventPictureURL())
                            .receiveTime(LocalDateTime.parse(security.getHappenTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                            .deviceId(byDeviceCode.getData().getDevicePlaceId())
                            .build();
                if (userApiFromName.getData() != null) {
                    trafficRecord.setPersonDept(String.valueOf(userApiFromName.getData().getDeptId()));
                    CommonResult<DeptRespDTO> dept = deptApi.getDept(userApiFromName.getData().getDeptId());
                    if (dept.getData() != null) {
                        trafficRecord.setPersonDept(String.valueOf(dept.getData().getName()));
                    }
                }
                trafficRecordS.insert(trafficRecord);
            });
        } catch (Exception e) {
            log.error("门禁事件推送异常", e);
        }
    }

    /**
     * 停车位事件
     * @param eventVo
     */
    @Override
    public void parkingEvent(EventVO eventVo) {
        try {
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            EventCodeHikReqDTO eventCodeHikReqDTO = new EventCodeHikReqDTO().setHikCode("131622").setIsReceive(1);
            CommonResult<List<EventCodeHikRespDTO>> eventToHik = centerOrderApi.findEventToHik(eventCodeHikReqDTO);
            // 事件其它扩展信息
            events.forEach(security -> {
                EventCodeHikRespDTO eventCodeHikRespDTO = eventToHik.getData().get(0);
                JSON eventDataJson=JSON.parseObject(security.getData().toString());

            });
        } catch (Exception e) {
            log.error("停车位事件推送异常", e);
        }
    }

    /**
     * 订阅访客事件
     *
     * @param eventVo
     */
    @Override
    public void visitorEvent(EventVO eventVo) {
            //解析推送过来的数据
            // params属性
            Params params = eventVo.getParams();
            // events事件信息
            List<Events> events = params.getEvents();
            // 事件其它扩展信息
            events.forEach(security -> {
                String passType = "";
                if (Objects.equals(security.getEventId(), HKEventCode.VISITOR_GER.getCode()))
                    passType = "1";
                else if (Objects.equals(security.getEventId(), HKEventCode.VISITOR_OUT.getCode()))
                    passType = "0";

                VisitorEventData EventData = JSON.parseObject(JSON.toJSONString(security.getData()), VisitorEventData.class);
                DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                queryRespDTO.setDeviceCode(security.getSrcIndex());
                CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                TrafficRecordDO trafficRecord = TrafficRecordDO.builder()
                        .picUri(EventData.getCaptureUrl())
                        .eventName("人员通行")
                        .eventTime(LocalDateTime.parse(security.getHappenTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                        .userType(EventData.getSex()== 2 ? 0: 1)
                        .userType(1)
                        .personName(EventData.getPersonName())
                        .inAndOutType(Integer.valueOf(passType))
                        .doorName(security.getSrcIndex())
                        .crossPlace(byDeviceCode.getData().getDevicePlace())
                        .receiveTime(LocalDateTime.parse(security.getHappenTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                        .build();
                trafficRecordS.insert(trafficRecord);
            });
    }
}

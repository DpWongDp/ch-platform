package com.sn.platform.module.security.mq.consumer;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.event.core.deal.EventSubject;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.EventCodeHikReqDTO;
import com.sn.platform.module.event.api.event.dto.EventCodeHikRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmDataEventDTO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventCreateReqVO;
import com.sn.platform.module.security.controller.admin.utils.HikDateUtils;
import com.sn.platform.module.security.enums.security.HikEventTypeEnum;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author ZHH
 * @description 安全告警数据接入
 * @date 2024/7/25 11:36
 */
@Slf4j
@Component
public class AlarmSecurityInfoHandler {

    @Autowired
    private AlarmEventService alarmEventService;
    @Autowired
    private DeviceApi deviceApi;
    @Autowired
    private CenterOrderApi centerOrderApi;
    private EventSubject subject;

    @Value("${bim.bimUrl}")
    private String bimUrl;

    @Value("${bim.isPushBim}")
    private boolean isPushBim;

    @Value("${hk.hostIp}")
    private String hostIp ;

    @Value("${hk.imageUrl}")
    private String imageUrl ;

    /**
     * 推送考核到事件中心
     * @param event
     */
    @Async("taskExecutor")
    @EventListener
    public void pushToEvent(AlarmDataEvent event) {
        this.onAlarmEvent(event);
    }

    public void onAlarmEvent(AlarmDataEvent event) {
        if (event != null) {
            Map<String, Object> eventMap = JSON.parseObject(event.getData(), new TypeReference<HashMap<String, Object>>() {
            });
            JSONArray data = JSONUtil.parseObj(JSONUtil.parseObj(eventMap).get("params")).getJSONArray("events");
            Object eventTypeString = JSONUtil.parseObj(JSONUtil.parseObj(eventMap).get("params")).get("eventType");
            String eventType = null;
            if (ObjectUtil.isNotNull(eventTypeString) && StringUtils.isNumeric(eventTypeString.toString()) && Integer.parseInt(eventTypeString.toString()) > 0) {
                eventType = eventTypeString.toString();
            }
            log.error("事件详情数据批量处理：{}", data.toString());
            List<SecurityAlarmDataEventDTO> eventDetailVOS = new ArrayList<>();
            if (data.size() > 0) {
                //安全告警数据数据解析转换
                for (Object datum : data) {
                    SecurityAlarmDataEventDTO te = JsonUtils.parseObject(datum.toString(), SecurityAlarmDataEventDTO.class);
                    JSONObject picData = JSONObject.parseObject(datum.toString());
                    if (te == null) {
                        te = new SecurityAlarmDataEventDTO();
                    }
                    if (StringUtils.isNotBlank(te.getEventType()) && StringUtils.isNumeric(te.getEventType()) && Integer.parseInt(te.getEventType()) > 0) {
                        eventType = te.getEventType();
                    }
                    te.buildData(picData);
                    eventDetailVOS.add(te);
                }
            }
            String finalEventType = eventType;
            String typeCode = event.getTypeCode();
            if (StringUtils.isNotBlank(typeCode) &&  StringUtils.isNotBlank(finalEventType)) {
                eventDetailVOS.forEach(securityAlarmDataEventDTO -> {
                    AlarmEventCreateReqVO createReqVO = new AlarmEventCreateReqVO();
                    String happenTime = securityAlarmDataEventDTO.getHappenTime();
                    if (StringUtils.isNotBlank(happenTime)) {
                        createReqVO.setAlarmTime(HikDateUtils.getDateByRFC3339(happenTime));
                    }else {
                        createReqVO.setAlarmTime(LocalDateTime.now());
                    }
                    log.error("事件详情数据批量处理：{}", finalEventType);
                    EventCodeHikReqDTO eventCodeHikReqDTO = new EventCodeHikReqDTO().setHikCode(finalEventType).setIsReceive(1);
                    CommonResult<List<EventCodeHikRespDTO>> eventToHik = centerOrderApi.findEventToHik(eventCodeHikReqDTO);
                    if (eventToHik.getData().size() > 0 ) {
                        EventCodeHikRespDTO eventCodeHikRespDTO = eventToHik.getData().get(0);
                        createReqVO.setAlarmType(eventCodeHikRespDTO.getAlarmType());
                        //默认告警等级
                        createReqVO.setAlarmLevel(1);
                        createReqVO.setEventCode(securityAlarmDataEventDTO.getEventId());
                        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                        queryRespDTO.setDeviceCode(securityAlarmDataEventDTO.getSrcIndex());
                        CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
                        if (byDeviceCode.isError()) {
                            throw exception("请检查是否存在该设备：" + securityAlarmDataEventDTO.getSrcIndex());
                        }
                        DeviceRespDTO deviceRespDTO = byDeviceCode.getData();
                        //构造安全告警记录入库属性
                        buildParam(createReqVO, deviceRespDTO, securityAlarmDataEventDTO, eventCodeHikRespDTO);
                        if (securityAlarmDataEventDTO.getData() != null && StringUtils.isBlank(securityAlarmDataEventDTO.getData().getImageUrl()) && StringUtils.isBlank(securityAlarmDataEventDTO.getData().getUrl())) {
                            //构造图片url
                            buildImage(securityAlarmDataEventDTO, eventCodeHikRespDTO);
                        }
                        //转换图片无法显示问题
                        if (securityAlarmDataEventDTO.getData() != null) {
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getImageUrl())) {
                                createReqVO.setPhotoUrl(securityAlarmDataEventDTO.getData().getImageUrl());
                                if (!securityAlarmDataEventDTO.getData().getImageUrl().contains(hostIp.replace(":443", ""))) {
                                    createReqVO.setPhotoUrl(imageUrl + securityAlarmDataEventDTO.getData().getImageUrl());
                                }
                            }
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getUrl())) {
                                createReqVO.setPhotoUrl(securityAlarmDataEventDTO.getData().getUrl());
                                if (!securityAlarmDataEventDTO.getData().getUrl().contains(hostIp.replace(":443", ""))) {
                                    createReqVO.setPhotoUrl(imageUrl + securityAlarmDataEventDTO.getData().getUrl());
                                }
                            }
                            //车牌号与速度维护
                            Map<String, Object> dataMap = new HashMap<>();
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getSpeed())) {
                                dataMap.put("速度", securityAlarmDataEventDTO.getData().getSpeed());
                            }
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getPlateNo())) {
                                dataMap.put("车牌号", securityAlarmDataEventDTO.getData().getPlateNo());
                            }
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getCurTemperature())) {
                                dataMap.put("温度", securityAlarmDataEventDTO.getData().getCurTemperature());
                            }
                            if (StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getFireMaxTemperature())) {
                                dataMap.put("温度", securityAlarmDataEventDTO.getData().getFireMaxTemperature());
                            }
                            if (dataMap.size() > 0) {
                                createReqVO.setAlarmDesc(JSONUtil.toJsonStr(dataMap));
                            }
                        }
                        createReqVO.setDeviceName(deviceRespDTO.getDeviceName());
                        if (securityAlarmDataEventDTO.getData() != null && (StringUtils.isNotBlank(createReqVO.getPhotoUrl()))) {
                            // 安全告警入库
                            alarmEventService.createAlarmEvent(createReqVO);
                        }
                    }
                });
            }
        }
    }

    private void buildParam(AlarmEventCreateReqVO createReqVO, DeviceRespDTO deviceRespDTO, SecurityAlarmDataEventDTO securityAlarmDataEventDTO, EventCodeHikRespDTO eventCodeHikRespDTO) {
        createReqVO.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        createReqVO.setDeviceCode(securityAlarmDataEventDTO.getSrcIndex());
        createReqVO.setIsOrder(1);
        createReqVO.setIsFalse(1);
        createReqVO.setStatus(0);
        createReqVO.setOrderCode(securityAlarmDataEventDTO.getEventId());
        createReqVO.setOrderType(eventCodeHikRespDTO.getOrderType());
        createReqVO.setOrderName(eventCodeHikRespDTO.getDescription());
        createReqVO.setDevicePlace(deviceRespDTO.getDevicePlace());
        createReqVO.setDevicePlaceId(deviceRespDTO.getDevicePlaceId());
        createReqVO.setAlarmAddress(deviceRespDTO.getDevicePlace());
        createReqVO.setDeviceNameEn(securityAlarmDataEventDTO.getSrcIndex());
        createReqVO.setDealType(0);
    }

    private static void buildImage(SecurityAlarmDataEventDTO securityAlarmDataEventDTO, EventCodeHikRespDTO eventCodeHikRespDTO) {
        if (eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.HMD.getDescribe()) || eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.CS.getDescribe()) || eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.WT.getDescribe()) || eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.NX.getDescribe())) {
            if (org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getPicUrl().getVehiclePicUrl())) {
                securityAlarmDataEventDTO.getData().setImageUrl(securityAlarmDataEventDTO.getData().getPicUrl().getVehiclePicUrl());
            }
        }
        if (eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.ZD_RY_SB.getDescribe()) || eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.MS_RY_SB.getDescribe())) {
            if (ObjectUtil.isNotNull(securityAlarmDataEventDTO.getData().getFaceRecognitionResult()) && ObjectUtil.isNotNull(securityAlarmDataEventDTO.getData().getFaceRecognitionResult().getSnap()) && org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getFaceRecognitionResult().getSnap().getFaceUrl())) {
                securityAlarmDataEventDTO.getData().setImageUrl(securityAlarmDataEventDTO.getData().getFaceRecognitionResult().getSnap().getFaceUrl());
            }
        }
        if (eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.YH_JC.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.DH_JC.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.WD_BJ.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.DD.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.LG.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.RY_JJ.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.LK_QU.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.JR_QY.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.YJ_ZC.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.RS_YC.getDescribe()) ||
                eventCodeHikRespDTO.getDescription().equals(HikEventTypeEnum.QY_RQ.getDescribe())
        ) {
            if (securityAlarmDataEventDTO.getData().getCommonPic() != null && org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getVisiblePicUrl())) {
                securityAlarmDataEventDTO.getData().setImageUrl(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getVisiblePicUrl());
            }
            if (securityAlarmDataEventDTO.getData().getCommonPic() != null && org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getImageUrl())) {
                securityAlarmDataEventDTO.getData().setImageUrl(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getImageUrl());
            }
            if (securityAlarmDataEventDTO.getData().getCommonPic() != null && org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getCurTemperature())) {
                securityAlarmDataEventDTO.getData().setCurTemperature(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getCurTemperature());
            }
            if (securityAlarmDataEventDTO.getData().getCommonPic() != null && org.apache.commons.lang3.StringUtils.isNotBlank(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getFireMaxTemperature())) {
                securityAlarmDataEventDTO.getData().setFireMaxTemperature(securityAlarmDataEventDTO.getData().getCommonPic().get(0).getFireMaxTemperature());
            }
        }
        if(securityAlarmDataEventDTO.getLinkageResult() != null && securityAlarmDataEventDTO.getLinkageResult().size() > 0 && securityAlarmDataEventDTO.getLinkageResult().get(0).getPic().size() > 0 && securityAlarmDataEventDTO.getLinkageResult().get(0).getPic().get(0).getPicUrls().length > 0 ){
            securityAlarmDataEventDTO.getData().setImageUrl(securityAlarmDataEventDTO.getLinkageResult().get(0).getPic().get(0).getPicUrls()[0]);
        }
    }
}

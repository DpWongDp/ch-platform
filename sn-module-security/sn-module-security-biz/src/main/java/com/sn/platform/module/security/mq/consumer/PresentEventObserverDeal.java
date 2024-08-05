package com.sn.platform.module.security.mq.consumer;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.event.core.deal.EventObserver;
import com.sn.platform.framework.event.core.deal.EventSubject;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.driver.event.PresentDataEvent;
import com.sn.platform.module.assets.api.driver.model.DeviceReportModel;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.dto.MeteringReqDTO;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.security.enums.security.CommonMapEnum;
import lombok.extern.slf4j.Slf4j;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/28 19:00
 */
@Component
@Slf4j
public class PresentEventObserverDeal implements EventObserver{

    private EventSubject subject;

    @Autowired
    private DeviceApi deviceApi;


    @Autowired
    private MeteringApi meteringApi;

    public PresentEventObserverDeal(EventSubject subject) {
        this.subject = subject;
        this.subject.registerObserver(this, MessageTypeEnum.PROPERTY_MESSAGE);
    }

    public PresentEventObserverDeal() {
    }

    @Override
    public void onSecurityEvent(EventSecurityMessage event) {
        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.PROPERTY_MESSAGE.getCode())) {
            PresentDataEvent createReqVO = JSON.parseObject(event.getPayload(), PresentDataEvent.class);
            BeanUtils.copyProperties(event, createReqVO);
            long startTime = System.currentTimeMillis();
            this.onPresentEvent(createReqVO);
            // 结束时间
            long endTime = System.currentTimeMillis();
            log.error("属性数据批量处理：{} 执行时长：{} 毫秒", createReqVO, (endTime - startTime));
        }
    }

    @Override
    public void onEvent(EventMessage eventMessage) {

    }

    public void onPresentEvent(PresentDataEvent event) {
        String deviceCode = event.getDeviceCode();
        EnergyTypeConstants energy = EnergyTypeConstants.of(event.getTypeCode());
        Map<String, Object> data = JSON.parseObject(event.getData(), new TypeReference<HashMap<String, Object>>() {});
        if (data != null && data.get(CommonMapEnum.VALUE.getCode()) != null) {
            DeviceReportModel reportModel = DeviceReportModel.builder()
                    .value(data.get(CommonMapEnum.VALUE.getCode()).toString())
                    .timestamp(LocalDateTime.ofInstant(Instant.ofEpochMilli((Long) data.get(CommonMapEnum.TIMESTAMP.getCode())), ZoneId.systemDefault()))
                    .build();
            DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
            queryRespDTO.setDeviceCode(deviceCode);
            CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(queryRespDTO);
            if (byDeviceCode.isSuccess()) {
                save(byDeviceCode.getData(), reportModel, energy.getKey());
            }
        }
    }


    /**
     * <h2>将设备实时数据保存到 redis 中</h2>
     *
     * @param attr  {@linkplain String} 设备属性
     * @param value {@linkplain String} 属性值
     */
    private Map<String, DeviceReportModel> cachePresentData(String attr, String value) {
        if (StrUtil.isNotBlank(attr) && StrUtil.isNotBlank(value)) {
            Map<String, DeviceReportModel> datas = MapUtil.newHashMap();
            DeviceReportModel reportModel = DeviceReportModel.builder()
                    .value(value)
                    .timestamp(LocalDateTime.now())
                    .build();
            datas.put(attr, reportModel);
            return datas;
        }
        return null;
    }

    public void save(DeviceRespDTO device, DeviceReportModel model, Integer typeCode) {
        final String deviceCode = device.getDeviceCode();
        List<MeteringReqDTO> recordList = new ArrayList<>();
        MeteringReqDTO energyMeteringRecord = new MeteringReqDTO();
        energyMeteringRecord.setDeviceCode(deviceCode);
        energyMeteringRecord.setType(typeCode);
        energyMeteringRecord.setValue(new BigDecimal(model.getValue()));
        LocalDateTime date = Optional.ofNullable(model.getTimestamp()).orElse(LocalDateTime.now());
        energyMeteringRecord.setCollectionTime(date);
        energyMeteringRecord.setYear(date.getYear());
        energyMeteringRecord.setMonth(date.getMonth().getValue());
        energyMeteringRecord.setDay(date.getDayOfMonth());
        energyMeteringRecord.setHour(date.getHour());
        energyMeteringRecord.setMinute(date.getMinute());
        energyMeteringRecord.setDeviceId(device.getId());
        recordList.add(energyMeteringRecord);
        meteringApi.insertMettering(recordList);
    }

    public static LocalDateTime getDateByRFC3339(String dateStr) {
        DateTime dateTime = new DateTime(dateStr);
        long timeInMillis = dateTime.toCalendar(Locale.getDefault()).getTimeInMillis();
        Date date = new Date(timeInMillis);
        LocalDateTime re = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        return re;
    }
}

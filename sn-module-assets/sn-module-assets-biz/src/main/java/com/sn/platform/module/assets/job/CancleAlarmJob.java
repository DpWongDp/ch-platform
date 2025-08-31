package com.sn.platform.module.assets.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.mq.producer.RulesEngineProducer;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmRecordPageReqDTO;
import com.sn.platform.module.security.api.security.dto.AlarmRecordRespDTO;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

import static com.sn.platform.module.rule.enums.MessageTypeEnum.RULE_MESSAGE;

@Component
@AllArgsConstructor
@Slf4j
public class CancleAlarmJob {

    private final SecurityApi securityApi;
    private final RedisUtil redisUtil;
    private final RulesEngineProducer engineEventProducer;
    private final DeviceMapper deviceMapper;


    @XxlJob("cancelAlarmJob")
    public void cancelAlarmJob() {
        AlarmRecordPageReqDTO pageReqVO = new AlarmRecordPageReqDTO();
        pageReqVO.setStatus(0);
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(1000);
        PageResult<AlarmRecordRespDTO> pageResult = securityApi.getAlarmRecordPage(pageReqVO).getCheckedData();
        if(pageResult != null && CollUtil.isNotEmpty(pageResult.getList())){
            for (AlarmRecordRespDTO alarmRecord : pageResult.getList()) {
                String deviceStr = redisUtil.getStr("device_id:"+alarmRecord.getDeviceId());
                DeviceDO deviceDO = null;
                if(deviceStr == null){
                    deviceDO = deviceMapper.selectById(alarmRecord.getDeviceId());
                    if(deviceDO == null) continue;
                    //缓存一天
                    redisUtil.set("device_id:"+alarmRecord.getDeviceId(),JSONUtil.toJsonStr(deviceDO), 60 * 60 * 24);
                }else{
                    deviceDO = JSONUtil.toBean(deviceStr, DeviceDO.class);
                }

                if(deviceDO == null) continue;

                String redisKey = "device:properties:" + deviceDO.getProductId() + ":" + deviceDO.getDeviceCode();
                try {
                    // 5. 批量获取Redis属性数据
                    Map<String, String> redisProperties = redisUtil.redisTemplate.opsForHash().entries(redisKey);
                    sendRulesMessage(deviceDO,redisProperties);
                } catch (Exception e) {
                    log.error("组装规则引擎数据推送到规则引擎报错",e);
                }
            }
        }
    }


    /**
     * 发送所有规则引擎模块相关的消息
     * @param device 设备信息
     * @param properties 原始信息
     */
    public void sendRulesMessage(DeviceDO device, Map<String,String> properties){
        if(ObjectUtil.isNull(properties)){
            log.warn("[properties]实时数据为空,不触发规则引擎！");
            return;
        }
        Map<String,Object> payload = Maps.newHashMap();
        properties.entrySet().forEach(entry -> {
            Map<String,Object> value = JSONUtil.toBean(entry.getValue(),Map.class);
            payload.put("attr",entry.getKey());
            payload.put("value",value.get("value"));
        });
        // payload : {"attr": "modelCode", "value": "20"}
        CustomMessage ruleMessage = CustomMessage.builder()
                .messageId(IdUtil.fastSimpleUUID())
                .thingId(device.getThirdId())
                .messageType(RULE_MESSAGE)
                .payload(payload)
                .timestamp(System.currentTimeMillis())
                .tenantId(device.getTenantId())
                .build();
        log.info("构建规则数据={}",JSONUtil.toJsonStr(ruleMessage));
        engineEventProducer.sendRulesMessage(ruleMessage);
    }

}

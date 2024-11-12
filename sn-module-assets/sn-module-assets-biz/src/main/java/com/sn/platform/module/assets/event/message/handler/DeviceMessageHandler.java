package com.sn.platform.module.assets.event.message.handler;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.DeviceDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.enums.DeviceLogTypeEnum;
import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import com.sn.platform.framework.es.mapper.DeviceDocumentMapper;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.dto.EnergyTimedMessageVO;
import com.sn.platform.module.assets.controller.admin.device.vo.PropertyTemplateParamVO;
import com.sn.platform.module.assets.controller.admin.device.vo.TemplateParamVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.AssetsTopicConstants;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.mq.producer.EnergyTimedMessageProducer;
import com.sn.platform.module.assets.mq.producer.RulesEngineProducer;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import lombok.extern.slf4j.Slf4j;
import org.apache.groovy.util.Maps;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static com.sn.platform.module.rule.enums.MessageTypeEnum.RULE_MESSAGE;

/**
 * 设备消息异步处理类
 * @author LLD
 * @date 2024/7/17
 */
@Slf4j
@Component
public class DeviceMessageHandler {

    /**
     * 当前电表读数,详细见物模型
     */
    private static final String ELECTRICITY_VALUE_MODEL_CODE = "EPA";
    /**
     * 能源设备产品分类 code
     */
    private static final String ENERGY_PRODUCT_CATEGORY_CODE = "ENERGY_SYSTEM";
    @Value("${defaultPrefix}")
    private String defaultPrefix;
    private final DeviceService deviceService;
    private final RulesEngineProducer engineEventProducer;
    private final DeviceDocumentMapper deviceDocumentMapper;
    private final PropertyDocumentMapper propertyDocumentMapper;
    private final RedisUtil redisUtil;
    private final EnergyTimedMessageProducer energyTimedMessageProducer;

    @SuppressWarnings("ALL")
    public DeviceMessageHandler(DeviceService deviceService, RulesEngineProducer engineEventProducer,
                                RedisUtil redisUtil,
                                DeviceDocumentMapper deviceDocumentMapper, PropertyDocumentMapper propertyDocumentMapper,
                                EnergyTimedMessageProducer energyTimedMessageProducer){

        this.deviceService = deviceService;
        this.engineEventProducer = engineEventProducer;
        this.deviceDocumentMapper = deviceDocumentMapper;
        this.propertyDocumentMapper = propertyDocumentMapper;
        this.redisUtil = redisUtil;
        this.energyTimedMessageProducer = energyTimedMessageProducer;
    }

    /**
     * 设备消息事件处理 <br>
     * NOTICE: <h1>当前事件处理禁止使用异步</h1>
     * @param event 事件entity
     */
    @EventListener
    public void deviceMessageHandler(DeviceMessageEvent event){
        DeviceDataChangeVO payload = event.getPayload();
        // FIXME: 这里需要每次都对设备进行一个查询，可以考虑将设备信息缓存到Redis
        // 根据第三方标识去查到平台对应的设备数据
        DeviceDO deviceDO = getDeviceByUnclearCode(payload.getThingId());
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("存在平台未录入的设备上报数据，设备第三方标识：[{}],消息丢弃：[{}]",payload.getThingId(),
                    JSONUtil.toJsonStr(payload));
            return;
        }
        // 2024年11月11日：业务平台不保存物模型数据上报日志
        // 保存所有设备上报原始数据到ES
        // this.saveMessageToES(deviceDO, JSONUtil.toJsonStr(payload));

        // 处理属性上报数据
        this.handlerPropertyMessage(deviceDO, event);

        // 发送所有规则引擎模块相关的消息
        this.sendRulesMessage(payload, deviceDO.getDeviceCode());
        
        // TODO 处理事件上报数据
        // TODO 处理服务上报数据
    }

    /**
     * 处理设备属性消息
     * @param device 设备信息
     * @param event 上报的原始数据
     */
    public void handlerPropertyMessage(DeviceDO device, DeviceMessageEvent event){
        DeviceDataChangeVO payload = event.getPayload();
        if(CollectionUtil.isEmpty(payload.getProperties())){
            // 没有设备属性数据上报不处理
            log.debug("收到没有设备属性数据的消息，属性方法不做处理！原始数据:[{}]",JSONUtil.toJsonStr(event));
            return;
        }
        // 2024年11月11日：业务平台不保存物模型数据上报日志
        // ================设备数据-单个物模型落库ES===========================
        // this.handlerPropertiesData(event, device);

        // ================能源数据处理落库ES===========================
        this.handlerEnergyData(event, device);
    }

    /**
     * 处理设备属性上报数据
     * @param event 原始数据
     * @param device 设备信息
     */
    public void handlerPropertiesData(DeviceMessageEvent event, DeviceDO device) {
        TemplateParamVO metadata = JSON.parseObject(device.getDeriveMetadata(), TemplateParamVO.class);
        if (ObjectUtil.isNull(metadata) || ObjectUtil.isNull(metadata.getProperty())) {
            log.warn("设备物模型配置信息不存在，数据丢弃！设备ID:[{}]", device.getId());
            return;
        }
        Map<String, Object> properties = event.getPayload().getProperties();
        // 解析物模型数据，1.上报类型不一致的数据丢弃 2.上报不存在的属性丢弃
        if (analyzeModelData(device.getId(), metadata, properties)) {
            // property_* 所有属性信息,保存单独物模型数据到 ES
            this.saveSingleModelMessageToES(properties, device);
        }
    }

    /**
     * 解析物模型数据
     * @param deviceId 设备ID
     * @param metadata 物模型配置
     * @param prop 待解析属性
     * @return 解析结果 true 通过 false 不通过
     */
    public Boolean analyzeModelData(Long deviceId, TemplateParamVO metadata, Map<String, Object> prop) {
        List<PropertyTemplateParamVO> metaProperty = metadata.getProperty();
        boolean anyMatch = metaProperty.stream().anyMatch(p -> prop.containsKey(p.getPropertyCode()));
        if (anyMatch) {
            // TODO 是否需要对数据类型单独解析？
            return true;
        }
        log.warn("设备数据上报的物模型不存在，上报属性数据丢弃！设备ID:[{}],上报属性值:[{}]", deviceId, JSONUtil.toJsonStr(prop));
        return false;
    }

    /**
     * 能源数据入库处理
     * @param event 原始数据
     * @param device 设备信息
     */
    public void handlerEnergyData(DeviceMessageEvent event, DeviceDO device) {
        // 产品分类信息
        ProductCategoryRespVO productCategory = deviceService.getProductCategory(device.getId());
        // 校验是否为能源设备数据
        if (ObjectUtil.isNull(productCategory) || StrUtil.isBlank(productCategory.getCategoryCode())
                || !StrUtil.equals(productCategory.getCategoryCode(), ENERGY_PRODUCT_CATEGORY_CODE)) {
            log.debug("[handlerEnergyData] 当前设备 ID = [{}], productCategoryCode: [{}], 不是能源设备，不进行能源设备数据入库处理!",
                    device.getId(), productCategory.getCategoryCode());
            // 不是能源数据，不做处理
            return;
        }
        // 正向有功功率(FAP) 即为当前水电气表读数
        Map<String, Object> properties = event.getPayload().getProperties();
        // 查看仪表类型
        EnergyTypeEnum meterType = event.getMeterType();
        if (ObjectUtil.isNull(meterType) || !meterType.isEnergyMeter()) {
            log.debug("[handlerEnergyData] 当前设备 ID = [{}], productCategoryCode: [{}], energyType: [{}], 不是能源设备，不进行能源设备数据入库处理!",
                    device.getId(), productCategory.getCategoryCode(), meterType);
            return;
        }
        // 移除仪表类型
        properties.remove("energyType");
        for (Map.Entry<String, Object> entry : properties.entrySet()) {
            // 判断是否具有能源仪表读数物模型标识
            if (!ELECTRICITY_VALUE_MODEL_CODE.equals(entry.getKey())) {
                continue;
            }
            String redisKey = RedisKeyConstants.ENERGY_DEVICE_TIMED + ":" + device.getId();
            // 校验Redis数据是否存在，不存在则推送MQ延时队列（暂定1小时）
            if (!redisUtil.hasKey(redisKey)) {
                energyTimedMessageProducer.sendDelayMessage(defaultPrefix + AssetsTopicConstants.ENERGY_TIMED_MESSAGE_PRODUCER,
                        JSONUtil.toJsonStr(new EnergyTimedMessageVO(redisKey)), 10 * 1000L);
            }
            
            BaseMessage baseMessage = BaseMessage.of();
            baseMessage.setMessageId(IdUtil.fastSimpleUUID());
            // 记录能源类型，用于区分水电表
            baseMessage.setMeterType(meterType.getId());
            baseMessage.setPayload(JSONUtil.toJsonStr(Maps.of(entry.getKey(), entry.getValue())));
            baseMessage.setTimestamp(LocalDateTimeUtils.getTimestamp());
            baseMessage.setThingId(device.getThirdId());
            // 有则进行设置
            redisUtil.set(redisKey, JSONUtil.toJsonStr(baseMessage));
        }
    }

    /**
     * 发送所有规则引擎模块相关的消息
     * @param payload 原始数据
     * @param deviceCode 设备code
     */
    public void sendRulesMessage(DeviceDataChangeVO payload, String deviceCode){
        // 所有数据都需要发送到规则引擎模块 2024年3月22日
        if (ObjectUtil.isNotNull(payload) && CollUtil.isNotEmpty(payload.getProperties())) {
            // payload : {"attr": "modelCode", "value": "20"}
            Map<String, Object> map = payload.getProperties();
            CustomMessage ruleMessage = CustomMessage.builder()
                    .messageId(IdUtil.fastSimpleUUID())
                    // 这里传递的值是 deviceCode
                    .thingId(deviceCode)
                    .messageType(RULE_MESSAGE)
                    .payload(map)
                    .timestamp(System.currentTimeMillis())
                    .tenantId(TenantContextHolder.getTenantId())
                    .build();
            engineEventProducer.sendRulesMessage(ruleMessage);
        }
    }

    /**
     * 保存当前单个物模型数据到 ES 中
     * properties_* 所有物模型信息
     * 索引: properties_{产品ID}_{yyyy_MM}
     */
    private void saveSingleModelMessageToES(Map<String, Object> prop, DeviceDO deviceDO) {
        for(Map.Entry<String, Object> entry : prop.entrySet()){
            String modelCode = entry.getKey();
            String modelValue = String.valueOf(entry.getValue());
            // 当前时间，统一时间
            LocalDateTime nowDateTime = LocalDateTimeUtils.now();

            String id = IdUtil.fastSimpleUUID();
            PropertyDocument propertyDocument = new PropertyDocument();
            propertyDocument.setLogId(id);
            propertyDocument.setDeviceId(String.valueOf(deviceDO.getId()));
            propertyDocument.setProperty(modelCode);
            if(entry.getValue() instanceof Number val){
                propertyDocument.setNumberValue(new BigDecimal(String.valueOf(val)));
            }
            propertyDocument.setValue(modelValue);
            propertyDocument.setCreateTime(nowDateTime);
            propertyDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));

            // 保存到 ES(properties_{产品ID}_{yyyy_MM})
            String indexName = PropertyDocumentMapper.getAndFormatIndexNameSupplier2.get(deviceDO.getProductId(), nowDateTime);

            // 保证索引存在，并缓存索引信息，10分钟过期
            PropertyDocumentMapper.checkAndCreateIndex(
                    indexName::toString,
                    deviceDO::getProductId,
                    redisUtil::hasKey,
                    deviceDocumentMapper::existsIndex,
                    redisUtil::set,
                    propertyDocumentMapper::createIndex
            );
            // 保存到 ES
            propertyDocumentMapper.insert(propertyDocument, indexName);
        }
    }

    /**
     * 保存当前上报数据到 ES 中
     * device_logs_* 所有物模型信息
     * 索引: device_log_{产品ID}_{yyyy_MM}
     */
    private void saveMessageToES(DeviceDO device, String payload) {
        // 当前时间，统一时间
        LocalDateTime nowDateTime = LocalDateTimeUtils.now();
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = DeviceDocumentMapper.getAndFormatIndexNameSupplier2.get(device.getProductId(), nowDateTime);
        // 检查并创建索引
        DeviceDocumentMapper.checkAndCreateIndex(
                indexName::toString,
                device::getProductId,
                redisUtil::hasKey,
                deviceDocumentMapper::existsIndex,
                redisUtil::set,
                deviceDocumentMapper::createIndex
        );

        DeviceDocument deviceDocument = new DeviceDocument();
        String id = IdUtil.simpleUUID();
        deviceDocument.setLogId(id);
        deviceDocument.setMessageId(id);
        deviceDocument.setContent(payload);
        deviceDocument.setDeviceId(String.valueOf(device.getId()));
        deviceDocument.setType(DeviceLogTypeEnum.properties.getId());
        deviceDocument.setCreateTime(nowDateTime);
        deviceDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));

        // 保存到 ES(device_log_{产品ID}_{yyyy_MM})
        deviceDocumentMapper.insert(deviceDocument, indexName);
    }

    /**
     * 通过未知 code 查询设备信息
     *
     * @param code deviceCode 或者 thirdId (部分设备不存在设备编号或者三方 ID )
     * @return 设备信息
     */
    private DeviceDO getDeviceByUnclearCode(String code) {
        return deviceService.getBaseMapper().selectOne(
                Wrappers.<DeviceDO>lambdaQuery()
                        .eq(DeviceDO::getDeviceCode, code)
                        .or()
                        .eq(DeviceDO::getThirdId, code)
                        .or()
                        .eq(DeviceDO::getId, code)
                        .last("limit 1"));
    }
}

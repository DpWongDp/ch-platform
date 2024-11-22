package com.sn.platform.module.energy.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * <h1>能源消息消费者</h1>
 * 水电气消息落库
 *
 * @author laona
 * @since 2024-05-17
 */
@Slf4j
@Component
@RocketMQMessageListener(
        topic = "kxc_tp_energy_realtime_report",
        consumerGroup = "kxc_tp_energy_realtime_report_group",
        maxReconsumeTimes = 1,
        consumeTimeout = 30L
)
public class EnergyMessageConsumer implements RocketMQListener<BaseMessage> {
    
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private UnitPriceService unitPriceService;

    @Override
    public void onMessage(BaseMessage message) {
        log.info("能源消息消费者(EventMessage): [{}]", JSONUtil.toJsonStr(message));
        // 如果没有租户信息则将数据丢弃
        if(ObjectUtil.isNull(message) || ObjectUtil.isNull(message.getUserInfo())){
            log.warn("[EventMessage] 能源设备查询不到租户信息，数据丢弃：[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(Long.valueOf(message.getUserInfo().getTenantId()));
        // 能源类型
        String energyType = message.getMeterType();
        if(EnergyTypeEnum.electric.getId().equals(energyType)){
            this.electToEs(message);
        } else if (EnergyTypeEnum.water.getId().equals(energyType)) {
            this.waterToEs(message);
        } else if (EnergyTypeEnum.gas.getId().equals(energyType)) {
            this.gasToEs(message);
        } else {
            log.warn("能源数据落库未知类型,原始信息：[{}]", JSONUtil.toJsonStr(message));
        }
    }

    /**
     * 气表数据落库到ES
     *
     * @param message 原始数据
     */
    private void gasToEs(BaseMessage message) {
        DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
        respDTO.setDeviceCode(message.getThingId());
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByDeviceCode(respDTO);
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .map(CommonResult::getCheckedData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(deviceCode:{})不存在", message.getThingId());
            return;
        }
        
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime nowDateTime = Optional.ofNullable(message.getTimestamp())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        
        ElectricMeterDocument document = BeanUtil.copyProperties(message, ElectricMeterDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setDeviceCode(message.getThingId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));
        document.setCreateTime(nowDateTime);
        document.setType(EnergyTypeEnum.gas.getId());
        document.setTotal(Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO));
        
        // 查询价格
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(
                LocalDateTime.now(), EnergyUnitPriceTypeEnum.gas.getType());
        
        // 默认价格 0
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 单价
        document.setUnitPrice(energyPrice);
        
        // 确保 ES 索引存在
        String indexName = GasMeterMapper.getAndFormatIndexNameSupplier2.get(deviceRespDTO.getProductId(), nowDateTime);
        GasMeterMapper.checkAndCreateIndex(
                () -> indexName,
                deviceRespDTO::getProductId,
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex);
        
        // 查询最新的一条数据
        ElectricMeterDocument latestRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1));
        
        if (ObjectUtil.isNull(latestRecord)) {
            latestRecord = new ElectricMeterDocument();
            latestRecord.setTotal(BigDecimal.ZERO);
        }
        // 上次记录数据
        document.setLastCollectionTime(latestRecord.getCollectionTime());
        document.setLastTotal(latestRecord.getTotal());
        // 相关计算
        document.setCollectionTime(Optional.ofNullable(message.getTimestamp())
                .map(Timestamp::new)
                .map(Timestamp::toLocalDateTime)
                .orElse(LocalDateTime.now()));
        // 用量 = 当前数值 - 上次读数，当电表逻辑归零时，产生误差数值由历史抄表的校准功能修正。
        document.setValue(document.getTotal().subtract(latestRecord.getTotal()));
        // 花费
        document.setCost(document.getValue().multiply(document.getUnitPrice()));
        
        // 插入
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("气表成功插入({}): {} 条数据", indexName, insert);
    }
    
    /**
     * 水表数据落库到ES
     *
     * @param message 原始数据
     */
    private void waterToEs(BaseMessage message) {
        DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
        respDTO.setDeviceCode(message.getThingId());
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByDeviceCode(respDTO);
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .map(CommonResult::getCheckedData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(deviceCode:{})不存在", message.getThingId());
            return;
        }
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime nowDateTime = Optional.ofNullable(message.getTimestamp())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        ElectricMeterDocument document = BeanUtil.copyProperties(message, ElectricMeterDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setDeviceCode(message.getThingId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));
        document.setCreateTime(nowDateTime);
        document.setType(EnergyTypeEnum.water.getId());
        document.setTotal(Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO));
        
        // 查询价格
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(
                LocalDateTime.now(), EnergyUnitPriceTypeEnum.water.getType());
        
        // 默认价格 0
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 单价
        document.setUnitPrice(energyPrice);
        
        // 确保 ES 索引存在
        String indexName = WaterMeterMapper.getAndFormatIndexNameSupplier2.get(deviceRespDTO.getProductId(), nowDateTime);
        WaterMeterMapper.checkAndCreateIndex(
                () -> indexName,
                deviceRespDTO::getProductId,
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex);
        
        // 查询最新的一条数据
        ElectricMeterDocument latestRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1));
        
        if (ObjectUtil.isNull(latestRecord)) {
            latestRecord = new ElectricMeterDocument();
            latestRecord.setTotal(BigDecimal.ZERO);
        }
        // 上次记录数据
        document.setLastCollectionTime(latestRecord.getCollectionTime());
        document.setLastTotal(latestRecord.getTotal());
        // 相关计算
        document.setCollectionTime(Optional.ofNullable(message.getTimestamp())
                .map(Timestamp::new)
                .map(Timestamp::toLocalDateTime)
                .orElse(LocalDateTime.now()));
        // 用量 = 当前数值 - 上次读数，当电表逻辑归零时，产生误差数值由历史抄表的校准功能修正。
        document.setValue(document.getTotal().subtract(latestRecord.getTotal()));
        // 花费
        document.setCost(document.getValue().multiply(document.getUnitPrice()));
        
        // 插入
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("水表数据成功插入({}): {} 条数据", indexName, insert);
    }
    
    /**
     * 电表数据落库到ES
     *
     * @param message 原始数据
     */
    private void electToEs(BaseMessage message) {
        DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
        respDTO.setDeviceCode(message.getThingId());
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByDeviceCode(respDTO);
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .map(CommonResult::getCheckedData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(deviceCode:{})不存在", message.getThingId());
            return;
        }
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime nowDateTime = Optional.ofNullable(message.getTimestamp())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        ElectricMeterDocument document = BeanUtil.copyProperties(message, ElectricMeterDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setDeviceCode(message.getThingId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));
        document.setCreateTime(nowDateTime);
        document.setType(EnergyTypeEnum.electric.getId());
        document.setTotal(Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                // 格式化成两位小数，防止精度丢失
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO));
        
        // 查询价格
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(nowDateTime, EnergyUnitPriceTypeEnum.electric.getType());
        
        // 默认价格 0
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 单价
        document.setUnitPrice(energyPrice);
        
        // 确保 ES 索引存在
        String indexName = ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(deviceRespDTO.getProductId(), nowDateTime);
        Supplier<String> getProductIdSupplier = deviceRespDTO::getProductId;
        ElectricMeterMapper.checkAndCreateIndex(
                () -> indexName,
                getProductIdSupplier,
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex);
        
        // 查询最新的一条数据
        ElectricMeterDocument latestRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1));
        
        if (ObjectUtil.isNull(latestRecord)) {
            latestRecord = new ElectricMeterDocument();
            latestRecord.setTotal(BigDecimal.ZERO);
        }
        // 上次记录数据
        document.setLastCollectionTime(latestRecord.getCollectionTime());
        document.setLastTotal(latestRecord.getTotal());
        // 相关计算
        document.setCollectionTime(Optional.ofNullable(message.getTimestamp())
                .map(Timestamp::new)
                .map(Timestamp::toLocalDateTime)
                .orElse(LocalDateTime.now()));
        // 用量 = 当前数值 - 上次读数，当电表逻辑归零时，产生误差数值由历史抄表的校准功能修正。
        document.setValue(document.getTotal().subtract(latestRecord.getTotal()));
        // 花费
        document.setCost(document.getValue().multiply(document.getUnitPrice()));
        
        // 插入
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("电表数据成功插入({}): {} 条数据", indexName, insert);
    }
    
    /**
     * 四舍五入格式化数值字符串
     * @param val 数值字符串
     * @return BigDecimal 保留两位小数
     */
    private BigDecimal formatBigDecimalWithHalfUp(String val) {
        return new BigDecimal(val).setScale(2, RoundingMode.HALF_UP);
    }
    
}

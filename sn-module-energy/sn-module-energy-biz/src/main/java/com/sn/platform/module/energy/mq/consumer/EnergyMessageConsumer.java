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
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.redis.RedisKeyConstants;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.alibaba.fastjson2.util.DateUtils.DEFAULT_ZONE_ID;

/**
 * <h1>能源消息消费者</h1>
 * 水电气消息落库
 *
 * @author laona
 * @since 2024-05-17
 */
@Slf4j
@Component
public class EnergyMessageConsumer implements Consumer<BaseMessage> {
    
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private UnitPriceService unitPriceService;

    /**
     * 连续出现读数倒退的阈值（超过/等于此值，认为是表重置）
     */
    private final Integer THRESHOLD = 5;

    @Override
    public void accept(BaseMessage message) {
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
    public void gasToEs(BaseMessage message) {
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByThirdId(message.getThingId());
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .filter(CommonResult::isSuccess)
                .map(CommonResult::getData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(thingId:{})不存在", message.getThingId());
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
        document.setCollectionTime(nowDateTime);
        document.setTimestamp(LocalDateTimeUtils.getTimestamp(nowDateTime));
        document.setCreateTime(nowDateTime);
        document.setType(EnergyTypeEnum.gas.getId());

        // 4.最新读数
        BigDecimal lastTotal = Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        document.setLastTotal(lastTotal);

        // 5. 查询价格
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(
                LocalDateTime.now(), EnergyUnitPriceTypeEnum.gas.getType());
        
        // 默认价格 0
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 6. 单价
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
        ElectricMeterDocument dbRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceId, deviceRespDTO.getId())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1));

        if(ObjectUtil.isNotNull(dbRecord)){
            // 8. 当前最新的总量与数据库最新的总量进行比较，小于则说明存在异常数据
            String negativeKey = RedisKeyConstants.GAS_NEGATIVE_COUNT + deviceRespDTO.getId();
            if (document.getLastTotal().compareTo(dbRecord.getLastTotal()) < 0) {
                Integer negativeCount = getIntegerFromRedis(negativeKey);
                if (negativeCount <= THRESHOLD) {
                    // 错误数据，并且小于阈值
                    log.warn("[能源数据入库]存在上报错误数据，并且小于5次阈值，数据丢弃：deviceId:[{}],lastTotal:[{}],dbTotal:[{}]",
                            deviceRespDTO.getId(), document.getLastCollectionTime(), dbRecord.getLastTotal());
                    // 错误则直接加一
                    redisUtil.set(negativeKey, negativeCount + 1);
                    return;
                }
            }
            // 正常数据落库，重置读数
            redisUtil.set(negativeKey, 0);

            // 9. 用量计算, 当前的总量-数据库总量
            BigDecimal usage = document.getLastTotal().subtract(dbRecord.getLastTotal()).max(BigDecimal.ZERO);
            // total = 最新总量 + 增量
            BigDecimal total = dbRecord.getTotal().add(usage);
            document.setTotal(total);

            document.setLastCollectionTime(dbRecord.getCollectionTime());

            // 用量、花费
            document.setValue(usage);
            document.setCost(usage.multiply(document.getUnitPrice()));
        }else {
            // 说明是最新数据
            document.setTotal(document.getLastTotal());
            document.setValue(BigDecimal.ZERO);
            document.setCost(BigDecimal.ZERO);
        }

        // 10. 入库 ES
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("[气表数据]入库成功index:[{}],doc:[{}],insert:[{}]", indexName, JSONUtil.toJsonStr(document), insert);
    }

    /**
     * 水表数据落库到ES
     *
     * @param message 原始数据
     */
    public void waterToEs(BaseMessage message) {
        // 1. 查询设备信息
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByThirdId(message.getThingId());
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .filter(CommonResult::isSuccess)
                .map(CommonResult::getData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(thingId:{})不存在, 丢弃数据", message.getThingId());
            return;
        }

        // 2. 使用原始发生时间（若没有则用当前时间作为兜底）
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime occurDateTime = Optional.ofNullable(message.getTimestamp())
                .map(Timestamp::new)
                .map(Timestamp::toLocalDateTime)
                .orElse(LocalDateTime.now(zoneId));

        // 3. 初始化文档对象 (这里沿用ElectricMeterDocument，若有WaterMeterDocument也行)
        ElectricMeterDocument document = BeanUtil.copyProperties(message, ElectricMeterDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setDeviceCode(message.getThingId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setCollectionTime(occurDateTime);
        document.setTimestamp(occurDateTime.atZone(zoneId).toEpochSecond() * 1000);
        document.setCreateTime(occurDateTime);
        document.setType(EnergyTypeEnum.water.getId());

        // 4.最新读数
        BigDecimal lastTotal = Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        document.setLastTotal(lastTotal);

        // 5. 查询水价
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(LocalDateTime.now(),
                EnergyUnitPriceTypeEnum.water.getType());
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 单价
        document.setUnitPrice(energyPrice);

        // 6. 确保索引存在
        String indexName = WaterMeterMapper.getAndFormatIndexNameSupplier2.get(deviceRespDTO.getProductId(), occurDateTime);
        WaterMeterMapper.checkAndCreateIndex(
                () -> indexName,
                deviceRespDTO::getProductId,
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex
        );

        // 7. 查询数据库最新的一条数据
        ElectricMeterDocument dbRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceId, deviceRespDTO.getId())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1)
        );

        if(ObjectUtil.isNotNull(dbRecord)){
            // 8. 当前最新的总量与数据库最新的总量进行比较，小于则说明存在异常数据
            String negativeKey = RedisKeyConstants.WATER_NEGATIVE_COUNT + deviceRespDTO.getId();
            if (document.getLastTotal().compareTo(dbRecord.getLastTotal()) < 0) {
                Integer negativeCount = getIntegerFromRedis(negativeKey);
                if (negativeCount <= THRESHOLD) {
                    // 错误数据，并且小于阈值
                    log.warn("[能源数据入库]存在上报错误数据，并且小于5次阈值，数据丢弃：deviceId:[{}],lastTotal:[{}],dbTotal:[{}]",
                            deviceRespDTO.getId(), document.getLastCollectionTime(), dbRecord.getLastTotal());
                    // 错误则直接加一
                    redisUtil.set(negativeKey, negativeCount + 1);
                    return;
                }
            }
            // 正常数据落库，重置读数
            redisUtil.set(negativeKey, 0);

            // 9. 用量计算, 当前的总量-数据库总量
            BigDecimal usage = document.getLastTotal().subtract(dbRecord.getLastTotal()).max(BigDecimal.ZERO);
            // total = 最新总量 + 增量
            BigDecimal total = dbRecord.getTotal().add(usage);
            document.setTotal(total);
            document.setLastCollectionTime(dbRecord.getCollectionTime());

            // 用量、花费
            document.setValue(usage);
            document.setCost(usage.multiply(document.getUnitPrice()));

            // 9.1 有历史数据且用量为0时不入库，只打印日志
            if (usage.compareTo(BigDecimal.ZERO) == 0) {
                log.info("[水表数据]用量为0，跳过入库：deviceId:[{}], deviceCode:[{}], lastTotal:[{}], usage:[{}], collectionTime:[{}]",
                        deviceRespDTO.getId(), message.getThingId(), document.getLastTotal(), usage, occurDateTime);
                return;
            }
        } else {
            // 首次数据必须入库，用于建立基准数据
            document.setTotal(document.getLastTotal());
            document.setValue(BigDecimal.ZERO);
            document.setCost(BigDecimal.ZERO);

            log.info("[水表数据]首次数据，建立基准：deviceId:[{}], deviceCode:[{}], lastTotal:[{}], collectionTime:[{}]",
                    deviceRespDTO.getId(), message.getThingId(), document.getLastTotal(), occurDateTime);
        }

        // 10. 入库 ES
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("[水表数据]入库成功index:[{}],doc:[{}],insert:[{}]", indexName, JSONUtil.toJsonStr(document), insert);
    }


    /**
     * 电表数据落库到 ES (兼容老数据，没有 meterReading 的场景)
     */
    public void electToEs(BaseMessage message) {
        // 1. 查询设备信息
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByThirdId(message.getThingId());
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .filter(CommonResult::isSuccess)
                .map(CommonResult::getData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("当前设备(thingId:{})不存在, 丢弃数据.", message.getThingId());
            return;
        }

        // 2. 原始上报时间
        LocalDateTime occurDateTime = Optional.ofNullable(message.getTimestamp())
                .map(Timestamp::new)
                .map(Timestamp::toLocalDateTime)
                .orElse(LocalDateTime.now(DEFAULT_ZONE_ID));

        // 3. 构建 ElectricMeterDocument
        ElectricMeterDocument document = BeanUtil.copyProperties(message, ElectricMeterDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setDeviceCode(message.getThingId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setCollectionTime(occurDateTime);
        document.setTimestamp(occurDateTime.atZone(DEFAULT_ZONE_ID).toEpochSecond() * 1000);
        document.setCreateTime(occurDateTime);
        document.setType(EnergyTypeEnum.electric.getId());

        // 4. 最新读数
        BigDecimal lastTotal = Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        document.setLastTotal(lastTotal);

        // 5. 查询电价
        UnitPriceDO unitPriceDO = unitPriceService.getEffectUnitPrice(occurDateTime, EnergyUnitPriceTypeEnum.electric.getType());
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        document.setUnitPrice(energyPrice);

        // 6. 确保索引
        String indexName = ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(deviceRespDTO.getProductId(), occurDateTime);
        Supplier<String> getProductIdSupplier = deviceRespDTO::getProductId;
        ElectricMeterMapper.checkAndCreateIndex(
                () -> indexName,
                getProductIdSupplier,
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex
        );

        // 7. 查询目前数据库最新的数据
        ElectricMeterDocument dbRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceId, deviceRespDTO.getId())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1)
        );

        if(ObjectUtil.isNotNull(dbRecord)){
            // 8. 当前最新的总量与数据库最新的总量进行比较，小于则说明存在异常数据
            String negativeKey = RedisKeyConstants.ELECTRIC_NEGATIVE_COUNT + deviceRespDTO.getId();
            if (document.getLastTotal().compareTo(dbRecord.getLastTotal()) < 0) {
                Integer negativeCount = getIntegerFromRedis(negativeKey);
                if (negativeCount <= THRESHOLD) {
                    log.warn("[能源数据入库]存在上报错误数据，并且小于5次阈值，数据丢弃：deviceId:[{}],lastTotal:[{}],dbTotal:[{}]",
                            deviceRespDTO.getId(), document.getLastCollectionTime(), dbRecord.getLastTotal());
                    redisUtil.set(negativeKey, negativeCount + 1);
                    return;
                }
            }
            // 正常数据落库，重置读数
            redisUtil.set(negativeKey, 0);

            // 9. 用量计算, 当前的总量-数据库总量
            BigDecimal usage = document.getLastTotal().subtract(dbRecord.getLastTotal()).max(BigDecimal.ZERO);
            // total = 最新总量 + 增量
            BigDecimal total = dbRecord.getTotal().add(usage);
            document.setTotal(total);
            document.setLastCollectionTime(dbRecord.getCollectionTime());

            // 用量、花费
            document.setValue(usage);
            document.setCost(usage.multiply(document.getUnitPrice()));

            // 9.1 有历史数据且用量为0时不入库，只打印日志
            if (usage.compareTo(BigDecimal.ZERO) == 0) {
                log.info("[电表数据]用量为0，跳过入库：deviceId:[{}], deviceCode:[{}], lastTotal:[{}], usage:[{}], collectionTime:[{}]",
                        deviceRespDTO.getId(), message.getThingId(), document.getLastTotal(), usage, occurDateTime);
                return;
            }
        } else {
            // 首次数据必须入库，用于建立基准数据
            document.setTotal(document.getLastTotal());
            document.setValue(BigDecimal.ZERO);
            document.setCost(BigDecimal.ZERO);

            log.info("[电表数据]首次数据，建立基准：deviceId:[{}], deviceCode:[{}], lastTotal:[{}], collectionTime:[{}]",
                    deviceRespDTO.getId(), message.getThingId(), document.getLastTotal(), occurDateTime);
        }

        // 10. 入库 ES
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("[电表数据]入库成功index:[{}],doc:[{}],insert:[{}]", indexName, JSONUtil.toJsonStr(document), insert);
    }


    /**
     * 四舍五入格式化数值字符串
     * @param val 数值字符串
     * @return BigDecimal 保留两位小数
     */
    private BigDecimal formatBigDecimalWithHalfUp(String val) {
        return new BigDecimal(val).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 从 Redis 获取 int 值的辅助方法
     */
    private Integer getIntegerFromRedis(String key) {
        Object val = redisUtil.get(key);
        if (ObjectUtil.isNull(val)) {
            return 0;
        }
        return (Integer) val;
    }
    
}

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
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.springframework.beans.factory.annotation.Value;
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
    @Value("${energy.negative-threshold:5}") // 可从配置中心或者写死常量
    private int THRESHOLD;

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
    private void gasToEs(BaseMessage message) {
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
        document.setTimestamp(occurDateTime.atZone(zoneId).toEpochSecond() * 1000);
        document.setCreateTime(occurDateTime);
        document.setType(EnergyTypeEnum.water.getId());

        // === 4. 从payload解析本次“水表物理读数” => meterReading ===
        //     这里假设key="WP"存储水表读数
        BigDecimal thisMeterReading = Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        // 新增字段: meterReading (需要你在Document中新增该字段)
        document.setMeterReading(thisMeterReading);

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

        // 7. 查询最新的一条数据
        ElectricMeterDocument latestRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1)
        );
        if (ObjectUtil.isNull(latestRecord)) {
            // 没有历史记录 => 构造一个空的
            latestRecord = new ElectricMeterDocument();
            latestRecord.setMeterReading(BigDecimal.ZERO);
            latestRecord.setTotal(BigDecimal.ZERO);
        }

        // === 7.1 兼容老数据 => 如果最新记录没有meterReading( null ),
        //     则说明是老版本写入 => 将latestRecord.getTotal()视为上次的物理读数
        BigDecimal lastMeterReading;
        BigDecimal lastPlatformTotal;   // 用于存平台累计值
        if (latestRecord.getMeterReading() == null) {
            // 老数据 => total 可能就是老的“抄表数”
            BigDecimal oldTotal = Optional.ofNullable(latestRecord.getTotal()).orElse(BigDecimal.ZERO);
            lastMeterReading = oldTotal;
            // 你可以根据需要是否让平台累计也承接这个值, 或从0开始
            lastPlatformTotal = BigDecimal.ZERO;
            log.info("==兼容老水表数据== meterReading==null => lastMeterReading={}, platformTotal=>0", oldTotal);
        } else {
            // 新数据
            lastMeterReading = Optional.ofNullable(latestRecord.getMeterReading()).orElse(BigDecimal.ZERO);
            lastPlatformTotal = Optional.ofNullable(latestRecord.getTotal()).orElse(BigDecimal.ZERO);
        }

        LocalDateTime lastCollectionTime = latestRecord.getCollectionTime();

        // 8. 倒退判定 => thisMeterReading vs lastMeterReading
        if (thisMeterReading.compareTo(lastMeterReading) < 0) {
            // 读数出现倒退 => 查Redis计数
            String negativeKey = "negativeCount:" + deviceRespDTO.getDeviceCode();
            Integer negativeCount = getIntegerFromRedis(negativeKey);
            negativeCount++;

            // 如果没到阈值 => 丢弃
            if (negativeCount < THRESHOLD) {
                log.warn("[waterToEs] 设备({})倒退, 当前:{}, 上次:{}, 第{}次(阈值{}), 不入库!",
                        deviceRespDTO.getDeviceCode(), thisMeterReading, lastMeterReading,
                        negativeCount, THRESHOLD);
                redisUtil.set(negativeKey, negativeCount);
                return;
            } else {
                // 达到阈值 => 认定重置
                log.warn("[waterToEs] 设备({})倒退已达阈值({}), 认定重置 => 当前读数({}).",
                        deviceRespDTO.getDeviceCode(), THRESHOLD, thisMeterReading);
                redisUtil.set(negativeKey, 0);
                // 将上次物理读数置0 => usage = thisMeterReading - 0
                lastMeterReading = BigDecimal.ZERO;
            }
        } else {
            // 未倒退 => 重置负数计数
            String negativeKey = "negativeCount:" + deviceRespDTO.getDeviceCode();
            redisUtil.set(negativeKey, 0);
        }

        // 9. 计算 usage & 平台累计值
        //    usage = (本次物理读数) - (上次物理读数)
        BigDecimal usage = thisMeterReading.subtract(lastMeterReading).max(BigDecimal.ZERO);

        // 平台累计值 => 在上一次基础上 + usage
        BigDecimal newPlatformTotal = lastPlatformTotal.add(usage);

        // 设置文档相关字段
        document.setCollectionTime(occurDateTime);
        document.setLastCollectionTime(lastCollectionTime);

        // 如果你想把"lastTotal"当作"上一次平台累计值"存
        document.setLastTotal(lastPlatformTotal);
        // "total"当作当前平台累计值
        document.setTotal(newPlatformTotal);

        // 用量 & 费用
        document.setValue(usage);
        document.setCost(usage.multiply(document.getUnitPrice()));

        // 10. 插入
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("水表数据入库成功 => index:{}, 设备:{}, 物理读数={}, 上次物理读数={}, usage={}, newPlatformTotal={}, 插入={}",
                indexName, deviceRespDTO.getDeviceCode(), thisMeterReading, lastMeterReading, usage, newPlatformTotal, insert);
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
        document.setTimestamp(occurDateTime.atZone(DEFAULT_ZONE_ID).toEpochSecond() * 1000);
        document.setCreateTime(occurDateTime);
        document.setType(EnergyTypeEnum.electric.getId());

        // 4. 本次 "物理读数" => meterReading (新增字段)
        BigDecimal thisMeterReading = Optional.ofNullable(message.getPayload())
                .map(p -> JSONUtil.toBean((String) p, HashMap.class))
                .map(m -> String.valueOf(m.get("WP")))
                .map(this::formatBigDecimalWithHalfUp)
                .orElse(BigDecimal.ZERO);
        document.setMeterReading(thisMeterReading);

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

        // 7. 查询最新一条记录
        ElectricMeterDocument latestRecord = electricMeterMapper.selectOne(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                        .orderByDesc(ElectricMeterDocument::getTimestamp)
                        .limit(1)
        );
        if (latestRecord == null) {
            latestRecord = new ElectricMeterDocument();
        }

        // 7.1 兼容老数据 => 如果 meterReading == null，说明这是旧版插入的文档
        BigDecimal lastMeterReading;      // 上次物理读数
        BigDecimal lastPlatformTotal;     // 上次平台累计值

        if (latestRecord.getMeterReading() == null) {
            // == null => 旧数据 => 里面的 total 大概率就是“设备抄表值”(或者 lastTotal)
            BigDecimal oldTotal = Optional.ofNullable(latestRecord.getTotal()).orElse(BigDecimal.ZERO);

            // 让“上一次的物理读数” = oldTotal
            lastMeterReading = oldTotal;

            // 平台累计值
            lastPlatformTotal = oldTotal;

            log.info("==兼容老数据== 最新记录 meterReading==null, 视 oldTotal:{} 为上次物理读数", oldTotal);
        } else {
            // 新数据
            lastMeterReading = Optional.ofNullable(latestRecord.getMeterReading()).orElse(BigDecimal.ZERO);
            lastPlatformTotal = Optional.ofNullable(latestRecord.getTotal()).orElse(BigDecimal.ZERO);
        }

        LocalDateTime lastCollectionTime = latestRecord.getCollectionTime();

        // 8. 判断是否倒退 (thisMeterReading vs lastMeterReading)
        if (thisMeterReading.compareTo(lastMeterReading) < 0) {
            // 倒退 => Redis计数
            String negativeKey = "negativeCount:" + deviceRespDTO.getDeviceCode();
            Integer negativeCount = getIntegerFromRedis(negativeKey);
            negativeCount++;
            if (negativeCount < THRESHOLD) {
                log.warn("设备({})倒退, 当前:{}, 上次:{}, 第{}次(阈值{}), 不入库!",
                        deviceRespDTO.getDeviceCode(), thisMeterReading, lastMeterReading,
                        negativeCount, THRESHOLD);
                redisUtil.set(negativeKey, negativeCount);
                return;
            } else {
                // 达到阈值 => 重置
                log.warn("设备({})倒退已达阈值:{}, 认定重置 => 本次物理读数={}",
                        deviceRespDTO.getDeviceCode(), THRESHOLD, thisMeterReading);
                redisUtil.set(negativeKey, 0);
                // “上次物理读数”视为0 => usage = thisMeterReading - 0
                lastMeterReading = BigDecimal.ZERO;
            }
        } else {
            // 未倒退 => 重置计数
            String negativeKey = "negativeCount:" + deviceRespDTO.getDeviceCode();
            redisUtil.set(negativeKey, 0);
        }

        // 9. usage = (thisMeterReading - lastMeterReading)
        BigDecimal usage = thisMeterReading.subtract(lastMeterReading).max(BigDecimal.ZERO);

        // 计算平台新的累计值 (total)
        BigDecimal newPlatformTotal = lastPlatformTotal.add(usage);

        // 写入ES
        document.setCollectionTime(occurDateTime);
        document.setLastCollectionTime(lastCollectionTime);

        // 让 "lastTotal" = 上次的 platformTotal
        document.setLastTotal(lastPlatformTotal);
        // 让 "total" = 新的 platformTotal
        document.setTotal(newPlatformTotal);

        // 用量、花费
        document.setValue(usage);
        document.setCost(usage.multiply(document.getUnitPrice()));

        // 10. 入库 ES
        Integer insert = electricMeterMapper.insert(document, indexName);
        log.info("电表数据入库 => index:{}, device:{}, meterReading={}, lastMeterReading={}, usage={}, newPlatformTotal={}, insert={}",
                indexName, deviceRespDTO.getDeviceCode(), thisMeterReading, lastMeterReading, usage, newPlatformTotal, insert);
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
        if (val == null) {
            return 0;
        }
        // 如果是字符串，就做一次解析
        if (val instanceof String) {
            try {
                return Integer.parseInt((String) val);
            } catch (NumberFormatException e) {
                log.warn("Redis中key={}的value={}无法解析为整数，默认返回0", key, val);
                return 0;
            }
        }
        // 如果是整型或其他数值类型，尝试直接转
        if (val instanceof Integer) {
            return (Integer) val;
        } else if (val instanceof Long) {
            Long longVal = (Long) val;
            // 检查是否超范围，也可以直接做intValue()即可
            if (longVal > Integer.MAX_VALUE) {
                log.warn("Redis中key={}的value={}超过Integer范围，默认返回0", key, longVal);
                return 0;
            }
            return longVal.intValue();
        }
        // 其他类型则直接给0
        log.warn("Redis中key={}的value={}类型不匹配，默认返回0", key, val);
        return 0;
    }
    
}

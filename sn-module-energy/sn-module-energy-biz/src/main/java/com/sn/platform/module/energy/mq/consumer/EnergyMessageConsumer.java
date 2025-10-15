package com.sn.platform.module.energy.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/**
 * 能源消息消费者
 * 实现 Consumer<BaseMessage> 接口，接收并分发电表、水表、气表数据到各自处理方法
 */
@Slf4j
@Component
@RefreshScope
public class EnergyMessageConsumer implements java.util.function.Consumer<BaseMessage> {

    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private UnitPriceService unitPriceService;

    /** 读数倒退阈值：连续倒退达到该次数认为表重置 */
    private final Integer THRESHOLD = 5;

    /**
     * 数据异常时间时间窗口,单位秒
     */
    @Value("${energy.negative-threshold.windows.seconds:3600}")
    private Integer windowSeconds;


    /** 最大用量阈值：超过了说明抄表异常，不做处理 */
    private final BigDecimal MAX_USAGE = new BigDecimal("1000");

    /**
     * 消息接收入口，根据 meterType 分发到不同的处理方法
     * @param message 消息体，包含设备 ID、类型、读数、时间戳等
     */
    @Override
    public void accept(BaseMessage message) {
        // 校验基础信息
        if (message == null || message.getUserInfo() == null) {
            log.warn("租户信息缺失，丢弃消息");
            return;
        }
        // 设置租户上下文
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(Long.valueOf(message.getUserInfo().getTenantId()));

        String type = message.getMeterType();
        // 分发：电表
        if (EnergyTypeEnum.electric.getId().equals(type)) {
            handleElectric(message);
            // 分发：水表
        } else if (EnergyTypeEnum.water.getId().equals(type)) {
            handleWater(message);
            // 分发：气表
        } else if (EnergyTypeEnum.gas.getId().equals(type)) {
            handleGas(message);
        } else {
            log.warn("未知能源类型：{}", type);
        }
    }

    /**
     * 处理电表数据：查询设备、构建文档、价格、回溯查询、倒退校验、计算用量、入库
     */
    public void handleElectric(BaseMessage msg) {
        // 1. 查询设备信息
        DeviceRespDTO device = getDevice(msg.getThingId());
        if (device == null) return;

        // 2. 解析时间
        LocalDateTime time = parseTime(msg.getTimestamp(), EnergyTypeEnum.electric);

        // 3. 构建文档基础字段
        ElectricMeterDocument doc = buildDocument(msg, device, EnergyTypeEnum.electric, time);

        // 4. 查询并设置电价
        doc.setUnitPrice(getUnitPrice(time, EnergyUnitPriceTypeEnum.electric));

        // 5. 计算索引名
        String idx = ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(device.getProductId(), time);

        // 6. 回溯查询当月或上月最新记录
        ElectricMeterDocument last = queryLatestRecord(
                device.getProductId(), Long.valueOf(device.getId()), time,
                EnergyTypeEnum.electric,
                electricMeterMapper::existsIndex,
                i -> electricMeterMapper.selectOne(
                        EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                                .indexName(i)
                                .eq(ElectricMeterDocument::getDeviceId, device.getId())
                                .orderByDesc(ElectricMeterDocument::getTimestamp)
                                .limit(1))
        );

        // 7. 倒退校验与用量计算
        if (!processNegativeAndCompute(doc, last,
                RedisKeyConstants.ELECTRIC_NEGATIVE_COUNT + device.getId())) {
            return;
        }

        // 8. 确保索引存在并入库
        ensureIndex(idx, device.getProductId(), EnergyTypeEnum.electric);
        electricMeterMapper.insert(doc, idx);
        log.info("[电表]入库完成 idx={} deviceId={}", idx, device.getId());
    }

    /**
     * 处理水表数据，流程同电表，只是索引和价格类型不同
     */
    public void handleWater(BaseMessage msg) {
        DeviceRespDTO device = getDevice(msg.getThingId());
        if (device == null) return;

        LocalDateTime time = parseTime(msg.getTimestamp(), EnergyTypeEnum.water);
        ElectricMeterDocument doc = buildDocument(msg, device, EnergyTypeEnum.water, time);
        doc.setUnitPrice(getUnitPrice(time, EnergyUnitPriceTypeEnum.water));

        String idx = WaterMeterMapper.getAndFormatIndexNameSupplier2.get(device.getProductId(), time);
        ElectricMeterDocument last = queryLatestRecord(
                device.getProductId(), Long.valueOf(device.getId()), time,
                EnergyTypeEnum.water,
                electricMeterMapper::existsIndex,
                i -> electricMeterMapper.selectOne(
                        EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                                .indexName(i)
                                .eq(ElectricMeterDocument::getDeviceId, device.getId())
                                .orderByDesc(ElectricMeterDocument::getTimestamp)
                                .limit(1))
        );

        if (!processNegativeAndCompute(doc, last,
                RedisKeyConstants.WATER_NEGATIVE_COUNT + device.getId())) {
            return;
        }

        ensureIndex(idx, device.getProductId(), EnergyTypeEnum.water);
        electricMeterMapper.insert(doc, idx);
        log.info("[水表]入库完成 idx={} deviceId={}", idx, device.getId());
    }

    /**
     * 处理气表数据，流程同电表，只是索引和价格类型不同
     */
    public void handleGas(BaseMessage msg) {
        DeviceRespDTO device = getDevice(msg.getThingId());
        if (device == null) return;

        LocalDateTime time = parseTime(msg.getTimestamp(), EnergyTypeEnum.gas);
        ElectricMeterDocument doc = buildDocument(msg, device, EnergyTypeEnum.gas, time);
        doc.setUnitPrice(getUnitPrice(time, EnergyUnitPriceTypeEnum.gas));

        String idx = GasMeterMapper.getAndFormatIndexNameSupplier2.get(device.getProductId(), time);
        ElectricMeterDocument last = queryLatestRecord(
                device.getProductId(), Long.valueOf(device.getId()), time,
                EnergyTypeEnum.gas,
                electricMeterMapper::existsIndex,
                i -> electricMeterMapper.selectOne(
                        EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                                .indexName(i)
                                .eq(ElectricMeterDocument::getDeviceId, device.getId())
                                .orderByDesc(ElectricMeterDocument::getTimestamp)
                                .limit(1))
        );

        if (!processNegativeAndCompute(doc, last,
                RedisKeyConstants.GAS_NEGATIVE_COUNT + device.getId())) {
            return;
        }

        ensureIndex(idx, device.getProductId(), EnergyTypeEnum.gas);
        electricMeterMapper.insert(doc, idx);
        log.info("[气表]入库完成 idx={} deviceId={}", idx, device.getId());
    }

    // —— 公共辅助方法 —— //

    /**
     * 调用设备 API 获取设备详情，失败则返回 null
     */
    private DeviceRespDTO getDevice(String thingId) {
        CommonResult<DeviceRespDTO> r = deviceApi.getByThirdId(thingId);
        if (r == null || !r.isSuccess() || r.getData() == null) {
            log.warn("设备不存在: {}", thingId);
            return null;
        }
        return r.getData();
    }

    /**
     * 根据能源类型解析上报时间：
     * 气表使用 LocalDateTimeUtil，其他类型用 new Timestamp(ts)
     */
    private LocalDateTime parseTime(Long ts, EnergyTypeEnum type) {
        ZoneId zone = ZoneId.of("Asia/Shanghai");
        if (type == EnergyTypeEnum.gas) {
            return ts != null
                    ? LocalDateTimeUtil.of(ts, zone)
                    : LocalDateTime.now(zone);
        }
        return ts != null
                ? new Timestamp(ts).toLocalDateTime()
                : LocalDateTime.now(zone);
    }

    /**
     * 构建 Elastic 文档公共字段
     */
    private ElectricMeterDocument buildDocument(BaseMessage msg,
                                                DeviceRespDTO device,
                                                EnergyTypeEnum type,
                                                LocalDateTime time) {
        ElectricMeterDocument d = BeanUtil.copyProperties(msg, ElectricMeterDocument.class);
        d.setLogId(IdUtil.fastSimpleUUID());
        d.setDeviceCode(msg.getThingId());
        d.setDeviceId(String.valueOf(device.getId()));
        d.setCollectionTime(time);
        d.setTimestamp(LocalDateTimeUtils.getTimestamp(time));
        d.setCreateTime(time);
        d.setType(type.getId());
        // 提取并格式化最新读数,仪表实时读数
        BigDecimal total = Optional.ofNullable(msg.getPayload())
                .map(p -> JSONUtil.toBean((String)p, HashMap.class))
                .map(m -> m.get("WP").toString())
                .map(v -> new BigDecimal(v).setScale(2, RoundingMode.HALF_UP))
                .orElse(BigDecimal.ZERO);
        d.setTotal(total);
        return d;
    }

    /**
     * 获取单价并格式化为两位小数
     */
    private BigDecimal getUnitPrice(LocalDateTime t, EnergyUnitPriceTypeEnum tp) {
        UnitPriceDO up = unitPriceService.getEffectUnitPrice(t, tp.getType());
        return Optional.ofNullable(up)
                .map(UnitPriceDO::getUnitPrice)
                .map(v -> new BigDecimal(v.toString()).setScale(2, RoundingMode.HALF_UP))
                .orElse(BigDecimal.ZERO);
    }

    /**
     * 查询当月或回溯上月最新记录：先查当月索引，若不存在再查上月
     */
    private ElectricMeterDocument queryLatestRecord(
            String productId,
            Long deviceId,
            LocalDateTime time,
            EnergyTypeEnum type,
            Function<String, Boolean> existsIdx,
            Function<String, ElectricMeterDocument> queryOne) {

        // 当月索引
        String idx = getIndexName(productId, time, type);
        if (Boolean.TRUE.equals(existsIdx.apply(idx))) {
            ElectricMeterDocument r = queryOne.apply(idx);
            if (r != null) {
                return r;
            }
        }
        // 上月索引
        String prev = getIndexName(productId, time.minusMonths(1), type);
        if (Boolean.TRUE.equals(existsIdx.apply(prev))) {
            return queryOne.apply(prev);
        }
        return null;
    }

    /**
     * 根据产品 ID、时间、类型拼接索引名
     */
    private String getIndexName(String pid, LocalDateTime t, EnergyTypeEnum type) {
        if (type == EnergyTypeEnum.electric) {
            return ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(pid, t);
        } else if (type == EnergyTypeEnum.water) {
            return WaterMeterMapper.getAndFormatIndexNameSupplier2.get(pid, t);
        } else {
            return GasMeterMapper.getAndFormatIndexNameSupplier2.get(pid, t);
        }
    }

    /**
     * 处理倒退阈值和用量/总量计算：
     * - 若倒退且未超阈值，则丢弃
     * - 否则重置计数，计算 usage、total、cost
     */
    private boolean processNegativeAndCompute(ElectricMeterDocument doc,
                                              ElectricMeterDocument last,
                                              String negKey) {
        // 倒退检测
        if (last != null && doc.getTotal().compareTo(last.getTotal()) < 0) {
            Object val = redisUtil.get(negKey);
            int cnt;
            if (val instanceof Integer) {
                cnt = (Integer) val;
            } else {
                cnt = 0;
            }
            if (cnt < THRESHOLD) {
                redisUtil.set(negKey, cnt + 1);
                log.warn("倒退数据，丢弃 deviceId={} count={}", doc.getDeviceId(), cnt + 1);
                return false;
            }
        }
        // 重置计数
        redisUtil.set(negKey, 0);

        // 用量与总量计算
        if (last != null) {
            LocalDateTime lastCollectionTime = last.getCollectionTime();
            LocalDateTime nowCollectionTime = doc.getCollectionTime();
            // 计算相差秒数
            long seconds = Math.abs(Duration.between(lastCollectionTime, nowCollectionTime).getSeconds());
            boolean isInExWindow = (seconds <= windowSeconds);
            //用能=当前仪表实时读取减上一次仪表度数
            BigDecimal usage = doc.getTotal().subtract(last.getTotal()).max(BigDecimal.ZERO);
            // 如果时间窗口内水电表读数异常，比如突然间出现超大数量的读数，就不处理
            if (usage.compareTo(MAX_USAGE) >= 0 && isInExWindow){
                log.info("本次抄表读数异常，不做处理，设备编号：[{}], 本次抄表读数:[{}]", doc.getDeviceCode(), doc.getLastTotal());
                return false;
            }
            doc.setValue(usage);
            //上一次的读数
            doc.setLastTotal(last.getTotal());
            doc.setLastCollectionTime(last.getCollectionTime());
        } else {
            // 全局首次或跨月无历史
            doc.setValue(BigDecimal.ZERO);
            //当前仪表实时读数
            doc.setTotal(doc.getTotal());
        }
        // 成本计算
        doc.setCost(doc.getValue().multiply(doc.getUnitPrice()));
        return true;
    }

    /**
     * 确保 Elasticsearch 索引存在：根据类型调用对应 Mapper.checkAndCreateIndex
     */
    private void ensureIndex(String idx, String pid, EnergyTypeEnum type) {
        if (type == EnergyTypeEnum.electric) {
            ElectricMeterMapper.checkAndCreateIndex(
                    () -> idx, () -> pid,
                    redisUtil::hasKey, electricMeterMapper::existsIndex,
                    redisUtil::set, electricMeterMapper::createIndex
            );
        } else if (type == EnergyTypeEnum.water) {
            WaterMeterMapper.checkAndCreateIndex(
                    () -> idx, () -> pid,
                    redisUtil::hasKey, electricMeterMapper::existsIndex,
                    redisUtil::set, electricMeterMapper::createIndex
            );
        } else {
            GasMeterMapper.checkAndCreateIndex(
                    () -> idx, () -> pid,
                    redisUtil::hasKey, electricMeterMapper::existsIndex,
                    redisUtil::set, electricMeterMapper::createIndex
            );
        }
    }


}
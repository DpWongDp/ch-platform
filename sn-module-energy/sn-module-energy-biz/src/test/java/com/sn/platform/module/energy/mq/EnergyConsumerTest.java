package com.sn.platform.module.energy.mq;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <h1>能源消费者测试类</h1>
 * @author laona
 * @since 2024-11-07
 */
@Slf4j
@SpringBootTest
public class EnergyConsumerTest {
    
    @Autowired
    private ElectricMeterMapper electricMeterMapper;
    @Autowired
    private RedisUtil redisUtil;
    
    @Test
    void contextLoads() {
    
    }
    
    @Test
    void test_insertElectricRecord() {
        // 设备信息
        Long deviceId = 1854332523765850113L;
        String deviceCode = "1f-electric-001";
        Long productId = 1854336826572300289L;
        
        // 索引名称
        String indexName = ElectricMeterMapper.getAndFormatIndexNameSupplier.get(String.valueOf(productId));
        
        ElectricMeterMapper.checkAndCreateIndex(
                () -> indexName,
                () -> String.valueOf(productId),
                redisUtil::hasKey,
                electricMeterMapper::existsIndex,
                redisUtil::set,
                electricMeterMapper::createIndex);
        
        ElectricMeterDocument meterDocument = new ElectricMeterDocument();
        meterDocument.setLogId(IdUtil.getSnowflake().nextIdStr());
        meterDocument.setDeviceId(String.valueOf(deviceId));
        meterDocument.setDeviceCode(deviceCode);
        meterDocument.setTotal(BigDecimal.valueOf(100));
        meterDocument.setLastTotal(BigDecimal.TEN);
        // 1电，2水，3气
        meterDocument.setType("1");
        LocalDateTime now = LocalDateTimeUtil.now().minusDays(1);
        meterDocument.setCollectionTime(now);
        meterDocument.setLastCollectionTime(now.minusHours(2));
        meterDocument.setUnitPrice(BigDecimal.valueOf(1.7f));
        meterDocument.setValue(meterDocument.getTotal().subtract(meterDocument.getLastTotal()));
        meterDocument.setCost(meterDocument.getValue().multiply(meterDocument.getUnitPrice()));
        meterDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(now));
        meterDocument.setCreateTime(now);
        
        electricMeterMapper.insert(meterDocument, indexName);
    }
    
}

package com.sn.platform.module.security.mq.consumer;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import com.sn.platform.module.security.mq.consumer.handler.bizStrategy.BizDataStrategy;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternUtils;
import org.springframework.core.type.classreading.CachingMetadataReaderFactory;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Map;

/**
 * @author ZHH
 * @description 过车记录与通行记录数据接入
 * @date 2024/7/25 11:36
 */
@Slf4j
@Component
public class BizDataInfoHandler implements InitializingBean {

    @Resource
    private AlarmEventService alarmEventService;

    @Autowired
    private ResourceLoader resourceLoader;

    private Map<String, BizDataStrategy> dataStrategyMap;

    @Async("taskExecutor")
    @EventListener
    public void pushToEvent(BizDataChangeEvent event) {
        this.onBizEvent(event);
    }

    public void onBizEvent(BizDataChangeEvent event) {
        String typeCode = event.getTypeCode();
        if (StringUtils.isNotBlank(typeCode)) {
            BizDataStrategy bizDataStrategy = this.dataStrategyMap.get(typeCode);
            if (ObjectUtil.isNotEmpty(bizDataStrategy)) {
                bizDataStrategy.execute(event);
            }
        }
    }

    public void initDataStrategyMap() {
        dataStrategyMap = MapUtil.newHashMap();
        ResourcePatternResolver resolver = ResourcePatternUtils.getResourcePatternResolver(resourceLoader);
        CachingMetadataReaderFactory metaReaderFactory = new CachingMetadataReaderFactory(resourceLoader);
        try {
            org.springframework.core.io.Resource[] resources = resolver.getResources("classpath*:com/sn/platform/module/security/mq/consumer/handler/bizStrategy/*.class");
            for (org.springframework.core.io.Resource resource : resources) {
                MetadataReader metadataReader = metaReaderFactory.getMetadataReader(resource);
                String className = metadataReader.getClassMetadata().getClassName();
                Class<?> aClass = Class.forName(className);
//                logger.info("class name is [{}]", className);
                if (!aClass.isInterface()) {
                    BizDataStrategy dataStrategy = (BizDataStrategy) SpringUtil.getBean(aClass);
                    String deviceType = dataStrategy.getDeviceType();
                    this.dataStrategyMap.put(deviceType, dataStrategy);
                }
            }
        } catch (Exception ioException) {
            ioException.printStackTrace();
        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.initDataStrategyMap();
    }
}

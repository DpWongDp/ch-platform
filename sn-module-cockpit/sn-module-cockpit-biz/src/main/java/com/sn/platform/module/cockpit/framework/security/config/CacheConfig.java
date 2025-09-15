package com.sn.platform.module.cockpit.framework.security.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;


@Configuration
@EnableCaching
@Slf4j
public class CacheConfig {

    @Bean("energyCacheManager")
    public CacheManager energyCacheManager(RedisConnectionFactory redisConnectionFactory) {
        log.info("开始创建 energyCacheManager...");

        // 默认配置 - 1小时
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofHours(1))
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));

        // 专门的缓存配置
        Map<String, RedisCacheConfiguration> cacheConfigurations = new HashMap<>();

        // 保留日级和月级缓存，去掉小时级缓存
        cacheConfigurations.put("energyData_1", defaultConfig.entryTtl(Duration.ofSeconds(15)));      // 日级别：15s缓存
        cacheConfigurations.put("energyData_3", defaultConfig.entryTtl(Duration.ofDays(1)));       // 月级别：1天缓存

        // 保留其他业务缓存
        cacheConfigurations.put("energyRanking", defaultConfig.entryTtl(Duration.ofSeconds(30)));
        cacheConfigurations.put("energyItemization", defaultConfig.entryTtl(Duration.ofSeconds(30)));

        // 添加详细日志验证配置
        log.info("缓存配置详情（已移除小时级缓存，保留日级和月级缓存）：");
        cacheConfigurations.forEach((cacheName, config) -> {
            Duration ttl = config.getTtl();
            log.info("  {} -> TTL: {}秒 ({})", cacheName, ttl.getSeconds(), formatDuration(ttl));
        });

        RedisCacheManager cacheManager = RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(defaultConfig)
                .withInitialCacheConfigurations(cacheConfigurations)
                .transactionAware()
                .build();

        log.info("energyCacheManager 创建完成 - 平衡了性能和实时性");
        return cacheManager;
    }

    private String formatDuration(Duration duration) {
        long seconds = duration.getSeconds();
        if (seconds < 60) return seconds + "秒";
        if (seconds < 3600) return (seconds / 60) + "分钟";
        if (seconds < 86400) return (seconds / 3600) + "小时";
        return (seconds / 86400) + "天";
    }

}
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
        log.info("开始创建energyCacheManager...");

        // 专门为能源接口设置的缓存配置 - 统一30秒
        RedisCacheConfiguration energyConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofSeconds(60))  // 统一30秒
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));

        // 默认配置 - 使用全局的1小时
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofHours(1))
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));

        // 为不同缓存设置不同配置
        Map<String, RedisCacheConfiguration> cacheConfigurations = new HashMap<>();

        // 能源用量数据缓存 - 30秒
        cacheConfigurations.put("energyData", energyConfig);
        cacheConfigurations.put("energyDataHour", energyConfig);
        cacheConfigurations.put("energyDataDay", energyConfig.entryTtl(Duration.ofMinutes(5)));
        cacheConfigurations.put("energyDataMonth", energyConfig.entryTtl(Duration.ofMinutes(30)));

        // 能耗排名缓存 - 30秒
        cacheConfigurations.put("energyRanking", energyConfig);

        // 分项能耗缓存 - 30秒
        cacheConfigurations.put("energyItemization", energyConfig);

        log.info("缓存配置完成：");
        log.info("  energyData -> TTL: 60秒");
        log.info("  energyRanking -> TTL: 60秒");
        log.info("  energyItemization -> TTL: 60秒");

        RedisCacheManager cacheManager = RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(defaultConfig)
                .withInitialCacheConfigurations(cacheConfigurations)
                .transactionAware()
                .build();

        log.info("energyCacheManager创建完成");
        return cacheManager;
    }
}
package com.sn.platform.framework.mybatis.core.cache;

import com.sn.platform.framework.common.util.spring.SpringUtils;
import lombok.Getter;
import org.apache.ibatis.cache.Cache;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * <h1>Redis 缓存</h1>
 * @author laona
 * @since 2025/1/20
 */
public class MyBatisRedisCache implements Cache {

    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    @Getter
    private final String id;
    private RedisTemplate<String, Object> redisTemplate;

    public MyBatisRedisCache(String id) {
        if (id == null) {
            throw new IllegalArgumentException("Cache ID cannot be null");
        }
        this.id = id;
    }

    @Override
    public void putObject(Object key, Object value) {
        try {
            getRedisTemplate().opsForValue().set(getKey(key), value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to put object into Redis cache", e);
        }
    }

    @Override
    public Object getObject(Object key) {
        try {
            return getRedisTemplate().opsForValue().get(getKey(key));
        } catch (Exception e) {
            throw new RuntimeException("Failed to get object from Redis cache", e);
        }
    }

    @Override
    public Object removeObject(Object key) {
        try {
            getRedisTemplate().delete(getKey(key));
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Failed to remove object from Redis cache", e);
        }
    }

    @Override
    public void clear() {
        try {
            // 删除所有以缓存 ID 为前缀的键
            getRedisTemplate().delete(getRedisTemplate().keys(getPrefix() + ":*"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to clear Redis cache", e);
        }
    }

    @Override
    public int getSize() {
        try {
            return getRedisTemplate().keys(getPrefix() + ":*").size();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get cache size from Redis", e);
        }
    }

    @Override
    public ReadWriteLock getReadWriteLock() {
        return readWriteLock;
    }

    // 使用缓存 ID 和键拼接作为 Redis 键
    private String getKey(Object key) {
        return getPrefix() + ":" + key.toString();
    }

    /**
     * mybatis_cache:${id}, 后面没有冒号
     */
    private String getPrefix() {
        return "mybatis_cache:" + id;
    }

    private RedisTemplate<String, Object> getRedisTemplate() {
        if (redisTemplate == null) {
            redisTemplate = SpringUtils.getBean("redisTemplate");
        }
        return redisTemplate;
    }
}

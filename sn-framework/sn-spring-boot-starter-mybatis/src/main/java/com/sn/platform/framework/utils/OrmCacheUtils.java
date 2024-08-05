package com.sn.platform.framework.utils;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/**
 * <h1>ORM 缓存工具类</h1>
 * @author laona
 * @since 2024/1/31
 */
public class OrmCacheUtils {
    
    private OrmCacheUtils() {
    }
    
    private static final List<OrmCache> CACHES = new CopyOnWriteArrayList<>();
    
    public static synchronized List<OrmCache> getInstance() {
        return CACHES;
    }
    
    public static void add(OrmCache ormCache) {
        getInstance().add(ormCache);
    }
    
    public static OrmCache getByMapperName(String name) {
        AtomicReference<OrmCache> ormCache = new AtomicReference<>();
        CACHES.parallelStream()
                .filter(oc -> StrUtil.equals(oc.getMapperName(), name))
                .findFirst()
                .ifPresent(ormCache::set);
        return ormCache.get();
    }
    
    public static OrmCache getByTableName(String name) {
        AtomicReference<OrmCache> ormCache = new AtomicReference<>();
        CACHES.parallelStream()
                .filter(oc -> StrUtil.equals(oc.getTableName(), name))
                .findFirst()
                .ifPresent(ormCache::set);
        return ormCache.get();
    }
    
    public static OrmCache getByEntityName(String name) {
        AtomicReference<OrmCache> ormCache = new AtomicReference<>();
        CACHES.parallelStream()
                .filter(oc -> StrUtil.equals(oc.getEntityName(), name))
                .findFirst()
                .ifPresent(ormCache::set);
        return ormCache.get();
    }
    
    @Getter
    @Setter
    public static class OrmCache {
        private String mapperName;
        private String tableName;
        private String entityName;
        private String mapperPackageName;
        private String entityPackageName;
        private BaseMapperX<Object> mapperClazz;
        private Class<?> entityClazz;
    }
}

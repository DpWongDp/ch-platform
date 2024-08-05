package com.sn.platform.module.maintenance.event;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.ClassScanner;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.utils.OrmCacheUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Set;

/**
 * <h1>系统模块所有实体变动检测事件处理</h1>
 *
 * @author laona
 * @since 2024年2月27日
 */
@Slf4j
@Component
public class GlobalMaintenanceEventRecordHandler {

    @Resource
    private ApplicationContext applicationContext;
    
    /**
     * 当前 ORM 缓存对象，需要根据 syncTables 中声明的表名进行缓存。
     */
    @PostConstruct
    public void contextLoad() {
        // 处理 DO
        Set<Class<?>> tableResultSet = ClassScanner.scanPackageByAnnotation(
                "com.sn.platform.module.maintenance.dal.dataobject", TableName.class);
        log.info("[GlobalMaintenanceEventRecordHandler] 拥有[{}]个实体", tableResultSet.size());
        for (Class<?> aClass : tableResultSet) {
            TableName annotation = aClass.getAnnotation(TableName.class);
            // 表名
            String value = annotation.value();
            // 全路径包名 + 类名
            String packageName = aClass.getCanonicalName();
            String clazzName = aClass.getSimpleName();
            
            OrmCacheUtils.OrmCache ormCache = new OrmCacheUtils.OrmCache();
            ormCache.setEntityName(clazzName);
            ormCache.setTableName(value);
            ormCache.setEntityClazz(aClass);
            ormCache.setEntityPackageName(packageName);
            
            OrmCacheUtils.add(ormCache);
        }
        
        
        Set<Class<?>> mapperResultSet = ClassScanner.scanPackageByAnnotation(
                "com.sn.platform.module.maintenance.dal.mysql", Mapper.class);
        log.info("[GlobalMaintenanceEventRecordHandler] 拥有[{}]个mapper", mapperResultSet.size());
        for (Class<?> aClass : mapperResultSet) {
            // 全路径包名 + 类名
            Type type = aClass.getGenericInterfaces()[0];
            Class<?> genericType = null;
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] typeArguments = parameterizedType.getActualTypeArguments();
                
                if (typeArguments.length > 0 && typeArguments[0] instanceof Class) {
                    genericType = (Class<T>) typeArguments[0];
                }
                OrmCacheUtils.OrmCache ormCache = OrmCacheUtils.getByEntityName(genericType.getSimpleName());
                ormCache.setMapperName(aClass.getSimpleName());
                ormCache.setMapperClazz((BaseMapperX<Object>) applicationContext.getBean(aClass));
                ormCache.setMapperPackageName(aClass.getCanonicalName());
            }
        }
        if (log.isDebugEnabled()) {
            log.debug("ORM 缓存对象: [{}]", JSONUtil.toJsonStr(OrmCacheUtils.getInstance()));
        }
    }

    
    
    /**
     * 当前表是否为需要排除的表
     * <p>
     *     includeTables 中包含，则说明不需要排除；
     *     excludedTables 中包含，则说明需要排除；
     * @param excludes 排除列表
     * @param includes 包含列表
     * @param tableName 表名
     * @return 需要排除(不处理) -> true，不需要排除(需要处理) -> false
     */
    public static Boolean isExclude(Collection<String> excludes, Collection<String> includes, String tableName) {
        // if (CollUtil.isEmpty(excludes) && CollUtil.isEmpty(includes)) {
        //     // excludes + includes 都为空，则当前表不排除
        //     return false;
        // }
        if (CollUtil.isNotEmpty(includes) && !CollUtil.contains(includes, tableName) && CollUtil.isEmpty(excludes)) {
            // includes 中存在，则当前表不排除
            return true;
        }
        if (CollUtil.isNotEmpty(excludes) && CollUtil.contains(excludes, tableName)) {
            // excludes 中包含，则当前表排除
            return true;
        }
        return false;
    }
}

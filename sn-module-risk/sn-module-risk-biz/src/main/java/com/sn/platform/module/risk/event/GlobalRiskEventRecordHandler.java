package com.sn.platform.module.risk.event;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.ClassScanner;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.utils.OrmCacheUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Set;

/**
 * <h1>安全风险模块所有实体变动检测事件处理</h1>
 *
 * @author laona
 * @since 2024/1/30
 */
@Slf4j
@Component
public class GlobalRiskEventRecordHandler {

    @Resource
    private ApplicationContext applicationContext;
    
    
    @Async
    @EventListener
    @Transactional(isolation = Isolation.READ_UNCOMMITTED, rollbackFor = Exception.class, propagation = Propagation.NESTED)
    public void riskEventRecordHandler(EntityEvent event) {
    }
    
    @SuppressWarnings("Unchecked")
    @PostConstruct
    public void contextLoad() {
        // 处理 DO
        Set<Class<?>> tableResultSet = ClassScanner.scanPackageByAnnotation(
                "com.sn.platform.module.risk.dal.dataobject", TableName.class);
        log.info("[GlobalRiskEventRecordHandler] 拥有[{}]个实体", tableResultSet.size());
        for (Class<?> aClass : tableResultSet) {
            // 全路径包名 + 类名
            String packageName = aClass.getCanonicalName();
            String clazzName = aClass.getSimpleName();
            
            TableName annotation = aClass.getAnnotation(TableName.class);
            // 表名
            String value = annotation.value();
            
            OrmCacheUtils.OrmCache ormCache = new OrmCacheUtils.OrmCache();
            ormCache.setEntityName(clazzName);
            ormCache.setTableName(value);
            ormCache.setEntityClazz(aClass);
            ormCache.setEntityPackageName(packageName);
            OrmCacheUtils.add(ormCache);
        }
        
        // 处理 mapper
        Set<Class<?>> mapperResultSet = ClassScanner.scanPackageByAnnotation(
                "com.sn.platform.module.risk.dal.mysql", Mapper.class);
        log.info("[GlobalRiskEventRecordHandler] 拥有[{}]个mapper", mapperResultSet.size());
        for (Class<?> aClass : mapperResultSet) {
            // // 全路径包名 + 类名
            // String packageName = rs.getCanonicalName();
            Type type = aClass.getGenericInterfaces()[0];
            Class<?> genericType = null;
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] typeArguments = parameterizedType.getActualTypeArguments();
                
                if (typeArguments.length > 0 && typeArguments[0] instanceof Class) {
                    genericType = (Class<?>) typeArguments[0];
                }
                OrmCacheUtils.OrmCache ormCache = OrmCacheUtils.getByEntityName(genericType.getSimpleName());
                ormCache.setMapperName(aClass.getSimpleName());
                ormCache.setMapperClazz((BaseMapperX<Object>) applicationContext.getBean(aClass));
                ormCache.setMapperPackageName(aClass.getCanonicalName());
            }
        }
        log.debug("ORM 缓存对象 size = [{}]", CollectionUtil.size(OrmCacheUtils.getInstance()));
    }
}

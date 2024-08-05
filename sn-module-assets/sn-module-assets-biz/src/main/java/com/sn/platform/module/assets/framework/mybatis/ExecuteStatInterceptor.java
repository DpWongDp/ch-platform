package com.sn.platform.module.assets.framework.mybatis;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.utils.OrmCacheUtils;
import com.sn.platform.module.assets.event.EntityEvent;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.mapping.SqlSource;
import org.apache.ibatis.plugin.*;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

/**
 * <h1>System 模块自定义全局 Mybatis 拦截器</h1>
 * 仅对当前模块有效
 * @author laona
 * @since 2024年2月27日
 */
@Slf4j
@Component
@Intercepts(value = {
        @Signature(type = Executor.class, method = "update", args = {
                MappedStatement.class, Object.class
        }),
})
public class ExecuteStatInterceptor implements Interceptor {
    
    @Resource
    @Lazy
    private ApplicationEventPublisher publisher;
    
    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        MappedStatement ms = (MappedStatement) invocation.getArgs()[0];
        Object parameter = invocation.getArgs()[1];
        SqlCommandType sqlCommandType = ms.getSqlCommandType();
        if (log.isDebugEnabled()) {
            log.info("当前sql执行方式: [{}]", sqlCommandType.toString());
        }
        Object result = invocation.proceed();
        SqlCommandType sct = ms.getSqlCommandType();
        int endIndex = ms.getId().lastIndexOf(".");
        String mapperClazzName = ms.getId().substring(0, endIndex);
        mapperClazzName = mapperClazzName.substring(mapperClazzName.lastIndexOf(".")+1);
        // 如果当前数据库表不需要处理，则跳过
        if (ObjectUtil.isNull(OrmCacheUtils.getByMapperName(mapperClazzName))) {
            return result;
        }
        // 后移一位去掉 '.'
        String methodName = ms.getId().substring(endIndex + 1);
        String id = convertParameterToStr(parameter);
        if (sct == SqlCommandType.INSERT) {
            processInsert(id, mapperClazzName, methodName);
        } else if (sct == SqlCommandType.DELETE || sct == SqlCommandType.UPDATE && isLogicDeleted(ms.getSqlSource(), parameter)) {
            // 判断删除 + 逻辑删除
            processDelete(id, mapperClazzName, methodName);
        } else if (sct == SqlCommandType.UPDATE) {
            processUpdate(id, mapperClazzName, methodName);
        }
        // log.info("mybatis 拦截器: [{}]", JSONUtil.toJsonStr(result));
        return result;
    }
    
    private void processUpdate(String id, String clazzName, String methodName) {
        EntityEvent event = EntityEvent.of(id, clazzName, methodName, SqlCommandType.UPDATE.toString().toLowerCase());
        if (validate(event)) {
            publisher.publishEvent(event);
        } else {
            log.error("异常更新数据: [{}]", JSONUtil.toJsonStr(event));
        }
    }
    
    private void processDelete(String id, String clazzName, String methodName) {
        EntityEvent event = EntityEvent.of(id, clazzName, methodName, SqlCommandType.DELETE.toString().toLowerCase());
        if (validate(event)) {
            publisher.publishEvent(event);
        } else {
            log.error("异常删除数据: [{}]", JSONUtil.toJsonStr(event));
        }
    }
    
    private void processInsert(String id, String clazzName, String methodName) {
        EntityEvent event = EntityEvent.of(id, clazzName, methodName, SqlCommandType.INSERT.toString().toLowerCase());
        if (validate(event)) {
            publisher.publishEvent(event);
        } else {
            log.error("异常插入数据: [{}]", JSONUtil.toJsonStr(event));
        }
    }
    
    /**
     * 校验所有参数是否为空
     */
    private boolean validate(EntityEvent event) {
        return !StrUtil.hasBlank(event.getId(), event.getClzzName(), event.getMethodName(), event.getSqlCommandType());
    }
    
    private String convertParameterToStr(Object parameter) {
        Map<String, Object> paramMap = BeanUtil.beanToMap(parameter);
        // 只有一个 ID
        if (parameter instanceof Number || parameter instanceof String) {
            if (log.isDebugEnabled()) {
                log.info("id: [{}]", parameter);
            }
            return parameter.toString();
        }
        // 处理对象
        if (log.isDebugEnabled()) {
            log.info("id: id = [{}], body: [{}]", paramMap.get("id"), JSONUtil.toJsonStr(paramMap));
        }
        if (paramMap.containsKey("et")) {
            Map<String, Object> et = BeanUtil.beanToMap(paramMap.get("et"));
            return Optional.ofNullable(et.get("id")).map(Object::toString).orElse(null);
        } else if (paramMap.containsKey("param1")) {
            // 没有则传空值
            Map<String, Object> param1 = BeanUtil.beanToMap(paramMap.get("param1"));
            if (MapUtil.isNotEmpty(param1) && param1.containsKey("id")) {
                return Optional.ofNullable(param1.get("id")).map(Object::toString).orElse(null);
            }
            if (MapUtil.isNotEmpty(param1) && param1.containsKey("paramNameValuePairs")) {
                return Optional.ofNullable(param1.get("paramNameValuePairs"))
                        .map(BeanUtil::beanToMap)
                        .map(m -> m.get("MPGENVAL1"))
                        .map(Object::toString)
                        .orElse(null);
            }
        }
        // 如果没有 id 值，则返回空，
        return Optional.ofNullable(paramMap.get("id")).map(Object::toString).orElse(null);
        
    }
    
    /**
     * 判断是否为逻辑删除
     */
    private boolean isLogicDeleted(SqlSource sqlSource, Object parameter) {
        BoundSql boundSql = sqlSource.getBoundSql(parameter);
        String sql = boundSql.getSql();
        return StrUtil.containsAll(sql, "deleted=1", "deleted=0");
    }
    
    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }
    
    @Override
    public void setProperties(Properties properties) {
        Interceptor.super.setProperties(properties);
    }
    
}

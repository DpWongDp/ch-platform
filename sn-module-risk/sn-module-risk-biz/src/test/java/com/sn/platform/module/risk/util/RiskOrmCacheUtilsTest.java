package com.sn.platform.module.risk.util;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.utils.OrmCacheUtils;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <h1>ORM 缓存工具类测试</h1>
 * @author laona
 * @since 2024-06-20
 */
@Slf4j
@SpringBootTest
class RiskOrmCacheUtilsTest {
    
    @Test
    void testOrmCacheUtils() {
        List<OrmCacheUtils.OrmCache> ormCacheList = OrmCacheUtils.getInstance();
        assertNotNull(ormCacheList);
        assertFalse(ormCacheList.isEmpty());
        
        OrmCacheUtils.OrmCache casualPhotoOrmCache = OrmCacheUtils.getByTableName("risk_casual_photo");
        assertNotNull(casualPhotoOrmCache);
        assertEquals(casualPhotoOrmCache.getEntityClazz(), CasualPhotoDO.class);
    }
    
    @Test
    void getByTableName() throws NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
        
        OrmCacheUtils.OrmCache inspectRecordOrmCache = OrmCacheUtils.getByTableName("risk_inspect_record");
        BaseMapperX<Object> mapperClazz = inspectRecordOrmCache.getMapperClazz();
        Class<Object> entityClazz = (Class<Object>) inspectRecordOrmCache.getEntityClazz();
        
        Object inspectRecord = entityClazz.newInstance();
        Method setInspectNameMethod = entityClazz.getDeclaredMethod("setInspectName", String.class);
        Object newInspectRecord = setInspectNameMethod.invoke(inspectRecord, "测试-反射DO");
        log.info("反射设置实体参数结果: [{}]", JSONUtil.toJsonStr(newInspectRecord));
        log.info("反射设置实体参数: [{}]", JSONUtil.toJsonStr(inspectRecord));
        
        Object insertResult = mapperClazz.insert(inspectRecord);
        log.info(" mapper  方法执行结果: [{}]", insertResult);
        assertEquals(1, insertResult);
        
        int deleteResult = mapperClazz.deleteById(inspectRecord);
        assertEquals(1, deleteResult);
    }
    
}
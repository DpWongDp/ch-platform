package com.sn.platform.module.risk.dal;

import cn.hutool.core.lang.ClassScanner;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author laona
 * @since 2024/1/24
 */
@Slf4j
@SpringBootTest
public class DataObjectTest {
    
    private static final Map<String, String> entityMap = new ConcurrentHashMap<>(16);
    
    @BeforeAll
    static void content() {
        Set<Class<?>> scannedResultSet = ClassScanner.scanPackageByAnnotation(
                "com.sn.platform.module.risk.dal.dataobject", TableName.class);
        scannedResultSet
                .parallelStream()
                .forEach(rs -> {
                    TableName annotation = rs.getAnnotation(TableName.class);
                    // 表名
                    String value = annotation.value();
                    // 全路径包名 + 类名
                    String packageName = rs.getCanonicalName();
                    entityMap.put(value, packageName);
                });
    }
    
    
    @Test
    void test() {
        log.info("entityMap = [{}]", JSONUtil.toJsonStr(entityMap));
    }
    
    @Test
    void test_InspectRecordDO() {
        final String tableName = "risk_inspect_record";
        
        String riskInspectRecordPackageName = entityMap.get(tableName);
        
        Class<?> clazzForName = ClassUtil.loadClass(riskInspectRecordPackageName);
        TableName tableNameAnnotation = InspectRecordDO.class.getAnnotation(TableName.class);
        
        assertEquals(clazzForName.getCanonicalName(), riskInspectRecordPackageName);
        assertEquals(tableName, tableNameAnnotation.value());
    }
}

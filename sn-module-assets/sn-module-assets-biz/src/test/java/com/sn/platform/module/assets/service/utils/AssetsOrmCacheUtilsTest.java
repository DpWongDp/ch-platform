package com.sn.platform.module.assets.service.utils;

import com.sn.platform.framework.utils.OrmCacheUtils;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author laona
 * @since 2024-07-02
 */
@Slf4j
@SpringBootTest
public class AssetsOrmCacheUtilsTest {

    @Test
    void testOrmCacheUtils() {
        List<OrmCacheUtils.OrmCache> ormCacheList = OrmCacheUtils.getInstance();
        assertNotNull(ormCacheList);
        assertFalse(ormCacheList.isEmpty());
        
        String tableName = "assets_tool_adjusting";
        OrmCacheUtils.OrmCache toolAdjustingOrmCache = OrmCacheUtils.getByTableName(tableName);
        assertNotNull(toolAdjustingOrmCache);
        assertSame(toolAdjustingOrmCache.getEntityClazz(), ToolAdjustingDO.class);
    }

    
}

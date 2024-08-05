package com.sn.platform.module.maintenance.event;

import com.sn.platform.framework.common.util.collection.SetUtils;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author laona
 * @since 2024-07-09
 */
class FerryPropertiesTest {
    
    @Test
    void isExcludedTable_allNotEmpty() {
        
        Set<String> includeTables = SetUtils.asSet("a1", "a2", "a3", "common");
        
        Set<String> excludedTables = SetUtils.asSet("b1", "b2", "b3", "common");
        
        // 需要排除(不处理) -> true，不需要排除(需要处理) -> false
        assertTrue(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, includeTables, "b1"));
        assertFalse(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, includeTables, "a1"));
        assertFalse(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, includeTables, "c1"));
        assertTrue(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, includeTables, "common"));
        
    }
    
    @Test
    void isExcludedTable_includeTablesEmpty() {
        
        Set<String> excludedTables = SetUtils.asSet("b1", "b2", "b3");
        
        // 需要排除(不处理) -> true，不需要排除(需要处理) -> false
        assertTrue(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, null, "b1"));
        assertFalse(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, null, "a1"));
        assertFalse(GlobalMaintenanceEventRecordHandler.isExclude(excludedTables, null, "c1"));
    }
    
    @Test
    void isExcludedTable_excludedTablesEmpty() {
        
        Set<String> includeTables = SetUtils.asSet("a1", "a2", "a3");
        
        // 需要排除(不推送到摆渡服务) -> true，不需要排除(推送到摆渡服务) -> false
        assertTrue(GlobalMaintenanceEventRecordHandler.isExclude(null, includeTables, "b1"));
        assertFalse(GlobalMaintenanceEventRecordHandler.isExclude(null, includeTables, "a1"));
        assertTrue(GlobalMaintenanceEventRecordHandler.isExclude(null, includeTables, "c1"));
    }
    
    
}
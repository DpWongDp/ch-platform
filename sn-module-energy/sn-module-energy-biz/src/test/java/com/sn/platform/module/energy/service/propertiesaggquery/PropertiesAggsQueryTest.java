package com.sn.platform.module.energy.service.propertiesaggquery;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.util.collection.SetUtils;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.common.constants.BaseEsConstants;
import org.dromara.easyes.common.utils.CollectionUtils;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;
import java.util.Set;

/**
 * @author laona
 * @since 2024-07-01
 */
@Slf4j
@SpringBootTest
public class PropertiesAggsQueryTest {
    
    @Resource
    private PropertyDocumentMapper propertyDocumentMapper;
    
    @Test
    void test_aggQuery() {
        String property = "";
        if (StrUtil.isNotBlank(property)) {
            log.info("str is empty");
        }
        String indexName = "properties_64_alias";
        Set<String> deviceIds = SetUtils.asSet("333");
        Set<String> properties = SetUtils.asSet("online", "WP", "IA");
        LambdaEsQueryWrapper<PropertyDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexName)
                // DeviceId, device_id
                .in(StrUtil.toUnderlineCase(FieldUtils.val(PropertyDocument::getDeviceId)), deviceIds)
                .in(CollectionUtils.isNotEmpty(properties), PropertyDocument::getProperty, properties)
                // .groupBy(FieldUtils.val(PropertyDocument::getProperty))
                .groupBy(true, FieldUtils.val(PropertyDocument::getProperty) + BaseEsConstants.KEYWORD_SUFFIX)
                .orderByDesc(PropertyDocument::getTimestamp);
        SearchResponse searchResponse = propertyDocumentMapper.search(queryWrapper);
        
        log.info("response: [{}]", JSONUtil.toJsonStr(searchResponse.getAggregations()));
        
    }
}

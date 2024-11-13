package com.sn.platform.module.energy.service.metering;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * <h1>能源数据查询测试类</h1>
 * @author laona
 * @since 2024-11-13
 */
@Slf4j
@SpringBootTest
public class MeteringServiceTest {
    
    @Resource
    private ElectricMeterMapper electricMeterMapper;
 
    @Test
    void test_esQuery() {
        String indexName = "biz_electric_logs_1854336826572300289_alias";
        long from = 1725120000000L;
        long to = 1730390399000L;
        List<ElectricMeterDocument> electricMeterDocumentList = electricMeterMapper.selectList(
                EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                        .indexName(indexName)
                        .between(ElectricMeterDocument::getCollectionTime, from, to)
        );
        // Assert.notEmpty(electricMeterDocumentList, "数据为空");
        log.info("indexName: [{}], timestamp: [{},{}] ：[{}]", indexName, from, to,JSONUtil.toJsonStr(electricMeterDocumentList));
    }
}

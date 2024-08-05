package com.sn.platform.module.energy.service.carbonletout;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.elasticsearch.action.search.SearchResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.Set;

/**
 * @author LLD
 * @date 2024/5/24
 */
@Slf4j
@SpringBootTest
public class CarbonLetOutServiceTest {

    @Resource
    private ElectricMeterMapper electricMeterMapper;

    @Test
    void test_carbonLetOutDeviceJob() {

        Set<String> indexNames = Collections.singleton(
                ElectricMeterMapper.getAndFormatIndexNameAlias.get(String.valueOf(64)));

        DateTime monthStartTime = DateUtil.beginOfMonth(DateTime.of("2024-05-20 00:00:00", "yyyy-MM-dd HH:mm:ss"));
        DateTime monthEndTime = DateUtil.endOfMonth(DateTime.of("2024-05-20 00:00:00", "yyyy-MM-dd HH:mm:ss"));

        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexNames.toArray(new String[0]));
        queryWrapper.between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(monthStartTime),
                LocalDateTimeUtils.getTimestamp(monthEndTime));
        queryWrapper.sum(ElectricMeterDocument::getValue);

        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
        log.info("统计结果：[{}]", JSONUtil.toJsonStr(searchResponse));
    }
}

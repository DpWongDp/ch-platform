package com.sn.platform.module.rule.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static cn.hutool.core.lang.Assert.isNull;
import static cn.hutool.core.lang.Assert.isTrue;

/**
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
public class RuleApplicationTest {
    
    @Test
    void contextLoads() {
    
    }
    
    @Test
    void test_JsonUtilConvert() {
        Map map1 = BeanUtil.toBean(null, Map.class);
        isNull(map1, "入参: null");
        
        Map map2 = BeanUtil.toBean(StrUtil.EMPTY, Map.class);
        isTrue(CollectionUtil.isEmpty(map2), "入参: ''");
        
        Map map3 = BeanUtil.toBean(StrUtil.NULL, Map.class);
        isTrue(CollectionUtil.isEmpty(map3), "入参: 'null'");
        
        Map map4 = BeanUtil.toBean(new ArrayList<>(0), Map.class);
        isTrue(CollectionUtil.isEmpty(map4), "入参: 其他对象");
    }
}

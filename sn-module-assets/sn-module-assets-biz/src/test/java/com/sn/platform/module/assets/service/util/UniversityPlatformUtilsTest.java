package com.sn.platform.module.assets.service.util;

import cn.hutool.core.lang.Assert;
import com.sn.platform.module.assets.util.UniversityPlatformUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

/**
 * <h1>API工具测试类</h1>
 * @author laona
 * @since 2024-11-13
 */
@Slf4j
@SpringBootTest
public class UniversityPlatformUtilsTest {
    
    @Resource
    private UniversityPlatformUtils utils;
    
    @Test
    void test_getToken() {
        String result = utils.getToken();
        Assert.notBlank(result, "获取token失败");
    }
    
    @Test
    void test_getLatestProperties() {
        String deviceCode = "33020000001320000005";
        List<Map<String, Object>> resultList = utils.getProperties(deviceCode);
        Assert.notEmpty(resultList, "获取最新物模型失败");
        Assert.notNull(resultList.get(0), "物模型为空");
        Assert.isTrue(deviceCode.equals(String.valueOf(resultList.get(0).get("deviceId"))), "当前设备不存在");
    }
}

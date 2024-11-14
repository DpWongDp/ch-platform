package com.sn.platform.module.assets.service.util;

import cn.hutool.core.lang.Assert;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.openapi.HttpRequest;
import com.sn.platform.framework.common.openapi.Response;
import com.sn.platform.framework.common.openapi.SimpleHttpRequest;
import com.sn.platform.framework.common.util.openapi.OpenApiUtils;
import com.sn.platform.module.assets.util.UniversityPlatformUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.impl.client.HttpClientBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.HashMap;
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
        log.info(result);
        Assert.notBlank(result, "获取token失败");
    }
    
    @Test
    void test_getLatestProperties() {
        String deviceCode = "34020000001320000011";
        List<Map<String, Object>> resultList = utils.getProperties(deviceCode);
        log.info("test_getLatestProperties: [{}]", JSONUtil.toJsonStr(resultList));
        Assert.notEmpty(resultList, "获取最新物模型失败");
        Assert.notNull(resultList.get(0), "物模型为空");
        Assert.isTrue(deviceCode.equals(String.valueOf(resultList.get(0).get("deviceId"))), "当前设备不存在");
    }
    
    @Test
    void test_controlSomeone_111() {
        String deviceCode = "33020000001320000005";
        String clientId = "KKkENfbXAMQYpQfJ";
        String secureKey = "tPdJTd2jyEB7nTNfTH7YcShp3SHpXhtc";
        
        String url = "http://192.168.1.245:9091/api" + "/" + deviceCode + "/properties";
        
        log.info(url);
        HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build());
        Map<String, Object> params = new HashMap<>();
        params.put("flv_url", 1);
        
        Map<String, String> headers = OpenApiUtils.createHeadersOfJsonString(JSON.toJSONString(params), clientId, secureKey);
        request.headers(headers);
        log.info("Headers: [{}]", headers);
        request.requestBody(JSON.toJSONString(params));
        
        try {
            Response response = request.post();
            log.info("response: [{}]", JSON.parse(response.asBytes()));
        } catch (IOException e) {
            log.error("response: [{}]", e.getMessage(), e);
        }
    }
    
    @Test
    void test_controlSomeone() {
        String deviceCode = "33020000001320000005";
        List<Map<String, Object>> resultList = utils.getProperties(deviceCode);
        log.info("test_getLatestProperties: [{}]", JSONUtil.toJsonStr(resultList));
        Assert.notEmpty(resultList, "获取最新物模型失败");
        Assert.notNull(resultList.get(0), "物模型为空");
        Assert.isTrue(deviceCode.equals(String.valueOf(resultList.get(0).get("deviceId"))), "当前设备不存在");
    }
    
    
    @Test
    void test_callFunction() {
        String functionId = "getPreviewURL";
        String deviceCode = "34020000001320000012";
        String clientId = "KKkENfbXAMQYpQfJ";
        String secureKey = "tPdJTd2jyEB7nTNfTH7YcShp3SHpXhtc";
        // /device/instance/{deviceId}/function/{functionId}
        String url = "http://192.168.1.245:9091/api" + "/device/instance/" + deviceCode + "/function/" + functionId;
        
        log.info("[test_callFunction] test_callFunction: [{}]", url);
        HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build());
        String body = """
                {
                  "streamType": "1",
                  "protocol": "rtsp"
                }
                """;
        // OpenApiUtils.createHeadersOfJsonString(param, clientId, secureKey);
        Map<String, String> headers = OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey);
        request.headers(headers);
        log.info("[test_callFunction] headers: [{}]",headers);
        request.requestBody(body);
        
        try {
            Response response = request.post();
            log.info("[test_callFunction]: [{}]", JSON.parse(response.asBytes()));
        } catch (IOException e) {
           log.error("发生异常: [{}]", e.getLocalizedMessage(), e);
        }
    }
    
    @Test
    void test_callFunction_onUtils() {
        String functionId = "getPreviewURL";
        String deviceCode = "34020000001320000012";
        // String clientId = "KKkENfbXAMQYpQfJ";
        // String secureKey = "tPdJTd2jyEB7nTNfTH7YcShp3SHpXhtc";
        Map map = utils.invokedFunction(
                functionId, deviceCode, Map.of("streamType", "1", "protocol", "rtsp"), Map.class);
        log.info("[test_callFunction_onUtils] 结果: [{}]", JSONUtil.toJsonStr(map));
        Assert.notEmpty(map, "结果为空");
    }
    
    @Test
    void test_callFunction_onUtils2() {
        String functionId = "getPreviewURL";
        String deviceCode = "34020000001320000012";
        // String clientId = "KKkENfbXAMQYpQfJ";
        // String secureKey = "tPdJTd2jyEB7nTNfTH7YcShp3SHpXhtc";
        Map map = utils.invokedFunction(
                functionId, deviceCode, JSON.toJSONString(Map.of("streamType", "1", "protocol", "rtsp")), Map.class);
        log.info("[test_callFunction_onUtils] 结果: [{}]", JSONUtil.toJsonStr(map));
        Assert.notEmpty(map, "结果为空");
    }
}

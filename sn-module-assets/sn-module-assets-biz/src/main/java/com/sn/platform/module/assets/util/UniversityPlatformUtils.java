package com.sn.platform.module.assets.util;

import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.openapi.HttpRequest;
import com.sn.platform.framework.common.openapi.Response;
import com.sn.platform.framework.common.openapi.SimpleHttpRequest;
import com.sn.platform.framework.common.util.openapi.OpenApiUtils;
import com.sn.platform.module.assets.config.PlatformProperties;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.impl.client.HttpClientBuilder;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <h1>统一管理平台工具类</h1>
 * 通过调用统一管理平台进行进行
 *
 * @author laona
 * @since 2024-11-13
 */
@Slf4j
@Component
public class UniversityPlatformUtils {
    
    @Resource
    private PlatformProperties properties;
    
    /**
     * 函数调用
     *
     * @param functionId 函数id
     * @param deviceCode 设备编号
     * @param body       参数(json字符串)
     * @param returnType 返回结果类型
     * @param <R>        java.lang.Class
     * @return 返回
     */
    public <R> R invokedFunction(String functionId, String deviceCode, String body, Class<R> returnType) {
        String url = "http://192.168.1.245:9091/api" + "/device/instance/" + deviceCode + "/function/" + functionId;
        
        log.debug("[test_callFunction] test_callFunction: [{}]", url);
        HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build());
        Map<String, String> headers = headers(body, properties.getClientId(), properties.getSecureKey());
        request.headers(headers);
        log.debug("[test_callFunction] headers: [{}]", headers);
        request.requestBody(body);
        
        try {
            Response response = request.post();
            return JSON.parseObject(response.asBytes(), returnType);
        } catch (IOException e) {
            log.error("发生异常: [{}]", e.getLocalizedMessage(), e);
            throw exception(e.getLocalizedMessage(), e);
        }
    }
    
    /**
     * 函数调用
     *
     * @param functionId 函数id
     * @param deviceCode 设备编号
     * @param params     参数(map)
     * @param returnType 返回结果类型
     * @param <R>        java.lang.Class
     * @return 返回
     */
    public <R> R invokedFunction(String functionId, String deviceCode, Map<String, Object> params, Class<R> returnType) {
        return invokedFunction(functionId, deviceCode, JSON.toJSONString(params), returnType);
    }
    
    /**
     * 设备属性下发
     *
     * @param deviceCode 设备编码
     * @return 物模型属性 [{"key":"val"}]
     */
    public List<Map<String, Object>> controlSomeone(@NotNull String deviceCode, Map<String, Object> params) {
        if (StringUtils.isBlank(deviceCode)) {
            throw exception("deviceCode不能为空");
        }
        String url = properties.getBaseUrl() + "/device/instance/" + deviceCode + "/properties";
        
        try (HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build())) {
            Map<String, String> headers = headers(new HashMap<>(), properties.getClientId(), properties.getSecureKey());
            request.headers(headers);
            log.debug("[controlSomeone] Headers: [{}], params: [{}]", JSON.toJSONString(headers), JSON.toJSONString(params));
            request.requestBody(JSON.toJSONString(params));
            
            Response response = request.post();
            // {"result":[{"formatValue":"http://192.168.1.245:8180/rtp/34020000001320000013_34020000001320000013.live.flv",
            // "propertyName":"hls视频流","createTime":1731463875971,"property":"hls_url","id":"KJMjSg2D2JaNzSFIVwolwGLleuJvMvXs",
            // "type":"string","deviceId":"34020000001320000013",
            // "value":"http://192.168.1.245:8180/rtp/34020000001320000013_34020000001320000013.live.flv","timestamp":1731463875963}],
            // "message":"success","status":200,"timestamp":1731480405900}
            PlatformResponseVO<List<Map<String, Object>>> responseVO = JSON.parseObject(response.asBytes(), PlatformResponseVO.class);
            if (200 == responseVO.getStatus()) {
                return responseVO.getResult();
            } else {
                log.error("[controlSomeone] 设备属性下发, 响应结果: [{}]", JSON.toJSONString(responseVO));
                throw exception(responseVO.getMessage());
            }
        } catch (Exception e) {
            log.error("[controlSomeone] 设备属性下发, 发生异常: [{}]", JSON.toJSONString(properties), e);
        }
        throw exception("设备属性下发!");
    }
    
    /**
     * 获取最新物模型属性
     *
     * @param deviceCode 设备编码
     * @return 物模型属性 [{"key":"val"}]
     */
    public List<Map<String, Object>> getProperties(@NotNull String deviceCode) {
        if (StringUtils.isBlank(deviceCode)) {
            throw exception("deviceCode不能为空");
        }
        String url = properties.getBaseUrl() + "/device/instance/" + deviceCode + "/properties/latest";
        
        try (HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build())) {
            Map<String, String> headers = headers(new HashMap<>(), properties.getClientId(), properties.getSecureKey());
            request.headers(headers);
            log.debug("[getProperties] Headers: [{}]", JSON.toJSONString(headers));
            
            Response response = request.get();
            // {"result":[{"formatValue":"http://192.168.1.245:8180/rtp/34020000001320000013_34020000001320000013.live.flv",
            // "propertyName":"hls视频流","createTime":1731463875971,"property":"hls_url","id":"KJMjSg2D2JaNzSFIVwolwGLleuJvMvXs",
            // "type":"string","deviceId":"34020000001320000013",
            // "value":"http://192.168.1.245:8180/rtp/34020000001320000013_34020000001320000013.live.flv","timestamp":1731463875963}],
            // "message":"success","status":200,"timestamp":1731480405900}
            PlatformResponseVO<List<Map<String, Object>>> responseVO = JSON.parseObject(response.asBytes(), PlatformResponseVO.class);
            if (200 == responseVO.getStatus()) {
                return responseVO.getResult();
            }
        } catch (Exception e) {
            log.error("[getProperties] 物模型属性获取失败, properties: [{}]", JSON.toJSONString(properties), e);
        }
        throw exception("物模型属性获取失败!");
    }
    
    @NotNull
    private Map<String, String> headers(Map<String, Object> map, String clientId, String secureKey) {
        return OpenApiUtils.createHeadersOfParams(map, clientId, secureKey);
    }
    
    @NotNull
    private Map<String, String> headers(String param, String clientId, String secureKey) {
        return OpenApiUtils.createHeadersOfJsonString(param, clientId, secureKey);
    }
    
    /**
     * 获取 token
     */
    public String getToken() {
        String url = properties.getBaseUrl() + "/token";
        
        try (HttpRequest request = new SimpleHttpRequest(url, HttpClientBuilder.create().build())) {
            String body = "{\"expires\": 7200}";
            Map<String, String> headers = headers(body, properties.getClientId(), properties.getSecureKey());
            request.headers(headers);
            request.requestBody(body);
            
            log.debug("[getToken] Headers: [{}]", JSON.toJSONString(headers));
            Response response = request.post();
            // {"result":"b88d2429e291a664f6eda9d428095ba4","message":"success","status":200,"timestamp":1731477862209}
            PlatformResponseVO<String> responseVO = JSON.parseObject(response.asBytes(), PlatformResponseVO.class);
            if (200 == responseVO.getStatus()) {
                return responseVO.getResult();
            }
        } catch (Exception e) {
            log.error("[getToken] token获取失败, properties: [{}]", JSON.toJSONString(properties), e);
        }
        throw exception("token获取失败!");
    }
    
    @Data
    public static class PlatformResponseVO<T> implements Serializable {
        @Serial
        private static final long serialVersionUID = -8904608859876307129L;
        /**
         * 数据
         */
        private T result;
        /**
         * 提示信息
         */
        private String message;
        /**
         * 状态码，200成功
         */
        private Integer status;
        /**
         * 时间戳
         */
        private Long timestamp;
    }
}

package com.sn.platform.module.system.util.flyrise;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import com.sn.platform.module.system.config.CloudProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpHeaders;
import org.apache.http.entity.ContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.endpoint.event.RefreshEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.Ordered;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.common.util.OAuth2Utils;
import org.springframework.stereotype.Component;
/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/10/8
 */

/**
 * 云企库http请求工具
 *
 * @author Zero.lu
 * @date 2021/11/03
 */
@Component
@Slf4j
public class FlayRiseHttpUtils implements ApplicationListener<RefreshEvent>, Ordered {

    /**
     * 云企库连接属性
     */
    private static CloudProperties cloudProperties;
    /**
     * 云企库连接属性（避免afterPropertiesSet设置时机不对）
     */
    @Autowired
    private CloudProperties autowiredCloudProperties;
    /**
     * 登录信息
     */
    private static final Map<String, Object> AUTH_MAP = new HashMap<>(3);
    /**
     * clientId:clientSecret
     */
    private static String client;
    /**
     * token缓存
     */
    private static String token;
    /**
     * token过期时间
     */
    private static long expiresTime = System.currentTimeMillis();

    @PostConstruct
    @SuppressWarnings("static-access")
    public void init() {
        refreshProperties();
    }

    /**
     * 获取云企库 authorization
     *
     * @return authorization
     */
    public String getToken() {
        if (token != null && System.currentTimeMillis() < expiresTime) {
            return token;
        }
        try (final HttpResponse response = HttpRequest.post(cloudProperties.getUri())
                .header(HttpHeaders.CONTENT_TYPE, ContentType.APPLICATION_FORM_URLENCODED.toString())
                .header(HttpHeaders.AUTHORIZATION, client)
                .timeout(cloudProperties.getReadTimeout())
                .form(AUTH_MAP).execute()) {
            long currTime = System.currentTimeMillis();
            log.info("当前使用的URL：{}", cloudProperties.getUri());
            String body = response.body();
            log.info(" GetToken:{}", body);
            JSONObject obj = JSON.parseObject(body);
            String accessToken = obj.getString(OAuth2AccessToken.ACCESS_TOKEN);
            String tokenType = obj.getString(OAuth2AccessToken.TOKEN_TYPE);
            token = tokenType + CharSequenceUtil.SPACE + accessToken;
            expiresTime = currTime + obj.getInteger(OAuth2AccessToken.EXPIRES_IN);
            return token;
        } catch (Exception e) {
            throw new RuntimeException("获取飞企token失败");
        }
    }

    /**
     * 刷新nacos配置
     */
    @SuppressWarnings("static-access")
    private void refreshProperties() {
        cloudProperties = autowiredCloudProperties;
        client = "Basic " + Base64.encode(
                cloudProperties.getClientId() + ":" + cloudProperties.getClientSecret());
        AUTH_MAP.put(OAuth2Utils.GRANT_TYPE, cloudProperties.getGrantType());
        AUTH_MAP.put("client_id", cloudProperties.getClientId());
        AUTH_MAP.put("client_secret", cloudProperties.getClientSecret());
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }


    @Override
    public void onApplicationEvent(RefreshEvent event) {
        refreshProperties();
    }
}

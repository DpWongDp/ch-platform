package com.sn.platform.module.assets.service.jetlinks;

import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.openapi.HttpRequest;
import com.sn.platform.framework.common.openapi.Response;
import com.sn.platform.framework.common.openapi.SimpleHttpRequest;
import com.sn.platform.framework.common.util.openapi.OpenApiUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

/**
 * JetlinksApiServiceTest
 *
 * @author laona
 * @since 2024-11-07
 */
@Slf4j
// @SpringBootTest
public class JetlinksApiServiceTest {
    
    private static HttpClient httpClient = HttpClientBuilder.create().build();
    
    @SneakyThrows
    @Test
    void test_auth() {
        String clientId = "Fitcs8547tkX3Aab";
        String secureKey = "cttMRciAK3XfCyZsE3tjpde3nJGPhGKi";
        // WebClient webClient = WebClient.builder().baseUrl("http://192.168.1.227:8080").build();
        
        
        String url = "http://192.168.1.227:8800/token";
        
        HttpRequest request = new SimpleHttpRequest(url, httpClient);
        
        String body = "{\"expires\": 7200}";
        request.headers(OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        request.requestBody(body);
        
        System.out.println("Headers:===========>" + OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        
        Response response = request.post();
        System.out.println(JSON.parse(response.asBytes()));
        
    }
    
    
    @SneakyThrows
    @Test
    void test_authAndGetProperties() {
        String clientId = "Fitcs8547tkX3Aab";
        String secureKey = "cttMRciAK3XfCyZsE3tjpde3nJGPhGKi";
        // WebClient webClient = WebClient.builder().baseUrl("http://192.168.1.227:8080").build();
        
        
        String url = "http://192.168.1.227:8800/token";
        
        HttpRequest request = new SimpleHttpRequest(url, httpClient);
        
        String body = "{\"expires\": 7200}";
        request.headers(OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        request.requestBody(body);
        
        System.out.println("Headers:===========>" + OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        
        Response response = request.post();
        System.out.println(JSON.parse(response.asBytes()));
        
        //
        String url2 = "http://192.168.1.227:8800" + "/device/instance/" + "1f-electric-001" + "/properties/latest";
        
        HttpRequest request2 = new SimpleHttpRequest(url2, httpClient);
        request2.headers(OpenApiUtils.createHeadersOfParams(new HashMap<>(), clientId, secureKey));
        System.out.println(OpenApiUtils.createHeadersOfParams(new HashMap<>(), clientId, secureKey));
        Response response2 = request2.get();
        
        System.out.println(JSON.parse(response2.asBytes()));
        
    }
    
    
    
    @SneakyThrows
    @Test
    void test_authAndGetReportHistory() {
        String clientId = "Fitcs8547tkX3Aab";
        String secureKey = "cttMRciAK3XfCyZsE3tjpde3nJGPhGKi";
        // WebClient webClient = WebClient.builder().baseUrl("http://192.168.1.227:8080").build();
        
        
        String url = "http://192.168.1.227:8800/token";
        
        HttpRequest request = new SimpleHttpRequest(url, httpClient);
        
        String body = "{'expires': 7200}";
        request.headers(OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        request.requestBody(body);
        
        System.out.println("Headers:===========>" + OpenApiUtils.createHeadersOfJsonString(body, clientId, secureKey));
        
        Response response = request.post();
        System.out.println(JSON.parse(response.asBytes()));
        
        //
        String url2 = "http://192.168.1.227:8800" + "/device/instance/" + "1f-electric-001" + "/properties/latest";
        
        HttpRequest request2 = new SimpleHttpRequest(url2, httpClient);
        request2.headers(OpenApiUtils.createHeadersOfParams(new HashMap<>(), clientId, secureKey));
        System.out.println(OpenApiUtils.createHeadersOfParams(new HashMap<>(), clientId, secureKey));
        Response response2 = request2.get();
        
        System.out.println(JSON.parse(response2.asBytes()));
        
    }
}

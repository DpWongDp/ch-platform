package com.sn.platform.module.risk.iotapi;

import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * <h1>api调用测试类</h1>
 * @author laona
 * @since 2024-09-03
 */
@Slf4j
public class IotApiTest {
    
    private static final String base_url = "http://192.168.1.203:9010/api";
    private static final String deviceId = "000D24001E420";
    private static final String clientId = "26cyTDCaBaM4khZE";
    private static final String secureKey = "5i2RYmrTA8KK438NWHNE3ScFpREPM8Ds";
    // private static WebClient client = WebClient.create(base_url);
    
    @Test
    void test_postByScript() {
        String deviceId = "000D24001E420";
        String functionId = "func-call-test";
        String url = base_url + "/device/invoked/" + deviceId + "/function/" + functionId;
        
        Long timestamp = LocalDateTimeUtils.getTimestamp();
        
        WebClient webClient = WebClient.create(url);
        
        Map<String, String> params = new HashMap<>();
        params.put("control", "1");
        
        String sign = JSONUtil.toJsonStr(params) + "|" + timestamp + "|" + secureKey;
        String xSign = DigestUtil.md5Hex(sign);
        String timestampStr = String.valueOf(timestamp);
        Mono<String> postBody = webClient.post()
                .header("X-Client-Id", clientId)
                .header("X-Timestamp", timestampStr)
                .header("X-Sign", xSign)
                .bodyValue(params)
                .retrieve()
                .bodyToMono(String.class);
        log.info("post response: [{}]", postBody.block());
    }
    
    
    @Test
    void test_clientConfig() {
    
    }
    
}

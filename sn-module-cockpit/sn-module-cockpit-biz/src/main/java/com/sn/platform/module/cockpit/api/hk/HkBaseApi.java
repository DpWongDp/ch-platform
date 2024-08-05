package com.sn.platform.module.cockpit.api.hk;

import com.alibaba.fastjson.JSON;
import com.hikvision.artemis.sdk.ArtemisHttpUtil;
import com.hikvision.artemis.sdk.config.ArtemisConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author ZhangHH
 * @Date 2023/8/17
 */


@Component
public class HkBaseApi {


    @Value("${hk.artemisPath}")
    private String artemisPath ;

    @Value("${hk.agreement}")
    private String agreement ;

    @Value("${hk.appKey}")
    private String appKey ;

    @Value("${hk.appSecret}")
    private String appSecret ;

    @Value("${hk.hostIp}")
    private String host ;


    /**
     * 海康Api请求--post请求，参数为json格式
     * @param url url
     * @param obj 请求参数
     * @return
     */
    public String postJsonRequest(String url, Object obj) {

        // artemis网关服务器ip端口
        ArtemisConfig.host = host;
        // 秘钥appkey
        ArtemisConfig.appKey = appKey;
        // 秘钥appSecret
        ArtemisConfig.appSecret = appSecret;
        //设置接口的URI地址
        String requestUrl = artemisPath + url;
        Map<String, String> path = new HashMap<String, String>(2) {
            {
                put(agreement, requestUrl);
            }
        };
        //组装请求参数
        String body = JSON.toJSONString(obj);
        // post请求application/json类型参数
        String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, MediaType.APPLICATION_JSON_VALUE , null);
        return result;
    }

}


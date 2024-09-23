package com.sn.platform.module.risk.iotapi;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import java.security.MessageDigest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * @author wangzheng
 * @see
 * @since 1.0
 */
@Slf4j
public class HeaderUtils {
    
    public static Map<String, String> createHeadersOfParams(
            String xClientId, String secureKey, Map<String, Object> params) {
        // 时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        // 将参数按ASCII排序后拼接为k1=v1&k2=v2的格式
        String paramString = new TreeMap<>(params).entrySet()
                .stream()
                .map(e -> e.getKey().concat("=").concat(String.valueOf(e.getValue())))
                .collect(Collectors.joining("&"));
        
        log.info("params format: [{}]", paramString);
        
        // param+X-Timestamp+SecureKey通过MD5加密
        MessageDigest digest = DigestUtils.getMd5Digest();
        log.info("param+X-Timestamp+SecureKey : [{}]", paramString + xTimestamp + secureKey);
        digest.update(paramString.getBytes());
        digest.update(xTimestamp.getBytes());
        digest.update(secureKey.getBytes());
        
        Map<String, String> headers = new HashMap<>();
        headers.put("X-Sign", Hex.encodeHexString(digest.digest()));
        headers.put("X-Client-Id", xClientId);
        headers.put("X-Timestamp", xTimestamp);
        
        return headers;
    }
    
    public static Map<String, String> createHeadersOfParams(Map<String, Object> params) {
        //时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        //openApi客户端id
        String xClientId = "26cyTDCaBaM4khZE";
        //密钥
        String secureKey = "5i2RYmrTA8KK438NWHNE3ScFpREPM8Ds";
        //将参数按ASCII排序后拼接为k1=v1&k2=v2的格式
        String paramString = new TreeMap<>(params).entrySet()
                .stream()
                .map(e -> e.getKey().concat("=").concat(String.valueOf(e.getValue())))
                .collect(Collectors.joining("&"));

        System.out.println(paramString);

        //param+X-Timestamp+SecureKey通过MD5加密
        MessageDigest digest = DigestUtils.getMd5Digest();
        System.out.println(paramString + xTimestamp + secureKey);
        digest.update(paramString.getBytes());
        digest.update(xTimestamp.getBytes());
        digest.update(secureKey.getBytes());

        Map<String, String> headers = new HashMap<>();
        headers.put("X-Sign", Hex.encodeHexString(digest.digest()));
        headers.put("X-Client-Id", xClientId);
        headers.put("X-Timestamp", xTimestamp);

        return headers;
    }
    
    
    public static Map<String, String> createHeadersOfJsonString(String xClientId, String secureKey, String jsonString) {
        // 时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        
        // param+X-Timestamp+SecureKey通过MD5加密
        MessageDigest digest = DigestUtils.getMd5Digest();
        log.info("jsonString + xTimestamp + secureKey: [{}]", jsonString + xTimestamp + secureKey);
        digest.update(jsonString.getBytes());
        digest.update(xTimestamp.getBytes());
        digest.update(secureKey.getBytes());
        
        Map<String, String> headers = new HashMap<>();
        headers.put("X-Sign", Hex.encodeHexString(digest.digest()));
        headers.put("X-Client-Id", xClientId);
        headers.put("X-Timestamp", xTimestamp);
        
        log.info("Hex.encodeHexString(digest.digest()) + | + xClientId + | + xTimestamp: [{}]",
                Hex.encodeHexString(digest.digest()) + "|" + xClientId + "|" + xTimestamp);
        return headers;
    }
    
    public static Map<String, String> createHeadersOfJsonString(String jsonString) {
        //时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        //openApi客户端id
        String xClientId = "26cyTDCaBaM4khZE";
        //密钥
        String secureKey = "5i2RYmrTA8KK438NWHNE3ScFpREPM8Ds";


        //param+X-Timestamp+SecureKey通过MD5加密
        MessageDigest digest = DigestUtils.getMd5Digest();
        System.out.println(jsonString + xTimestamp + secureKey);
        digest.update(jsonString.getBytes());
        digest.update(xTimestamp.getBytes());
        digest.update(secureKey.getBytes());

        Map<String, String> headers = new HashMap<>();
        headers.put("X-Sign", Hex.encodeHexString(digest.digest()));
        headers.put("X-Client-Id", xClientId);
        headers.put("X-Timestamp", xTimestamp);

        System.out.println(Hex.encodeHexString(digest.digest()) +"|"+xClientId+"|"+ xTimestamp);
        return headers;
    }

    static Map<String, String> createToken() {


        Map<String, String> headers = new HashMap<>();
        headers.put("X-Access-Token", "4ce48a01d0e41192af13fe223db6df84");


        return headers;
    }
}

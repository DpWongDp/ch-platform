package com.sn.platform.framework.common.util.openapi;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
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
public class OpenApiUtils {
    
    public static Map<String,String> queryStringToMap(String queryString, String charset){
        try {
            Map<String,String> map = new HashMap<>();

            String[] decode = URLDecoder.decode(queryString,charset).split("&");
            for (String keyValue : decode) {
                String[] kv = keyValue.split("[=]",2);
                map.put(kv[0],kv.length>1?kv[1]:"");
            }
            return map;
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException(e);
        }
    }
    
    public static Map<String, String> createHeadersOfParams(Map<String, Object> params, String xClientId, String secureKey) {
        //时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        // //openApi客户端id
        // String xClientId = "26cyTDCaBaM4khZE";
        // //密钥
        // String secureKey = "5i2RYmrTA8KK438NWHNE3ScFpREPM8Ds";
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
    
    public static Map<String, String> createHeadersOfJsonString(String jsonString, String xClientId, String secureKey) {
        //时间戳
        String xTimestamp = String.valueOf(new Date().getTime());
        // //openApi客户端id
        // String xClientId = "26cyTDCaBaM4khZE";
        // //密钥
        // String secureKey = "5i2RYmrTA8KK438NWHNE3ScFpREPM8Ds";
        
        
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
}

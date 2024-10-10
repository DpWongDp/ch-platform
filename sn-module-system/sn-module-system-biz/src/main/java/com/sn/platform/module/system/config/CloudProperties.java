package com.sn.platform.module.system.config;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/10/8
 */
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 云企库属性
 *
 * @author zero.lu
 * @date 2021/10/18
 */
@ConfigurationProperties("pai.cloud-ent-db")
@Component("cloudProperties")
public class CloudProperties {
    /**
     * 全局启用开关
     */
    private boolean enable = false;
    private String uri = "http://link.flyrise.cn/auth-api/oauth/token";
    private String grantType = "client_credentials";
    private String username;
    private String password;
    private String dbUri = "http://link.flyrise.cn/cloud-enterprisedb-api/v2";
    private int readTimeout = 10000;
    private String clientId = "kxcinterface";
    private String clientSecret = "kxc123456";
    private static final String ENC = "ENC(";

//    @Resource(name = "jasyptStringEncryptor")
//    private StringEncryptor encryptor;

    /**使用的业务平台*/
    private String businessPlatform ;
    /**
     * 使用的业务平台，需要的头信息
     * **/
    private List<String>  businessPlatformHeaders = new ArrayList<>() ;
    /**uri对应数据，用逗号分隔 uri-relation-list
     * 示例： /analysis/getEntByRegLocation,/hw_dataservice/dataservice/api/feiqi-cloud/enterinfo
     * 说明：第一个值是代码中写死的，第二个是第三方代理云企库的uri*/
    private List<String> uriRelationList = new ArrayList<>();

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public String getGrantType() {
        return grantType;
    }

    public void setGrantType(String grantType) {
        this.grantType = grantType;
    }

    public String getUsername() {
        return username;
    }

//    public void setUsername(String username) {
//        this.username = decrypt(username);
//    }

    public String getPassword() {
        return password;
    }

//    public void setPassword(String password) {
//        this.password = decrypt(password);
//    }

    public String getDbUri() {
        return dbUri;
    }

    public void setDbUri(String dbUri) {
        this.dbUri = dbUri;
    }

    public int getReadTimeout() {
        return readTimeout;
    }

    public void setReadTimeout(int readTimeout) {
        this.readTimeout = readTimeout;
    }

    public String getClientId() {
        return clientId;
    }

//    public void setClientId(String clientId) {
//        this.clientId = decrypt(clientId);
//    }

    public String getClientSecret() {
        return clientSecret;
    }

//    public void setClientSecret(String clientSecret) {
//        this.clientSecret = decrypt(clientSecret);
//    }

    /**
     * 解密Spring表达式
     *
     * @return 解密内容
     */
//    private String decrypt(String str) {
//        if (CharSequenceUtil.isBlank(str)) {
//            return CharSequenceUtil.EMPTY;
//        }
//        if (str.startsWith(ENC)) {
//            str = str.substring(4, str.length() - 1);
//            str = encryptor.decrypt(str);
//        }
//        return str;
//    }

    public String getBusinessPlatform() {
        return businessPlatform;
    }

    public void setBusinessPlatform(String businessPlatform) {
        this.businessPlatform = businessPlatform;
    }

    public List<String> getUriRelationList() {
        return uriRelationList;
    }

    public void setUriRelationList(List<String> uriRelationList) {
        this.uriRelationList = uriRelationList;
    }

    public List<String> getBusinessPlatformHeaders() {
        return businessPlatformHeaders;
    }

    public void setBusinessPlatformHeaders(List<String> businessPlatformHeaders) {
        this.businessPlatformHeaders = businessPlatformHeaders;
    }
}

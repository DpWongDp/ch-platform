package com.sn.platform.module.system.util.flyrise;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.system.config.FlyRiseProperties;
import com.sn.platform.module.system.controller.admin.auth.flyrise.vo.FlyRiseDataRespVO;
import com.sn.platform.module.system.controller.admin.auth.flyrise.vo.FlyRiseRespVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 飞企接口工具类
 * @author LLD
 * @date 2024/9/23
 **/
@Slf4j
@Component
public class FlyRiseUtils {

    @Resource
    private FlyRiseProperties flyRiseProperties;

    /**
     * 通过 飞企Token 登录
     * @param token 飞企 token信息
     * @return 用户信息
     */
    public FlyRiseDataRespVO getUserInfoByFlyRise(String token) throws RuntimeException{
        // 获取 token
        String currentUserUrl = flyRiseProperties.getBaseUrl() + flyRiseProperties.getGetUserInfo();
        HttpResponse response = HttpRequest.post(currentUserUrl)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer ".concat(token))
                .execute();
        String body = response.body();
        if(HttpStatus.HTTP_OK != response.getStatus()) {
            throw new RuntimeException("获取飞企用户信息失败:[" + body + "]");
        }
        FlyRiseRespVO respVO = JSONUtil.toBean(body, FlyRiseRespVO.class);
        if(!respVO.getSuccess()){
            throw new RuntimeException("获取飞企用户信息失败:[" + respVO.getMsg() + "]");
        }
        return respVO.getData();
    }
}

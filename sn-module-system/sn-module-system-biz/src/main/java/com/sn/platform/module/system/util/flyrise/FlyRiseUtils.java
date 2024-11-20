package com.sn.platform.module.system.util.flyrise;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.system.config.FlyRiseAuthProperties;
import com.sn.platform.module.system.config.FlyRiseFrameWorkProperties;
import com.sn.platform.module.system.controller.admin.auth.flyrise.vo.FlyRiseDataRespVO;
import com.sn.platform.module.system.controller.admin.auth.flyrise.vo.FlyRiseRespVO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.job.vo.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 飞企接口工具类
 * @author LLD
 * @date 2024/9/23
 **/
@Slf4j
@Component
public class FlyRiseUtils {

    @Resource
    private FlyRiseAuthProperties flyRiseAuthProperties;

    @Resource
    private FlyRiseFrameWorkProperties flyRiseFrameWorkProperties;

    @Resource
    private FlyRiseFrameWorkProperties.Url frameworkUrlProperties;

    @Resource
    private FlayRiseHttpUtils flayRiseHttpUtils;

    private static final String PREFIX_AUTH = "Bearer ";

    private static final String TOKEN_NAME = "Authorization";

    /**
     * 通过 飞企Token 登录
     * @param token 飞企 token信息
     * @return 用户信息
     */
    public FlyRiseDataRespVO getCurrentUserInfoByFlyRise(String token) throws RuntimeException{
        // 获取 token
        String currentUserUrl = flyRiseAuthProperties.getBaseUrl() + flyRiseAuthProperties.getGetUserInfo();
        HttpResponse response = HttpRequest.post(currentUserUrl)
                .header("Content-Type", "application/json")
                .header(TOKEN_NAME, PREFIX_AUTH.concat(token))
                .execute();
        String body = response.body();
        if(HttpStatus.HTTP_OK != response.getStatus()) {
            throw new RuntimeException("获取飞企当前用户信息失败:[" + body + "]");
        }
        FlyRiseRespVO respVO = JSONUtil.toBean(body, FlyRiseRespVO.class);
        if(!respVO.getSuccess()){
            throw new RuntimeException("获取飞企当前用户信息失败:[" + respVO.getMsg() + "]");
        }
        return respVO.getData();
    }

    /**
     * 获取飞企集团详细信息
     * 目的是拿到飞企侧集团的id，便于后续查询其他租户信息
     * @return 集团详细信息
     */
    public GroupInfoRespVO getGroupInfoByFlyRise() {
        String groupUrl = frameworkUrlProperties.getBaseUrl()
                + StrUtil.format(
                    frameworkUrlProperties.getGroupUrl(),
                    Map.of("code", flyRiseFrameWorkProperties.getCode())
                );
        String token = getTokenByFlyRise();
        if (StrUtil.isEmpty(token)){
            log.error("【同步组织架构-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(groupUrl)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【同步组织架构-获取飞企集团详细信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        GroupInfoRespVO groupInfoRespVO = JSONUtil.toBean(response, GroupInfoRespVO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),groupInfoRespVO.getCode()) ||
                !groupInfoRespVO.getSuccess() ){
            log.error("【同步组织架构-获取飞企集团详细信息】-请求接口调用失败:[{}],返回结果:[{}]",groupUrl, response);
            return null;
        }
        return groupInfoRespVO;
    }

    /**
     * 通过飞企端集团id获取集团下的组织架构(包括：集团、运营公司及园区)
     * @param groupId 飞企端集团id
     * @return 树形结构的集团架构信息
     */
    public FrameworkInfoRespVO getTenantInfoByFlyRise(String groupId){
        String tenantUrl = frameworkUrlProperties.getBaseUrl()
                + StrUtil.format(frameworkUrlProperties.getTenantUrl(),Map.of("entId",groupId));
        String token = getTokenByFlyRise();
        if (StrUtil.isEmpty(token)){
            log.error("【同步组织架构-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(tenantUrl)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【同步组织架构-获取飞企集团下的组织架构信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        FrameworkInfoRespVO frameworkInfoRespVO = JSONUtil.toBean(response, FrameworkInfoRespVO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),frameworkInfoRespVO.getCode()) ||
                !frameworkInfoRespVO.getSuccess() ){
            log.error("【同步组织架构-获取飞企集团下的组织架构信息】-请求接口调用失败:[{}],返回结果:[{}]",tenantUrl, response);
            return null;
        }
        return frameworkInfoRespVO;
    }

    /**
     * 通过企业id获取部门详细信息
     * 这里的企业id是租户表中的第三方id(third_id)
     * @param entId 企业id
     * @return 树形结构部门信息
     */
    public DeptInfoRespVO getDeptInfoByFlyRise(String entId){
        String url = frameworkUrlProperties.getBaseUrl()
                + StrUtil.format(frameworkUrlProperties.getDeptUrl(), MapUtil.of("entId", entId));
        String token = getTokenByFlyRise();
        if (StrUtil.isEmpty(token)){
            log.error("【同步组织架构-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【同步组织架构-获取部门信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        DeptInfoRespVO deptInfoRespVO = JSONUtil.toBean(response, DeptInfoRespVO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),deptInfoRespVO.getCode()) ||
                !deptInfoRespVO.getSuccess() ){
            log.error("【同步组织架构-获取部门信息】-请求接口调用失败:[{}],返回结果:[{}]",url, response);
            return null;
        }
        return deptInfoRespVO;
    }

    /**
     * 通过租户id获取角色详细信息
     * 这里的租户id就是租户表中的第三方id(third_id)
     * @param tenantId 租户id
     * @param page 页数
     * @param size 每页条数
     * @return 角色详细信息
     */
    public RoleInfoRespVO getRoleInfoByFlyRise(String tenantId, int page, int size){
        Map<String,Object> map = new HashMap<>();
        map.put("tenantId",tenantId);
        map.put("page",page);
        map.put("size",size);
        String url = frameworkUrlProperties.getBaseUrl()
                + StrUtil.format(frameworkUrlProperties.getRoleUrl(),map);
        String token = getTokenByFlyRise();
        if (StrUtil.isEmpty(token)){
            log.error("【同步组织架构-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【同步组织架构-获取角色信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        RoleInfoRespVO roleInfoRespVO = JSONUtil.toBean(response, RoleInfoRespVO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),roleInfoRespVO.getCode()) ||
                !roleInfoRespVO.getSuccess() ){
            log.error("【同步组织架构-获取角色信息】-请求接口调用失败:[{}],返回结果:[{}]",url, response);
            return null;
        }
        return roleInfoRespVO;
    }

    /**
     * 通过租户id获取用户详细信息
     * 这里的租户id就是租户表中的第三方id(third_id)
     * @param tenant 租户对象
     * @param page 页数
     * @param size 每页条数
     * @return 用户详细信息
     */
    public UserInfoRespInfoVO getUserInfoByFlyRise(TenantDO tenant, int page, int size){
        HashMap<String, Object> map = new HashMap<>();
        map.put("id",tenant.getThirdId());
        map.put("type",tenant.getType());
        map.put("page",page);
        map.put("size",size);
        String url = frameworkUrlProperties.getBaseUrl()
                + StrUtil.format(frameworkUrlProperties.getUserUrl(), map);
        String token = getTokenByFlyRise();
        if (StrUtil.isEmpty(token)){
            log.error("【同步组织架构-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【同步组织架构-获取用户信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        UserInfoRespInfoVO userInfoRespInfoVO = JSONUtil.toBean(response, UserInfoRespInfoVO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),userInfoRespInfoVO.getCode()) ||
                !userInfoRespInfoVO.getSuccess() ){
            log.error("【同步组织架构-获取用户信息】-请求接口调用失败:[{}],返回结果:[{}]",url, response);
            return null;
        }
        return userInfoRespInfoVO;
    }


    /**
     * 获取飞企端token，用于同步组织架构信息
     * @return 飞企token
     */
    private String getTokenByFlyRise(){
        return flayRiseHttpUtils.getToken();
    }

}

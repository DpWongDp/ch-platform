package com.sn.platform.module.cockpit.util;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.cockpit.config.FlyRiseProperties;
import com.sn.platform.module.cockpit.util.bo.LeaseAndSaleContractRespBO;
import com.sn.platform.module.cockpit.util.bo.ParkCountAndAreaRespBO;
import com.sn.platform.module.cockpit.util.bo.RentedAreaRateRespBO;
import com.sn.platform.module.cockpit.util.bo.SigningContractRespBO;
import com.sn.platform.module.system.api.flyrise.FlyRiseApi;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 调用飞企接口工具类
 * @date 2024/11/21
 */
@Slf4j
@Component
public class FlyRiseCockpitUtils {

    @Resource
    private FlyRiseApi flyRiseApi;

    @Resource
    private FlyRiseProperties flyRiseProperties;

    private static final String TOKEN_NAME = "Authorization";

    /**
     * 获取集团园区数量和面积信息
     * @return 信息
     */
    public ParkCountAndAreaRespBO getParkCountAndArea(){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getParkCountAndAreaUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取集团园区数量和面积信息】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取集团园区数量和面积信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ParkCountAndAreaRespBO bo = JSONUtil.toBean(response, ParkCountAndAreaRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取集团园区数量和面积信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取各业态出租信息(已出租面积、未出租面积、总面积)
     * @return 信息
     */
    public RentedAreaRateRespBO getRentedAreaRate(){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getRentedAreaRateUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取各业态出租信息】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取各业态出租信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        RentedAreaRateRespBO bo = JSONUtil.toBean(response, RentedAreaRateRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取各业态出租信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取签约指标信息(已签约数、计划签约数)
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    public SigningContractRespBO getSigningContract(String startTime, String endTime){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getSigningContractCountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取签约指标信息】-获取飞企端token失败！】");
            return null;
        }
        Map<String,String> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        String json = JSONUtil.toJsonStr(params);
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .body(json)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取签约指标信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        SigningContractRespBO bo = JSONUtil.toBean(response, SigningContractRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取签约指标信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取租赁合同指标(已完成数、计划完成数)
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    public LeaseAndSaleContractRespBO getLeaseContract(String startTime, String endTime){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getLeaseContractAmountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取租赁合同指标】-获取飞企端token失败！】");
            return null;
        }
        Map<String,String> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        String json = JSONUtil.toJsonStr(params);
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .body(json)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取租赁合同指标】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        LeaseAndSaleContractRespBO bo = JSONUtil.toBean(response, LeaseAndSaleContractRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取租赁合同指标】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取销售合同指标(已完成数、计划完成数)
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    public LeaseAndSaleContractRespBO getSaleContract(String startTime,String endTime){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getSaleContractAmountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取销售合同指标】-获取飞企端token失败！】");
            return null;
        }
        Map<String,String> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        String json = JSONUtil.toJsonStr(params);
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .body(json)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取销售合同指标】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        LeaseAndSaleContractRespBO bo = JSONUtil.toBean(response, LeaseAndSaleContractRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取销售合同指标】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }


    private String getFlyRiseToken(){
        return flyRiseApi.getToken().getCheckedData();
    }
}

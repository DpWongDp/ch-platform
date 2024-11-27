package com.sn.platform.module.cockpit.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.cockpit.config.FlyRiseProperties;
import com.sn.platform.module.cockpit.util.bo.*;
import com.sn.platform.module.system.api.flyrise.FlyRiseApi;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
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
     * 获取在园企业数信息
     * @return 信息
     */
    public ParkEnterpriseRespBO getParkEnterprise(){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getParkEnterpriseUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取在园企业数信息】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取在园企业数信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ParkEnterpriseRespBO bo = JSONUtil.toBean(response, ParkEnterpriseRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取在园企业数信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取签约指标信息(已签约数、计划签约数)
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public SigningContractRespBO getSigningContract(String startTime, String endTime,String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getSigningContractCountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取签约指标信息】-获取飞企端token失败！】");
            return null;
        }
        Map<Object,Object> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        if (StrUtil.isNotBlank(tenantId)){
            params.put("parkId",CollUtil.newArrayList(tenantId));
        }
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
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public LeaseOrSaleContractRespBO getLeaseContract(String startTime, String endTime, String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getLeaseContractAmountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取租赁合同指标】-获取飞企端token失败！】");
            return null;
        }
        Map<Object,Object> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        if (StrUtil.isNotBlank(tenantId)){
            params.put("parkId",CollUtil.newArrayList(tenantId));
        }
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
        LeaseOrSaleContractRespBO bo = JSONUtil.toBean(response, LeaseOrSaleContractRespBO.class);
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
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public LeaseOrSaleContractRespBO getSaleContract(String startTime, String endTime, String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getSaleContractAmountUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取销售合同指标】-获取飞企端token失败！】");
            return null;
        }
        Map<Object,Object> params = new HashMap<>();
        params.put("startDate",startTime);
        params.put("endDate",endTime);
        if (StrUtil.isNotBlank(tenantId)){
            params.put("parkId",CollUtil.newArrayList(tenantId));
        }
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
        LeaseOrSaleContractRespBO bo = JSONUtil.toBean(response, LeaseOrSaleContractRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取销售合同指标】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取租赁指标(合同数信息、面积信息)
     * @return 信息
     */
    public PropertyInformationRespBO getPropertyInformation(String dateTime,String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getPropertyInformationUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取租赁指标】-获取飞企端token失败！】");
            return null;
        }
        Map<Object,Object> params = new HashMap<>(8);
        params.put("year",dateTime);
        params.put("park_id_list", CollUtil.newArrayList(tenantId));
        String bodyJson = JSONUtil.toJsonStr(params);
        String response = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token)
                .body(bodyJson)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取租赁指标】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        PropertyInformationRespBO bo = JSONUtil.toBean(response, PropertyInformationRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取租赁指标】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取工程项目完成情况(工程项目总数、已完成数、未完成数)
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public ProjectCompleteRespBO getProjectComplete(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getProjectCompleteUrl();
        String param = "?parkId=" + tenantId + "&gridId=0";
        url = url + param;
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取工程项目完成情况】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取工程项目完成情况】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ProjectCompleteRespBO bo = JSONUtil.toBean(response, ProjectCompleteRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取工程项目完成情况】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取工程项目逾期情况(工程项目总数、已逾期数、未逾期数)
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public ProjectOverdueRespBO getProjectOverdue(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getProjectOverdueUrl();
        String param = "?parkId=" + tenantId + "&gridId=0";
        url = url + param;
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取工程项目逾期情况】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取工程项目逾期情况】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ProjectOverdueRespBO bo = JSONUtil.toBean(response, ProjectOverdueRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取工程项目逾期情况】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取工程项目投资情况(计划投资总额、已完成数、未完成数)
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public ProjectInvestmentRespBO getProjectInvestment(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getProjectOverdueUrl();
        String param = "?parkId=" + tenantId + "&gridId=0";
        url = url + param;
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取工程项目投资情况】-获取飞企端token失败！】");
            return null;
        }
        String response = HttpUtil.createGet(url)
                .header(TOKEN_NAME, token)
                .execute()
                .body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取工程项目投资情况】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ProjectInvestmentRespBO bo = JSONUtil.toBean(response, ProjectInvestmentRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取工程项目投资情况】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取土地空间(土地类型、地块数、面积数)
     * @param tenantId 第三方id
     * @return 信息
     */
    public LandSpaceRespBO getLandSpace(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getLandUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取土地空间】-获取飞企端token失败！】");
            return null;
        }
        HttpRequest header = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token);
        if (StrUtil.isNotBlank(tenantId)){
            Map<String,String> params = new HashMap<>(2);
            params.put("parkId",tenantId);
            String jsonStr = JSONUtil.toJsonStr(params);
            header.body(jsonStr);
        }
        String response = header.execute().body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取土地空间】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        LandSpaceRespBO bo = JSONUtil.toBean(response, LandSpaceRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取土地空间】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取运营分析信息(本月应收、本月实收、累计应收、累计实收)
     * @param tenantIdList 园区第三方id集合
     * @return 信息
     */
    public OperationalAnalysisRespBO getOperationalAnalysis(List<String> tenantIdList){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getOperationalAnalysisUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取运营分析信息】-获取飞企端token失败！】");
            return null;
        }
        HttpRequest header = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token);
        if (CollUtil.isNotEmpty(tenantIdList)){
            Map<Object,Object> params = new HashMap<>(2);
            params.put("park_id_list",tenantIdList);
            String jsonStr = JSONUtil.toJsonStr(params);
            header.body(jsonStr);
        }
        String response = header.execute().body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取运营分析信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        OperationalAnalysisRespBO bo = JSONUtil.toBean(response, OperationalAnalysisRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取运营分析信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取转化漏斗信息(潜在客户、意向客户、协议数量、签约数量及其对应转化率)
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public ConversionFunnelRespBO getConversionFunnel(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getConversionFunnelUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取转化漏斗信息】-获取飞企端token失败！】");
            return null;
        }
        HttpRequest header = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token);
        if (StrUtil.isNotEmpty(tenantId)){
            Map<Object,Object> params = new HashMap<>(2);
            params.put("parkId",tenantId);
            String jsonStr = JSONUtil.toJsonStr(params);
            header.body(jsonStr);
        }
        String response = header.execute().body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取转化漏斗信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        ConversionFunnelRespBO bo = JSONUtil.toBean(response, ConversionFunnelRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取转化漏斗信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取房源流转信息(本年流转率、上年流转率、本年平均计租率、本年出租率、空置面积、本年计租均价)
     * @param year 查询年份
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public TurnoverRateRespBO getTurnoverRate(int year, String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getTurnoverRateUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取房源流转信息】-获取飞企端token失败！】");
            return null;
        }
        HttpRequest header = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token);
        if (StrUtil.isNotEmpty(tenantId)){
            Map<Object,Object> params = new HashMap<>(8);
            params.put("year",year);
            params.put("park_id_list",tenantId);
            String jsonStr = JSONUtil.toJsonStr(params);
            header.body(jsonStr);
        }
        String response = header.execute().body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取房源流转信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        TurnoverRateRespBO bo = JSONUtil.toBean(response, TurnoverRateRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取转化漏斗信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }

    /**
     * 获取管理费信息(应收、实收)
     * @param tenantId 园区第三方id
     * @return 信息
     */
    public OperationalAnalysisRespBO getManagerRate(String tenantId){
        String url = flyRiseProperties.getBaseUrl() + flyRiseProperties.getManagerDetailUrl();
        String token = getFlyRiseToken();
        if (StrUtil.isEmpty(token)){
            log.error("【获取运营分析信息】-获取飞企端token失败！】");
            return null;
        }
        HttpRequest header = HttpUtil.createPost(url)
                .header(TOKEN_NAME, token);
        if (StrUtil.isNotEmpty(tenantId)){
            Map<Object,Object> params = new HashMap<>(2);
            params.put("park_id_list",tenantId);
            String jsonStr = JSONUtil.toJsonStr(params);
            header.body(jsonStr);
        }
        String response = header.execute().body();
        if (!JSONUtil.isTypeJSONObject(response)){
            log.error("【获取运营分析信息】-返回结果不是json格式，源数据:[{}]",response);
            return null;
        }
        OperationalAnalysisRespBO bo = JSONUtil.toBean(response, OperationalAnalysisRespBO.class);
        if (!StrUtil.equals(String.valueOf(HttpStatus.HTTP_OK),bo.getCode())){
            log.error("【获取运营分析信息】-请求接口调用失败:[{}],返回结果:[{}]",url,response);
            return null;
        }
        return bo;
    }


    private String getFlyRiseToken(){
        return flyRiseApi.getToken().getCheckedData();
    }
}

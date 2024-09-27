package com.sn.platform.module.security.service.gtpspatrolling.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingPlanPageReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingRouteReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.*;
import com.sn.platform.module.security.dal.mysql.gtpspatrolling.GtpsPatrollingPlanMapper;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingPlanService;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingResultService;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingRouteService;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class GtpsPatrollingPlanServiceImpl implements GtpsPatrollingPlanService {

    @Resource
    private GtpsPatrollingPlanMapper gtpsPatrollingPlanMapper;

    @Resource
    private GtpsPatrollingResultService gtpsPatrollingResultService;

    @Resource
    private GtpsPatrollingRouteService gtpsPatrollingRouteService;

    @Value("${gpts.host}")
    private String host;

    @Autowired
    RestTemplate restTemplate;


    @Override
    public PageResult<GtpsPatrollingPlanDO> findListByPage(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan) {
        return gtpsPatrollingPlanMapper.selectPage(gtpsPatrollingPlan);
    }

    @Override
    public List<GtpsPatrollingPlanDO> findList(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan) {
        return gtpsPatrollingPlanMapper.selectPage(gtpsPatrollingPlan).getList();
    }

    @Override
    public GtpsPatrollingRouteDO getById(String id) {
        return null;
    }

    @Override
    public void insert(GtpsPatrollingPlanDO gtpsPatrollingPlan) {
        List<GtpsPatrollingPersonDO> gtpsPatrollingPersonList = gtpsPatrollingPlan.getPersonInfoList();
        for (GtpsPatrollingPersonDO gtpsPatrollingPerson : gtpsPatrollingPersonList) {
            this.insertPerson(gtpsPatrollingPerson, gtpsPatrollingPlan.getPlanId());
        }
        List<GtpsPatrollingPlanTimeDO> gtpsPatrollingPlanTimeList = gtpsPatrollingPlan.getPatrolTimeList();
        for (GtpsPatrollingPlanTimeDO gtpsPatrollingPlanTime : gtpsPatrollingPlanTimeList) {
            this.insertPlanTime(gtpsPatrollingPlanTime, gtpsPatrollingPlan.getPlanId());
        }
        gtpsPatrollingPlanMapper.insert(gtpsPatrollingPlan);
    }

    @Override
    public void update(GtpsPatrollingPlanDO gtpsPatrollingPlan) {
        gtpsPatrollingPlanMapper.updateById(gtpsPatrollingPlan);
    }

    @Override
    public void delete(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            String[] idArray = ids.split(",");
            List<String> list = Lists.newArrayList();
            list.addAll(Arrays.asList(idArray));
            gtpsPatrollingPlanMapper.deleteByIds(list);
        }
    }

    @Override
    public void insertPlanTime(GtpsPatrollingPlanTimeDO gtpsPatrollingPlanTime, String planId) {
        gtpsPatrollingPlanMapper.insertPlanTime(gtpsPatrollingPlanTime, planId);
    }

    @Override
    public void insertPerson(GtpsPatrollingPersonDO gtpsPatrollingPerson, String planId) {
        gtpsPatrollingPlanMapper.insertPerson(gtpsPatrollingPerson, planId);
    }

    @Override
    public void saveResult() {
        try {
            int total = 0;
            int pageSize = 100;
            int pageNo = 0;
            LocalDateTime now = LocalDateTime.now();
            List<GtpsPatrollingResultDO> list = new ArrayList<>();
            do {
                pageNo++;
                Map<String, Object> map = new HashMap<>();
                map.put("pageNo", pageNo);
                map.put("pageSize", pageSize);
                map.put("beginTime", now.toString());
                map.put("endTime", now.minusDays(90).toString());
                String body = HttpRequest.post(host + "/gtps/api/v1/patrolHistory/records")
                        .header("token", "")
                        .body(JSONUtil.toJsonStr(map))
                        .execute()
                        .body();
                JSONObject jsonObject = JSONUtil.parseObj(body);
                if ("0".equals(jsonObject.get("code"))) {
                    JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONArray("rows");
                    total = jsonObject.getJSONObject("data").getInt("total");
                    list.addAll(jsonArray.toList(GtpsPatrollingResultDO.class));
                    System.out.println(list);
                }
            } while (total > pageSize);

            List<GtpsPatrollingResultDO> results = gtpsPatrollingResultService.findList(new GtpsPatrollingResultDO());
            //数据同步
            for (GtpsPatrollingResultDO gtpsPatrollingResult : list) {
                if (CollectionUtil.isEmpty(results)) {
                    gtpsPatrollingResultService.insert(gtpsPatrollingResult);
                } else {
                    long count = results.stream().filter(e -> e.getScheduleId().equals(gtpsPatrollingResult.getScheduleId())).count();
                    if (count == 0) {
                        gtpsPatrollingResultService.insert(gtpsPatrollingResult);
                    }
                }
            }
            savePlan();
            saveRoute();
        } catch (RestClientException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void savePlan() {
        try {
            int total = 0;
            int pageSize = 100;
            int pageNo = 0;
            LocalDateTime now = LocalDateTime.now();
            List<GtpsPatrollingPlanDO> list = new ArrayList<>();
            do {
                pageNo++;
                Map<String, Object> map = new HashMap<>();
                map.put("pageNo", pageNo);
                map.put("pageSize", pageSize);
                String body = HttpRequest.post(host + "/gtps/api/v1/plan/records")
                        .header("token", "")
                        .body(JSONUtil.toJsonStr(map))
                        .execute()
                        .body();
                JSONObject jsonObject = JSONUtil.parseObj(body);
                if ("0".equals(jsonObject.get("code"))) {
                    JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONArray("rows");
                    total = jsonObject.getJSONObject("data").getInt("total");
                    list.addAll(jsonArray.toList(GtpsPatrollingPlanDO.class));
                    System.out.println(list);
                }
            } while (total > pageSize);

            List<GtpsPatrollingPlanDO> plans = findList(new GtpsPatrollingPlanPageReqVO());

            //数据同步
            for (GtpsPatrollingPlanDO gtpsPatrollingPlan : list) {
                if (CollectionUtil.isEmpty(plans)) {
                    insert(gtpsPatrollingPlan);
                } else {
                    long count = plans.stream().filter(e -> e.getPlanId().equals(gtpsPatrollingPlan.getPlanId())).count();
                    if (count == 0) {
                        insert(gtpsPatrollingPlan);
                    }
                }
            }
        } catch (RestClientException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void saveRoute() {
        try {
            int total = 0;
            int pageSize = 100;
            int pageNo = 0;
            LocalDateTime now = LocalDateTime.now();
            List<GtpsPatrollingRouteDO> list = new ArrayList<>();
            do {
                pageNo++;
                Map<String, Object> map = new HashMap<>();
                map.put("pageNo", pageNo);
                map.put("pageSize", pageSize);
                String body = HttpRequest.post(host + "/gtps/api/v1/route/records")
                        .header("token", "")
                        .body(JSONUtil.toJsonStr(map))
                        .execute()
                        .body();
                JSONObject jsonObject = JSONUtil.parseObj(body);
                if ("0".equals(jsonObject.get("code"))) {
                    JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONArray("rows");
                    total = jsonObject.getJSONObject("data").getInt("total");
                    list.addAll(jsonArray.toList(GtpsPatrollingRouteDO.class));
                    System.out.println(list);
                }
            } while (total > pageSize);

            List<GtpsPatrollingRouteDO> routes = gtpsPatrollingRouteService.findList(new GtpsPatrollingRouteReqVO());

            //数据同步
            for (GtpsPatrollingRouteDO gtpsPatrollingRoute : list) {
                if (CollectionUtil.isEmpty(routes)) {
                    gtpsPatrollingRouteService.insertPatrollingRoute(gtpsPatrollingRoute);
                } else {
                    long count = routes.stream().filter(e -> e.getRouteId().equals(gtpsPatrollingRoute.getRouteId())).count();
                    if (count == 0) {
                        gtpsPatrollingRouteService.insertPatrollingRoute(gtpsPatrollingRoute);
                    }
                }
            }
        } catch (RestClientException e) {
            e.printStackTrace();
        }

    }
}

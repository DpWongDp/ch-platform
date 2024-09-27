package com.sn.platform.module.security.service.gtpspatrolling.impl;

import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingPlanPageReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPersonDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanTimeDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;
import com.sn.platform.module.security.dal.mysql.gtpspatrolling.GtpsPatrollingPlanMapper;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingPlanService;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class GtpsPatrollingPlanServiceImpl implements GtpsPatrollingPlanService {

    @Resource
    private GtpsPatrollingPlanMapper gtpsPatrollingPlanMapper;
    @Override
    public PageResult<GtpsPatrollingPlanDO> findListByPage(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan) {
        return  gtpsPatrollingPlanMapper.selectPage(gtpsPatrollingPlan);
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
            this.insertPerson(gtpsPatrollingPerson,gtpsPatrollingPlan.getPlanId());
        }
        List<GtpsPatrollingPlanTimeDO> gtpsPatrollingPlanTimeList = gtpsPatrollingPlan.getPatrolTimeList();
        for (GtpsPatrollingPlanTimeDO gtpsPatrollingPlanTime : gtpsPatrollingPlanTimeList) {
            this.insertPlanTime(gtpsPatrollingPlanTime,gtpsPatrollingPlan.getPlanId());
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
}

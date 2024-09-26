package com.sn.platform.module.security.service.gtpspatrolling.impl;

import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingRouteReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;
import com.sn.platform.module.security.dal.mysql.gtpspatrolling.GtpsPatrollingRouteMapper;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingRouteService;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class GtpsPatrollingRouteServiceImpl implements GtpsPatrollingRouteService {

    @Resource
    private GtpsPatrollingRouteMapper gtpsPatrollingRouteMapper;
    
    @Override
    public PageResult<GtpsPatrollingRouteDO> findListByPage(GtpsPatrollingRouteReqVO gtpsPatrollingRoute) {
        return gtpsPatrollingRouteMapper.selectPage(gtpsPatrollingRoute);
    }

    @Override
    public List<GtpsPatrollingRouteDO> findList(GtpsPatrollingRouteReqVO gtpsPatrollingRoute) {
        return gtpsPatrollingRouteMapper.selectPage(gtpsPatrollingRoute).getList();
    }

    @Override
    public GtpsPatrollingRouteDO getById(String id) {
        return gtpsPatrollingRouteMapper.selectById(id);
    }

    @Override
    public void insertPatrollingRoute(GtpsPatrollingRouteDO patrollingRoute) {
        gtpsPatrollingRouteMapper.insert(patrollingRoute);
    }

    @Override
    public void updatePatrollingRoute(GtpsPatrollingRouteDO patrollingRoute) {
        gtpsPatrollingRouteMapper.updateById(patrollingRoute);
    }

    @Override
    public void deletePatrollingRoute(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            String[] idArray = ids.split(",");
            List<String> list = Lists.newArrayList();
            list.addAll(Arrays.asList(idArray));
            gtpsPatrollingRouteMapper.deleteByIds(list);
        }
    }

}

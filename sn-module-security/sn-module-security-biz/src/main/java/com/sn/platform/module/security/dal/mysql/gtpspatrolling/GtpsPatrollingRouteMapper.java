package com.sn.platform.module.security.dal.mysql.gtpspatrolling;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingRouteReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GtpsPatrollingRouteMapper extends BaseMapperX<GtpsPatrollingRouteDO> {

    default PageResult<GtpsPatrollingRouteDO> selectPage(GtpsPatrollingRouteReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GtpsPatrollingRouteDO>()
                .likeIfPresent(GtpsPatrollingRouteDO::getRouteName, reqVO.getRouteName())
                .eqIfPresent(GtpsPatrollingRouteDO::getModeStr, reqVO.getModeStr())
                .eqIfPresent(GtpsPatrollingRouteDO::getDuration, reqVO.getDuration())
                .eqIfPresent(GtpsPatrollingRouteDO::getRemark, reqVO.getRemark())
                .eqIfPresent(GtpsPatrollingRouteDO::getRoutePoints, reqVO.getRoutePoints())
                .orderByDesc(GtpsPatrollingRouteDO::getId));
    }
}
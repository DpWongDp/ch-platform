package com.sn.platform.module.security.dal.mysql.gtpspatrolling;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingResultReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.MaintenanceDeviceVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingResultDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface GtpsPatrollingResultMapper extends BaseMapperX<GtpsPatrollingResultDO> {
    default PageResult<GtpsPatrollingResultDO> selectPage(GtpsPatrollingResultReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GtpsPatrollingResultDO>()
                .eqIfPresent(GtpsPatrollingResultDO::getRouteId, reqVO.getRouteId())
                .likeIfPresent(GtpsPatrollingResultDO::getRouteName, reqVO.getRouteName())
                .eqIfPresent(GtpsPatrollingResultDO::getPlanId, reqVO.getPlanId())
                .likeIfPresent(GtpsPatrollingResultDO::getPlanName, reqVO.getPlanName())
                .betweenIfPresent(GtpsPatrollingResultDO::getPlanBeginTime, reqVO.getPlanBeginTime())
                .betweenIfPresent(GtpsPatrollingResultDO::getActualBeginTime, reqVO.getActualBeginTime())
                .eqIfPresent(GtpsPatrollingResultDO::getPlanDuration, reqVO.getPlanDuration())
                .eqIfPresent(GtpsPatrollingResultDO::getActualDuration, reqVO.getActualDuration())
                .likeIfPresent(GtpsPatrollingResultDO::getPersonName, reqVO.getPersonName())
                .eqIfPresent(GtpsPatrollingResultDO::getStatus, reqVO.getStatus())
                .eqIfPresent(GtpsPatrollingResultDO::getRouteResult, reqVO.getRouteResult())
                .orderByDesc(GtpsPatrollingResultDO::getId));
    }
    List<GtpsPatrollingResultDO> findResultList(GtpsPatrollingResultDO gtpsPatrollingResult);



    /**
     * 分页查询列表
     * @param entity
     * @return
     */
    List<GtpsPatrollingResultDO> findList(GtpsPatrollingResultDO entity);

    List<Map<String, Object>> countResultStatus(String beginTime,String endTime);

    /**
     * 按巡更数量统计 返回天数间隔
     */
    List<Map<String, Object>> countResultCountByDay(String beginTime,String endTime);

    /**
     * 按巡更数量统计 返回day
     */
    List<Map<String, Object>> countResultCountByMonth(String startTime, String endTime);

    /**
     * 按巡更数量统计 返回月
     */
    List<Map<String, Object>> countResultCountByYear(String startTime, String endTime);

    /**
     * 巡检路线总览
     */
    List<Map<String, Object>> countRouteResult(String startTime, String endTime);
    /**
     * <h2>通过时间获取巡更记录情况</h2>
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 巡更记录情况列表,详情见 {@linkplain MaintenanceDeviceVO VO}
     */
    MaintenanceDeviceVO countResultByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);
}

package com.sn.platform.module.security.service.gtpspatrolling;

import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingResultReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.MaintenanceDeviceVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.PageModel;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.SecurityAndPatrolCountVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingResultDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;

import java.util.List;
import java.util.Map;


public interface GtpsPatrollingResultService{

    /**
     * 分页查询所有巡更结果
     * @param gtpsPatrollingResult
     * @return
     */
    PageResult<GtpsPatrollingResultDO> findListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult);

    List<GtpsPatrollingResultDO> findList(GtpsPatrollingResultDO gtpsPatrollingResult);

    /**
     * 通过ID查询
     * @param id
     * @return
     */
    GtpsPatrollingRouteDO getById(String id);

    /**
     * 新增巡更结果
     * @param gtpsPatrollingResult
     */
    void insert(GtpsPatrollingResultDO gtpsPatrollingResult);

    /**
     * 更新巡更结果
     * @param gtpsPatrollingResult
     */
    void update(GtpsPatrollingResultDO gtpsPatrollingResult);

    /**
     * 删除巡更结果
     * @param ids
     */
    void delete(String ids);

    /**
     * 分页查询巡更结果
     * @param gtpsPatrollingResult
     * @return
     */
    PageResult<GtpsPatrollingResultDO>  findResultListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult);


    /**
     * 统计结果状态
     * @return
     */
    List<Map<String, Object>> countResultStatus(String beginTime,String endTime);

    /**
     * 统计巡更次数本月
     */
    List<Map<String, Object>> countResultCountByMonth(String startTime, String endTime);

    /**
     * 统计巡更次数本年
     */
    Echarts countResultCountByYear(String startTime, String endTime);

    /**
     * 巡检路线总览
     * @param startTime
     * @param endTime
     * @return
     */
    List<Map<String, Object>> countRouteResult(String startTime, String endTime);

    /**
     *
     * @param startTime
     * @param endTime
     * @return
     */
    List<Map<String, Object>> countResultCountBySevenDay(String startTime, String endTime);

    /**
     * 今日电子巡更任务(个)统计
     * @param startTime
     * @param endTime
     * @return
     */
    SecurityAndPatrolCountVO countResultStatusCountByDate(String startTime, String endTime);

    List<MaintenanceDeviceVO> countGtpsPatrolByType(CountTypeEnum type);
}

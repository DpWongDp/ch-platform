package com.sn.platform.module.security.service.gtpspatrolling;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingRouteReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.PageModel;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;

import java.util.List;


public interface GtpsPatrollingRouteService {

    /**
     * 分页查询所有巡更路线
     * @param gtpsPatrollingRoute
     * @return
     */
    PageResult<GtpsPatrollingRouteDO> findListByPage(GtpsPatrollingRouteReqVO gtpsPatrollingRoute);

    List<GtpsPatrollingRouteDO> findList(GtpsPatrollingRouteReqVO gtpsPatrollingRoute);

    /**
     * 通过ID查询
     * @param id
     * @return
     */
    GtpsPatrollingRouteDO getById(String id);

    /**
     * 新增巡更路线
     * @param patrollingRoute
     */
    void insertPatrollingRoute(GtpsPatrollingRouteDO patrollingRoute);

    /**
     * 更新巡更路线
     * @param patrollingRoute
     */
    void updatePatrollingRoute(GtpsPatrollingRouteDO patrollingRoute);

    /**
     * 删除巡更路线
     * @param ids
     */
    void deletePatrollingRoute(String ids);

}

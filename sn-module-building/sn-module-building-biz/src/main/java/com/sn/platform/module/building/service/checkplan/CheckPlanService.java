package com.sn.platform.module.building.service.checkplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplan.CheckPlanDO;
import jakarta.validation.Valid;

/**
 * 盘点计划 Service 接口
 *
 * @author 顺德农商行
 */
public interface CheckPlanService {

    /**
     * 创建盘点计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckPlan(@Valid CheckPlanSaveReqVO createReqVO);
    /**
     * 创建资产巡更计划-关联资产
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckPlanAndProperty(CheckPlanSaveReqVO createReqVO);

    /**
     * 更新盘点计划
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckPlan(@Valid CheckPlanSaveReqVO updateReqVO);

    /**
     * 删除盘点计划
     *
     * @param id 编号
     */
    void deleteCheckPlan(Long id);

    /**
     * 获得盘点计划
     *
     * @param id 编号
     * @return 盘点计划
     */
    CheckPlanDO getCheckPlan(Long id);

    /**
     * 获得盘点计划分页
     *
     * @param pageReqVO 分页查询
     * @return 盘点计划分页
     */
    PageResult<CheckPlanDO> getCheckPlanPage(CheckPlanPageReqVO pageReqVO);
    public void createPatrolOrder();

    /**
     * 修改资产盘点计划-状态
     */
    void  updatePatrolPlanStatus( Long id,Long status);
    //将资产盘点工单超时已失效
    void timeoutTest();
}
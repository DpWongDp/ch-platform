package com.sn.platform.module.energy.service.carbontarget;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳目标管理 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonTargetService {

    /**
     * 创建碳目标管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonTarget(@Valid CarbonTargetCreateReqVO createReqVO);

    /**
     * 更新碳目标管理
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonTarget(@Valid CarbonTargetUpdateReqVO updateReqVO);

    /**
     * 删除碳目标管理
     *
     * @param id 编号
     */
    void deleteCarbonTarget(Long id);

    /**
    * 批量删除碳目标管理
    * @param ids ids
    */
    void deleteBatchCarbonTarget(Set<Long> ids);

    /**
     * 获得碳目标管理
     *
     * @param id 编号
     * @param year 年份
     * @return 碳目标管理
     */
    CarbonTargetDO getCarbonTarget(Long id, String year);

    /**
     * 获得碳目标管理列表
     *
     * @param ids 编号
     * @return 碳目标管理列表
     */
    List<CarbonTargetDO> getCarbonTargetList(Collection<Long> ids);

    /**
     * 获得碳目标管理分页
     *
     * @param pageReqVO 分页查询
     * @return 碳目标管理分页
     */
    PageResult<CarbonTargetDO> getCarbonTargetPage(CarbonTargetPageReqVO pageReqVO);

    /**
     * 获得碳目标管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳目标管理列表
     */
    List<CarbonTargetDO> getCarbonTargetList(CarbonTargetExportReqVO exportReqVO);


    /**
    * 获得所有碳目标管理列表
    *
    * @return 碳目标管理列表
    */
    List<CarbonTargetDO> getAllCarbonTargetList();


    /**
     * 碳排放目标数据生成任务
     */
    void carbonLetOutTargetJob();

}

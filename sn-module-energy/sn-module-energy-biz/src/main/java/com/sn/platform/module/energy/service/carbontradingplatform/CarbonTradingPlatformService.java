package com.sn.platform.module.energy.service.carbontradingplatform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontradingplatform.CarbonTradingPlatformDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳交易平台 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonTradingPlatformService {

    /**
     * 创建碳交易平台
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonTradingPlatform(@Valid CarbonTradingPlatformCreateReqVO createReqVO);

    /**
     * 更新碳交易平台
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonTradingPlatform(@Valid CarbonTradingPlatformUpdateReqVO updateReqVO);

    /**
     * 删除碳交易平台
     *
     * @param id 编号
     */
    void deleteCarbonTradingPlatform(Long id);

    /**
    * 批量删除碳交易平台
    * @param ids ids
    */
    void deleteBatchCarbonTradingPlatform(Set<Long> ids);

    /**
     * 获得碳交易平台
     *
     * @param id 编号
     * @return 碳交易平台
     */
    CarbonTradingPlatformDO getCarbonTradingPlatform(Long id);

    /**
     * 获得碳交易平台列表
     *
     * @param ids 编号
     * @return 碳交易平台列表
     */
    List<CarbonTradingPlatformDO> getCarbonTradingPlatformList(Collection<Long> ids);

    /**
     * 获得碳交易平台分页
     *
     * @param pageReqVO 分页查询
     * @return 碳交易平台分页
     */
    PageResult<CarbonTradingPlatformDO> getCarbonTradingPlatformPage(CarbonTradingPlatformPageReqVO pageReqVO);

    /**
     * 获得碳交易平台列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳交易平台列表
     */
    List<CarbonTradingPlatformDO> getCarbonTradingPlatformList(CarbonTradingPlatformExportReqVO exportReqVO);


    /**
    * 获得所有碳交易平台列表
    *
    * @return 碳交易平台列表
    */
    List<CarbonTradingPlatformDO> getAllCarbonTradingPlatformList();

}

package com.sn.platform.module.energy.service.carbonquota;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳配额 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonQuotaService {

    /**
     * 创建碳配额
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonQuota(@Valid CarbonQuotaCreateReqVO createReqVO);

    /**
     * 更新碳配额
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonQuota(@Valid CarbonQuotaUpdateReqVO updateReqVO);

    /**
     * 删除碳配额
     *
     * @param id 编号
     */
    void deleteCarbonQuota(Long id);

    /**
    * 批量删除碳配额
    * @param ids ids
    */
    void deleteBatchCarbonQuota(Set<Long> ids);

    /**
     * 获得碳配额
     *
     * @param id 编号
     * @return 碳配额
     */
    CarbonQuotaDO getCarbonQuota(Long id);

    /**
     * 获得碳配额列表
     *
     * @param ids 编号
     * @return 碳配额列表
     */
    List<CarbonQuotaDO> getCarbonQuotaList(Collection<Long> ids);

    /**
     * 获得碳配额分页
     *
     * @param pageReqVO 分页查询
     * @return 碳配额分页
     */
    PageResult<CarbonQuotaDO> getCarbonQuotaPage(CarbonQuotaPageReqVO pageReqVO);

    /**
     * 获得碳配额列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳配额列表
     */
    List<CarbonQuotaDO> getCarbonQuotaList(CarbonQuotaExportReqVO exportReqVO);


    /**
    * 获得所有碳配额列表
    *
    * @return 碳配额列表
    */
    List<CarbonQuotaDO> getAllCarbonQuotaList();

}

package com.sn.platform.module.emergency.service.supplies;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesExportReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesPageReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 应急物资 Service 接口
 *
 * @author 广西文船
 */
public interface SuppliesService {

    /**
     * 创建应急物资
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSupplies(@Valid SuppliesCreateReqVO createReqVO);

    /**
     * 更新应急物资
     *
     * @param updateReqVO 更新信息
     */
    void updateSupplies(@Valid SuppliesUpdateReqVO updateReqVO);

    /**
     * 删除应急物资
     *
     * @param id 编号
     */
    void deleteSupplies(Long id);
    /**
     * 批量删除应急物资
     *
     * @param ids 编号
     */
    void deleteByBatchIds(String ids);

    /**
     * 获得应急物资
     *
     * @param id 编号
     * @return 应急物资
     */
    SuppliesDO getSupplies(Long id);

    /**
     * 获得应急物资列表
     *
     * @param ids 编号
     * @return 应急物资列表
     */
    List<SuppliesDO> getSuppliesList(Collection<Long> ids);

    /**
     * 获得应急物资分页
     *
     * @param pageReqVO 分页查询
     * @return 应急物资分页
     */
    PageResult<SuppliesDO> getSuppliesPage(SuppliesPageReqVO pageReqVO);

    /**
     * 获得应急物资列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急物资列表
     */
    List<SuppliesDO> getSuppliesList(SuppliesExportReqVO exportReqVO);

}

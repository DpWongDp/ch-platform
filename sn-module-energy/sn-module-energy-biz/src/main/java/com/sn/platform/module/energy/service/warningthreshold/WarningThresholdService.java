package com.sn.platform.module.energy.service.warningthreshold;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdPageReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 预警阈值 Service 接口
 *
 * @author 广西文船
 */
public interface WarningThresholdService {

    /**
     * 创建预警阈值
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarningThreshold(@Valid WarningThresholdCreateReqVO createReqVO);

    /**
     * 更新预警阈值
     *
     * @param updateReqVO 更新信息
     */
    void updateWarningThreshold(@Valid WarningThresholdUpdateReqVO updateReqVO);

    /**
     * 删除预警阈值
     *
     * @param id 编号
     */
    void deleteWarningThreshold(Long id);

    /**
    * 批量删除预警阈值
    * @param ids ids
    */
    void deleteBatchWarningThreshold(Set<Long> ids);

    /**
     * 获得预警阈值
     *
     * @param id 编号
     * @return 预警阈值
     */
    WarningThresholdDO getWarningThreshold(Long id);

    /**
     * 获得预警阈值列表
     *
     * @param ids 编号
     * @return 预警阈值列表
     */
    List<WarningThresholdDO> getWarningThresholdList(Collection<Long> ids);

    /**
     * 获得预警阈值分页
     *
     * @param pageReqVO 分页查询
     * @return 预警阈值分页
     */
    PageResult<WarningThresholdDO> getWarningThresholdPage(WarningThresholdPageReqVO pageReqVO);

    /**
     * 获得预警阈值列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 预警阈值列表
     */
    List<WarningThresholdDO> getWarningThresholdList(WarningThresholdExportReqVO exportReqVO);


    /**
    * 获得所有预警阈值列表
    *
    * @return 预警阈值列表
    */
    List<WarningThresholdDO> getAllWarningThresholdList();

}

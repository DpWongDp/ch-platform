package com.sn.platform.module.assets.service.tooladjusting;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.*;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 计量工具校准 Service 接口
 *
 * @author 广西文船
 */
public interface ToolAdjustingService {

    /**
     * 根据校准记录id处理记录
     * @param id 校准记录id
     */
    void disposeRecord(Long id);

    /**
     * 生成校准记录
     * @param meteringToolId 计量工具Id
     */
    void generateRecord(Long meteringToolId);

    /**
     * 更新工单编号 （JZ + 年份 + id）
     * @param entity 实例对象
     */
    void updateWorkCode(ToolAdjustingDO entity);

    /**
     * 创建计量工具校准
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createToolAdjusting(@Valid ToolAdjustingCreateReqVO createReqVO);

    /**
     * 更新计量工具校准
     *
     * @param updateReqVO 更新信息
     */
    void updateToolAdjusting(@Valid ToolAdjustingUpdateReqVO updateReqVO);

    /**
     * 删除计量工具校准
     *
     * @param id 编号
     */
    void deleteToolAdjusting(Long id);

    /**
    * 批量删除计量工具校准
    * @param ids ids
    */
    void deleteBatchToolAdjusting(Set<Long> ids);

    /**
     * 获得计量工具校准
     *
     * @param id 编号
     * @return 计量工具校准
     */
    ToolAdjustingRespVO getToolAdjusting(Long id);

    /**
     * 获得计量工具校准列表
     *
     * @param ids 编号
     * @return 计量工具校准列表
     */
    List<ToolAdjustingDO> getToolAdjustingList(Collection<Long> ids);

    /**
     * 获得计量工具校准分页
     *
     * @param pageReqVO 分页查询
     * @return 计量工具校准分页
     */
    PageResult<ToolAdjustingRespVO> getToolAdjustingPage(ToolAdjustingPageReqVO pageReqVO);

    /**
     * 获得计量工具校准列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 计量工具校准列表
     */
    List<ToolAdjustingDO> getToolAdjustingList(ToolAdjustingExportReqVO exportReqVO);

}

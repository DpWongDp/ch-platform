package com.sn.platform.module.assets.service.toolfile;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.*;
import com.sn.platform.module.assets.dal.dataobject.toolfile.ToolFileDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 计量工具设备资料 Service 接口
 *
 * @author 广西文船
 */
public interface ToolFileService {

    /**
     * 创建计量工具设备资料
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createToolFile(@Valid ToolFileCreateReqVO createReqVO);

    /**
     * 更新计量工具设备资料
     *
     * @param updateReqVO 更新信息
     */
    void updateToolFile(@Valid ToolFileUpdateReqVO updateReqVO);

    /**
     * 删除计量工具设备资料
     *
     * @param id 编号
     */
    void deleteToolFile(Long id);

    /**
    * 批量删除计量工具设备资料
    * @param ids ids
    */
    void deleteBatchToolFile(Set<Long> ids);

    /**
     * 获得计量工具设备资料
     *
     * @param id 编号
     * @return 计量工具设备资料
     */
    ToolFileDO getToolFile(Long id);

    /**
     * 获得计量工具设备资料列表
     *
     * @param ids 编号
     * @return 计量工具设备资料列表
     */
    List<ToolFileRespVO> getToolFileList(Collection<Long> ids);

    /**
     * 获得计量工具设备资料分页
     *
     * @param pageReqVO 分页查询
     * @return 计量工具设备资料分页
     */
    PageResult<ToolFileDO> getToolFilePage(ToolFilePageReqVO pageReqVO);

    /**
     * 获得计量工具设备资料列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 计量工具设备资料列表
     */
    List<ToolFileDO> getToolFileList(ToolFileExportReqVO exportReqVO);

}

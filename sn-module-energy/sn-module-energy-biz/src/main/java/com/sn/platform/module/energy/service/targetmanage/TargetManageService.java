package com.sn.platform.module.energy.service.targetmanage;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageCreateReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageExportReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManagePageReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 能效目标管理 Service 接口
 *
 * @author 超级管理员
 */
public interface TargetManageService {

    /**
     * 创建能效目标管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTargetManage(@Valid TargetManageCreateReqVO createReqVO);

    /**
     * 更新能效目标管理
     *
     * @param updateReqVO 更新信息
     */
    void updateTargetManage(@Valid TargetManageUpdateReqVO updateReqVO);

    /**
     * 删除能效目标管理
     *
     * @param id 编号
     */
    void deleteTargetManage(Long id);

    /**
    * 批量删除能效目标管理
    * @param ids ids
    */
    void deleteBatchTargetManage(Set<Long> ids);

    /**
     * 获得能效目标管理
     *
     * @param id 编号
     * @return 能效目标管理
     */
    TargetManageDO getTargetManage(Long id);

    /**
     * 获得能效目标管理列表
     *
     * @param ids 编号
     * @return 能效目标管理列表
     */
    List<TargetManageDO> getTargetManageList(Collection<Long> ids);

    /**
     * 获得能效目标管理分页
     *
     * @param pageReqVO 分页查询
     * @return 能效目标管理分页
     */
    PageResult<TargetManageDO> getTargetManagePage(TargetManagePageReqVO pageReqVO);

    /**
     * 获得能效目标管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 能效目标管理列表
     */
    List<TargetManageDO> getTargetManageList(TargetManageExportReqVO exportReqVO);


    /**
    * 获得所有能效目标管理列表
    *
    * @return 能效目标管理列表
    */
    List<TargetManageDO> getAllTargetManageList();

}

package com.sn.platform.module.risk.service.project;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.project.vo.*;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 风险-检查项目 Service 接口
 *
 * @author 广西文船
 */
public interface CheckProjectService {

    /**
     * 创建风险-检查项目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckProject(@Valid CheckProjectCreateReqVO createReqVO);

    /**
     * 更新风险-检查项目
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckProject(@Valid CheckProjectUpdateReqVO updateReqVO);

    /**
     * 删除风险-检查项目
     *
     * @param id 编号
     */
    void deleteCheckProject(Long id);

    /**
     * 获得风险-检查项目
     *
     * @param id 编号
     * @return 风险-检查项目
     */
    CheckProjectDO getCheckProject(Long id);

    /**
     * 获得风险-检查项目列表
     *
     * @param ids 编号
     * @return 风险-检查项目列表
     */
    List<CheckProjectDO> getCheckProjectList(Collection<Long> ids);

    /**
     * 获得风险-检查项目分页
     *
     * @param pageReqVO 分页查询
     * @return 风险-检查项目分页
     */
    PageResult<CheckProjectDO> getCheckProjectPage(CheckProjectPageReqVO pageReqVO);

    /**
     * 获得风险-检查项目列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险-检查项目列表
     */
    List<CheckProjectDO> getCheckProjectList(CheckProjectExportReqVO exportReqVO);

    /**
     * 获得风险-检查项目列表, 用于 查询所有
     *
     * @param pageReqVO 查询条件
     * @return 风险-检查项目列表
     */
    List<CheckProjectDO> getCheckProjectList(CheckProjectPageReqVO pageReqVO);

    /**
     * <h2>导入项目检查列表</h2>
     * @param list 项目检查列表
     * @param isUpdateSupport 支持更新
     */
    CheckProjectImportRespVO importCheckProjectList(List<CheckProjectImportExcelVO> list, Boolean isUpdateSupport);
    
    /**
     * 获得风险-检查项目列表
     *
     * @return 风险-检查项目列表
     */
    List<CheckProjectDO> getAllCheckProjectList();
    
    /**
     * 批量删除检查项目列表
     * @param ids 待删除的项目ids
     */
    void deleteBatchCheckProject(Collection<Long> ids);
    
    /**
     * 通过安全检查计划ID获取检查项目
     * @param planId 安全检查计划ID
     * @return 检查项目
     */
    List<CheckProjectDO> getCheckProjectByPlanId(Long planId);
}

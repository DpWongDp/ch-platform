package com.sn.platform.module.risk.service.bind;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FromProjectBindExportReqVO;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 风险-项目检查表&检查项目关系 Service 接口
 *
 * @author 广西文船
 */
public interface FromProjectBindService extends IService<FormProjectBindDO> {

    /**
     * 创建风险-项目检查表&检查项目关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFromProjectBind(@Valid FormProjectBindCreateReqVO createReqVO);

    /**
     * 更新风险-项目检查表&检查项目关系
     *
     * @param updateReqVO 更新信息
     */
    void updateFromProjectBind(@Valid FormProjectBindUpdateReqVO updateReqVO);

    /**
     * 删除风险-项目检查表&检查项目关系
     *
     * @param id 编号
     */
    void deleteFromProjectBind(Long id);

    /**
     * 获得风险-项目检查表&检查项目关系
     *
     * @param id 编号
     * @return 风险-项目检查表&检查项目关系
     */
    FormProjectBindDO getFromProjectBind(Long id);

    /**
     * 获得风险-项目检查表&检查项目关系列表
     *
     * @param ids 编号
     * @return 风险-项目检查表&检查项目关系列表
     */
    List<FormProjectBindDO> getFromProjectBindList(Collection<Long> ids);

    /**
     * 获得风险-项目检查表&检查项目关系分页
     *
     * @param pageReqVO 分页查询
     * @return 风险-项目检查表&检查项目关系分页
     */
    PageResult<FormProjectBindDO> getFromProjectBindPage(FormProjectBindPageReqVO pageReqVO);

    /**
     * 获得风险-项目检查表&检查项目关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险-项目检查表&检查项目关系列表
     */
    List<FormProjectBindDO> getFromProjectBindList(FromProjectBindExportReqVO exportReqVO);
    
    /**
     * 通过检查表ID获取检查项目信息
     * @param formIds 检查表IDS
     * @return 检查项目信息
     */
    List<FormProjectBindDO> getProjectByFormId(Collection<Long> formIds);
}

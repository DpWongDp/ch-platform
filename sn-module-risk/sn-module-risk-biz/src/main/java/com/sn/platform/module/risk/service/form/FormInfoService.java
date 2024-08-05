package com.sn.platform.module.risk.service.form;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.form.vo.*;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 风险-检查 Service 接口
 *
 * @author 广西文船
 */
public interface FormInfoService {

    /**
     * 创建风险-检查
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFormInfo(@Valid FormInfoCreateReqVO createReqVO);

    /**
     * 更新风险-检查
     *
     * @param updateReqVO 更新信息
     */
    void updateFormInfo(@Valid FormInfoUpdateReqVO updateReqVO);

    /**
     * 删除风险-检查
     *
     * @param id 编号
     */
    void deleteFormInfo(Long id);

    /**
     * 获得风险-检查
     *
     * @param id 编号
     * @return 风险-检查
     */
    FormInfoDO getFormInfo(Long id);

    /**
     * 获得风险-检查列表
     *
     * @param ids 编号
     * @return 风险-检查列表
     */
    List<FormInfoDO> getFormInfoList(Collection<Long> ids);

    /**
     * 获得风险-检查分页
     *
     * @param pageReqVO 分页查询
     * @return 风险-检查分页
     */
    PageResult<FormInfoDO> getFormInfoPage(FormInfoPageReqVO pageReqVO);

    /**
     * 获得风险-检查列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险-检查列表
     */
    List<FormInfoDO> getFormInfoList(FormInfoExportReqVO exportReqVO);

    /**
     * <h2>导入检查表信息</h2>
     * @param list 检查表信息
     * @param isUpdateSupport 是否支持更新
     * @return 结果 @see com.sn.platform.module.risk.controller.admin.form.vo.FormInfoImportRespVO
     */
    FormInfoImportRespVO importFormInfoList(List<FormInfoImportExcelVO> list, Boolean isUpdateSupport);
    
    /**
     * 通过检查表ID获取检查项目数据
     * @param formIds 检查表ID列表
     * @return 检查项目数据
     */
    List<CheckProjectDO> getProjectsByFormId(Collection<Long> formIds);
}

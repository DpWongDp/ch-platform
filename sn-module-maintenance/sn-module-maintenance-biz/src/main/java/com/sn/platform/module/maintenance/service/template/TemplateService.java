package com.sn.platform.module.maintenance.service.template;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplatePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 维保标准配置(保养,巡检) Service 接口
 *
 * @author 广西文船
 */
public interface TemplateService {

    /**
     * 创建维保标准配置(保养)
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplate(@Valid TemplateCreateReqVO createReqVO);

    /**
     * 更新维保标准配置(保养)
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplate(@Valid TemplateUpdateReqVO updateReqVO);

    /**
     * 删除维保标准配置(保养)
     *
     * @param id 编号
     */
    void deleteTemplate(Long id);

    /**
    * 批量删除维保标准配置(保养)
    * @param ids ids
    */
    void deleteBatchTemplate(Set<Long> ids);

    /**
     * 获得维保标准配置(保养)
     *
     * @param id 编号
     * @return 维保标准配置(保养)
     */
    TemplateDO getTemplate(Long id);

    /**
     * 获得维保标准配置(保养)列表
     *
     * @param ids 编号
     * @return 维保标准配置(保养)列表
     */
    List<TemplateDO> getTemplateList(Collection<Long> ids);

    /**
     * 获得维保标准配置(保养)分页
     *
     * @param pageReqVO 分页查询
     * @return 维保标准配置(保养,巡检)分页
     */
    PageResult<TemplateDO> getTemplatePage(TemplatePageReqVO pageReqVO);

    /**
     * 获得维保标准配置(保养)列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 维保标准配置(保养)列表
     */
    List<TemplateDO> getTemplateList(TemplateExportReqVO exportReqVO);
    /**
     * 获得维保标准配置(保养)
     *
     * @param id 设备编号
     * @return 维保标准配置(保养)
     */
    TemplateDO getInfoByDeviceId(String id);
}

package com.sn.platform.module.risk.service.inspectplanbind;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全检查计划&检查项目关系 Service 接口
 *
 * @author 广西文船
 */
public interface InspectPlanBindService extends IService<InspectPlanBindDO> {

    /**
     * 创建安全检查计划&检查项目关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectPlanBind(@Valid InspectPlanBindCreateReqVO createReqVO);

    /**
     * 更新安全检查计划&检查项目关系
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectPlanBind(@Valid InspectPlanBindUpdateReqVO updateReqVO);

    /**
     * 删除安全检查计划&检查项目关系
     *
     * @param id 编号
     */
    void deleteInspectPlanBind(Long id);

    /**
    * 批量删除安全检查计划&检查项目关系
    * @param ids ids
    */
    void deleteBatchInspectPlanBind(Set<Long> ids);

    /**
     * 获得安全检查计划&检查项目关系
     *
     * @param id 编号
     * @return 安全检查计划&检查项目关系
     */
    InspectPlanBindDO getInspectPlanBind(Long id);

    /**
     * 获得安全检查计划&检查项目关系列表
     *
     * @param ids 编号
     * @return 安全检查计划&检查项目关系列表
     */
    List<InspectPlanBindDO> getInspectPlanBindList(Collection<Long> ids);

    /**
     * 获得安全检查计划&检查项目关系分页
     *
     * @param pageReqVO 分页查询
     * @return 安全检查计划&检查项目关系分页
     */
    PageResult<InspectPlanBindDO> getInspectPlanBindPage(InspectPlanBindPageReqVO pageReqVO);

    /**
     * 获得安全检查计划&检查项目关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全检查计划&检查项目关系列表
     */
    List<InspectPlanBindDO> getInspectPlanBindList(InspectPlanBindExportReqVO exportReqVO);

    /**
     * <h2>通过检查计划ID删除检查计划绑定关系</h2>
     * @param id 检查计划ID
     */
    void deleteBatchInspectPlanBindByPlanId(Long id);
    
    
    /**
     * 通过安全检查计划id组装绑定的安全项目id
     * @param planId 安全检查计划id
     * @return 安全项目id，使用,分割
     */
    String generateProjectIdsByPlanId(Long planId);
}

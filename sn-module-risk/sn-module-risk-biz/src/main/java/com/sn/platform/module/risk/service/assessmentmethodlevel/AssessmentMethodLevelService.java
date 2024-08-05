package com.sn.platform.module.risk.service.assessmentmethodlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelPageReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险评估方法 Service 接口
 *
 * @author 广西文船
 */
public interface AssessmentMethodLevelService {

    /**
     * 创建风险评估方法
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAssessmentMethodLevel(@Valid AssessmentMethodLevelCreateReqVO createReqVO);

    /**
     * 更新风险评估方法
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessmentMethodLevel(@Valid AssessmentMethodLevelUpdateReqVO updateReqVO);

    /**
     * 删除风险评估方法
     *
     * @param id 编号
     */
    void deleteAssessmentMethodLevel(Long id);

    /**
    * 批量删除风险评估方法
    * @param ids ids
    */
    void deleteBatchAssessmentMethodLevel(Set<Long> ids);

    /**
     * 获得风险评估方法
     *
     * @param id 编号
     * @return 风险评估方法
     */
    AssessmentMethodLevelDO getAssessmentMethodLevel(Long id);

    /**
     * 获得风险评估方法列表
     *
     * @param ids 编号
     * @return 风险评估方法列表
     */
    List<AssessmentMethodLevelDO> getAssessmentMethodLevelList(Collection<Long> ids);

    /**
     * 获得风险评估方法分页
     *
     * @param pageReqVO 分页查询
     * @return 风险评估方法分页
     */
    PageResult<AssessmentMethodLevelDO> getAssessmentMethodLevelPage(AssessmentMethodLevelPageReqVO pageReqVO);

    /**
     * 获得风险评估方法列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险评估方法列表
     */
    List<AssessmentMethodLevelDO> getAssessmentMethodLevelList(AssessmentMethodLevelExportReqVO exportReqVO);
    
    /**
     * 获得所有风险评估方法列表
     */
    List<AssessmentMethodLevelDO> getAllAssessmentMethodLevel();
}

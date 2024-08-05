package com.sn.platform.module.risk.service.assessmentmethodscore;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScorePageReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险评估方法分值 Service 接口
 *
 * @author 广西文船
 */
public interface AssessmentMethodScoreService {
    
    /**
     * 创建风险评估方法分值
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAssessmentMethodScore(@Valid AssessmentMethodScoreCreateReqVO createReqVO);
    
    /**
     * 更新风险评估方法分值
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessmentMethodScore(@Valid AssessmentMethodScoreUpdateReqVO updateReqVO);
    
    /**
     * 删除风险评估方法分值
     *
     * @param id 编号
     */
    void deleteAssessmentMethodScore(Long id);
    
    /**
     * 批量删除风险评估方法分值
     *
     * @param ids ids
     */
    void deleteBatchAssessmentMethodScore(Set<Long> ids);
    
    /**
     * 获得风险评估方法分值
     *
     * @param id 编号
     * @return 风险评估方法分值
     */
    AssessmentMethodScoreDO getAssessmentMethodScore(Long id);
    
    /**
     * 获得风险评估方法分值列表
     *
     * @param ids 编号
     * @return 风险评估方法分值列表
     */
    List<AssessmentMethodScoreDO> getAssessmentMethodScoreList(Collection<Long> ids);
    
    /**
     * 获得风险评估方法分值分页
     *
     * @param pageReqVO 分页查询
     * @return 风险评估方法分值分页
     */
    PageResult<AssessmentMethodScoreDO> getAssessmentMethodScorePage(AssessmentMethodScorePageReqVO pageReqVO);
    
    /**
     * 获得风险评估方法分值列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险评估方法分值列表
     */
    List<AssessmentMethodScoreDO> getAssessmentMethodScoreList(AssessmentMethodScoreExportReqVO exportReqVO);
    
    /**
     * 获得风险评估方法分值列表
     *
     * @return 风险评估方法分值列表
     */
    List<AssessmentMethodScoreDO> getAllAssessmentMethodScore(String type);
    
    /**
     * 批量更新风险评估方法分值列表
     *
     * @param type         类型
     * @param updateReqVOs 风险评估方法分值列表
     */
    void updateAssessmentMethodScore(String type, List<AssessmentMethodScoreUpdateReqVO> updateReqVOs);
}

package com.sn.platform.module.risk.service.assessmentmethodscore;

import cn.hutool.core.lang.Assert;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScorePageReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreUpdateReqVO;
import com.sn.platform.module.risk.convert.assessmentmethodscore.AssessmentMethodScoreConvert;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import com.sn.platform.module.risk.dal.mysql.assessmentmethodscore.AssessmentMethodScoreMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESSMENT_METHOD_SCORE_NOT_EXISTS;

/**
 * 风险评估方法分值 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class AssessmentMethodScoreServiceImpl implements AssessmentMethodScoreService {
    
    @Resource
    private AssessmentMethodScoreMapper assessmentMethodScoreMapper;
    
    @Override
    public Long createAssessmentMethodScore(AssessmentMethodScoreCreateReqVO createReqVO) {
        // 插入
        AssessmentMethodScoreDO assessmentMethodScore = AssessmentMethodScoreConvert.INSTANCE.convert(createReqVO);
        assessmentMethodScoreMapper.insert(assessmentMethodScore);
        // 返回
        return assessmentMethodScore.getId();
    }
    
    @Override
    public void updateAssessmentMethodScore(AssessmentMethodScoreUpdateReqVO updateReqVO) {
        // 校验存在
        validateAssessmentMethodScoreExists(updateReqVO.getId());
        // 更新
        AssessmentMethodScoreDO updateObj = AssessmentMethodScoreConvert.INSTANCE.convert(updateReqVO);
        assessmentMethodScoreMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteAssessmentMethodScore(Long id) {
        // 校验存在
        validateAssessmentMethodScoreExists(id);
        // 删除
        assessmentMethodScoreMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private AssessmentMethodScoreDO validateAssessmentMethodScoreExists(Long id) {
        AssessmentMethodScoreDO result = assessmentMethodScoreMapper.selectById(id);
        if (result == null) {
            throw exception(ASSESSMENT_METHOD_SCORE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchAssessmentMethodScore(Set<Long> ids) {
        // 校验存在
        validateAssessmentMethodScoreExists(ids);
        // 删除
        assessmentMethodScoreMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<AssessmentMethodScoreDO> validateAssessmentMethodScoreExists(Set<Long> ids) {
        List<AssessmentMethodScoreDO> resultList = assessmentMethodScoreMapper.selectList(AssessmentMethodScoreDO::getId, ids);
        Set<Long> idResult = resultList.stream().map(AssessmentMethodScoreDO::getId).collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    ASSESSMENT_METHOD_SCORE_NOT_EXISTS.getCode(),
                    ASSESSMENT_METHOD_SCORE_NOT_EXISTS.getMsg().concat(SetUtils.disjunction(ids, idResult).toString())
            );
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public AssessmentMethodScoreDO getAssessmentMethodScore(Long id) {
        return assessmentMethodScoreMapper.selectById(id);
    }
    
    @Override
    public List<AssessmentMethodScoreDO> getAssessmentMethodScoreList(Collection<Long> ids) {
        return assessmentMethodScoreMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<AssessmentMethodScoreDO> getAssessmentMethodScorePage(AssessmentMethodScorePageReqVO pageReqVO) {
        return assessmentMethodScoreMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<AssessmentMethodScoreDO> getAssessmentMethodScoreList(AssessmentMethodScoreExportReqVO exportReqVO) {
        return assessmentMethodScoreMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<AssessmentMethodScoreDO> getAllAssessmentMethodScore(String type) {
        AssessmentMethodScoreExportReqVO assessmentMethodScoreExportReqVO = new AssessmentMethodScoreExportReqVO();
        assessmentMethodScoreExportReqVO.setType(type);
        return assessmentMethodScoreMapper.selectList(assessmentMethodScoreExportReqVO);
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateAssessmentMethodScore(String type, List<AssessmentMethodScoreUpdateReqVO> updateReqVOs) {
        Assert.notBlank(type, () -> ServiceExceptionUtil.exception("方法分值类型(type)不能为空"));
        
        // 更新的 ID 列表
        Set<Long> toUpdateIds = updateReqVOs.stream()
                .map(AssessmentMethodScoreUpdateReqVO::getId)
                .collect(Collectors.toSet());
        validateAssessmentMethodScoreExists(toUpdateIds);
        
        // 当前类型的 ID 列表
        Set<Long> currentTypeIds = getAllAssessmentMethodScore(type)
                .stream()
                .map(AssessmentMethodScoreDO::getId)
                .collect(Collectors.toSet());
        
        // 更新和删除的 ID 之差，就是用户已经删除的 ID
        Set<Long> needDeleteIds = SetUtils.difference(currentTypeIds, toUpdateIds).toSet();
        assessmentMethodScoreMapper.deleteBatchIds(needDeleteIds);
        
        // 批量保存
        List<AssessmentMethodScoreDO> methodScoreDOList = updateReqVOs.stream()
                .map(AssessmentMethodScoreConvert.INSTANCE::convert)
                .collect(Collectors.toList());
        assessmentMethodScoreMapper.updateBatch(methodScoreDOList);
    }
    
}

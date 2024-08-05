package com.sn.platform.module.risk.service.assessmentmethodlevel;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelPageReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelUpdateReqVO;
import com.sn.platform.module.risk.convert.assessmentmethodlevel.AssessmentMethodLevelConvert;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import com.sn.platform.module.risk.dal.mysql.assessmentmethodlevel.AssessmentMethodLevelMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESSMENT_METHOD_LEVEL_NOT_EXISTS;

/**
 * 风险评估方法 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class AssessmentMethodLevelServiceImpl implements AssessmentMethodLevelService {

    @Resource
    private AssessmentMethodLevelMapper assessmentMethodLevelMapper;

    @Override
    public Long createAssessmentMethodLevel(AssessmentMethodLevelCreateReqVO createReqVO) {
        // 插入
        AssessmentMethodLevelDO assessmentMethodLevel = AssessmentMethodLevelConvert.INSTANCE.convert(createReqVO);
        assessmentMethodLevelMapper.insert(assessmentMethodLevel);
        // 返回
        return assessmentMethodLevel.getId();
    }

    @Override
    public void updateAssessmentMethodLevel(AssessmentMethodLevelUpdateReqVO updateReqVO) {
        // 校验存在
        validateAssessmentMethodLevelExists(updateReqVO.getId());
        // 更新
        AssessmentMethodLevelDO updateObj = AssessmentMethodLevelConvert.INSTANCE.convert(updateReqVO);
        assessmentMethodLevelMapper.updateById(updateObj);
    }

    @Override
    public void deleteAssessmentMethodLevel(Long id) {
        // 校验存在
        validateAssessmentMethodLevelExists(id);
        // 删除
        assessmentMethodLevelMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private AssessmentMethodLevelDO validateAssessmentMethodLevelExists(Long id) {
        AssessmentMethodLevelDO result = assessmentMethodLevelMapper.selectById(id);
        if (result == null) {
            throw exception(ASSESSMENT_METHOD_LEVEL_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchAssessmentMethodLevel(Set<Long> ids) {
        // 校验存在
        validateAssessmentMethodLevelExists(ids);
        // 删除
        assessmentMethodLevelMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<AssessmentMethodLevelDO> validateAssessmentMethodLevelExists(Set<Long> ids) {
        List<AssessmentMethodLevelDO> resultList = assessmentMethodLevelMapper
            .selectList(AssessmentMethodLevelDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(AssessmentMethodLevelDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ASSESSMENT_METHOD_LEVEL_NOT_EXISTS.getCode(),
            ASSESSMENT_METHOD_LEVEL_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AssessmentMethodLevelDO getAssessmentMethodLevel(Long id) {
        return assessmentMethodLevelMapper.selectById(id);
    }

    @Override
    public List<AssessmentMethodLevelDO> getAssessmentMethodLevelList(Collection<Long> ids) {
        return assessmentMethodLevelMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AssessmentMethodLevelDO> getAssessmentMethodLevelPage(AssessmentMethodLevelPageReqVO pageReqVO) {
        return assessmentMethodLevelMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AssessmentMethodLevelDO> getAssessmentMethodLevelList(AssessmentMethodLevelExportReqVO exportReqVO) {
        return assessmentMethodLevelMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<AssessmentMethodLevelDO> getAllAssessmentMethodLevel() {
        return assessmentMethodLevelMapper.selectList(new AssessmentMethodLevelExportReqVO());
    }
    
}

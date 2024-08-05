package com.sn.platform.module.risk.service.assessments;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportPageReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportUpdateReqVO;
import com.sn.platform.module.risk.convert.assessments.AssessmentsReportConvert;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import com.sn.platform.module.risk.dal.mysql.assessments.AssessmentsReportMapper;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESSMENTS_REPORT_NOT_EXISTS;

/**
 * 风险研判库报告 Service 实现类
 *
 * @author 生产安全
 */
@Service
@Validated
public class AssessmentsReportServiceImpl implements AssessmentsReportService {
    
    @Resource
    private AssessmentsReportMapper assessmentsReportMapper;
    
    @Override
    public Long createAssessmentsReport(AssessmentsReportCreateReqVO createReqVO) {
        // 插入
        AssessmentsReportDO assessmentsReport = AssessmentsReportConvert.INSTANCE.convert(createReqVO);
        assessmentsReportMapper.insert(assessmentsReport);
        // 返回
        return assessmentsReport.getId();
    }
    
    @Override
    public void updateAssessmentsReport(AssessmentsReportUpdateReqVO updateReqVO) {
        // 校验存在
        validateAssessmentsReportExists(updateReqVO.getId());
        // 更新
        AssessmentsReportDO updateObj = AssessmentsReportConvert.INSTANCE.convert(updateReqVO);
        assessmentsReportMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteAssessmentsReport(Long id) {
        // 校验存在
        validateAssessmentsReportExists(id);
        // 删除
        assessmentsReportMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private AssessmentsReportDO validateAssessmentsReportExists(Long id) {
        AssessmentsReportDO result = assessmentsReportMapper.selectById(id);
        if (result == null) {
            throw exception(ASSESSMENTS_REPORT_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchAssessmentsReport(Set<Long> ids) {
        // 校验存在
        validateAssessmentsReportExists(ids);
        // 删除
        assessmentsReportMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<AssessmentsReportDO> validateAssessmentsReportExists(Set<Long> ids) {
        List<AssessmentsReportDO> resultList = assessmentsReportMapper
                .selectList(AssessmentsReportDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(AssessmentsReportDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    ASSESSMENTS_REPORT_NOT_EXISTS.getCode(),
                    ASSESSMENTS_REPORT_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public AssessmentsReportDO getAssessmentsReport(Long id) {
        return assessmentsReportMapper.selectById(id);
    }
    
    @Override
    public List<AssessmentsReportDO> getAssessmentsReportList(Collection<Long> ids) {
        return assessmentsReportMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<AssessmentsReportDO> getAssessmentsReportPage(AssessmentsReportPageReqVO pageReqVO) {
        return assessmentsReportMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<AssessmentsReportDO> getAssessmentsReportList(AssessmentsReportExportReqVO exportReqVO) {
        return assessmentsReportMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<AssessmentsReportDO> getAllAssessmentsReportList() {
        return assessmentsReportMapper.selectList(new AssessmentsReportExportReqVO());
    }
    
    @Override
    public List<AssessmentsReportDO> checkAndGetMonthReport() {
        LocalDateTime[] currentMonth = LocalDateTimeUtils.currentMonth(LocalDateTimeUtil.now());
        return assessmentsReportMapper.selectList(
                Wrappers.<AssessmentsReportDO>lambdaQuery()
                        .between(AssessmentsReportDO::getCreateTime, currentMonth[0], currentMonth[1])
                        .orderByDesc(AssessmentsReportDO::getCreateTime)
        );
    }
    
    @Override
    public Long createAssessmentsReport(AssessmentsReportDO reportDO) {
        assessmentsReportMapper.saveOrUpdateBatch(Collections.singleton(reportDO));
        return reportDO.getId();
    }
    
}

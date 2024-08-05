package com.sn.platform.module.risk.service.gradedcontrol;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlCreateReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlExportReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlPageReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.convert.gradedcontrol.GradedControlConvert;
import com.sn.platform.module.risk.dal.dataobject.gradedcontrol.GradedControlDO;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import com.sn.platform.module.risk.dal.mysql.assesstask.AssessTaskMapper;
import com.sn.platform.module.risk.dal.mysql.gradedcontrol.GradedControlMapper;
import com.sn.platform.module.risk.dal.mysql.report.ReportMapper;
import com.sn.platform.module.risk.dal.mysql.reportrisk.ReportRiskMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.GRADED_CONTROL_NOT_EXISTS;

/**
 * 风险分级管控 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class GradedControlServiceImpl implements GradedControlService {

    @Resource
    private GradedControlMapper gradedControlMapper;
    @Resource
    private AssessTaskMapper assessTaskMapper;
    @Resource
    private ReportMapper reportMapper;
    @Resource
    private ReportRiskMapper reportRiskMapper;

    @Override
    public Long createGradedControl(GradedControlCreateReqVO createReqVO) {
        // 插入
        GradedControlDO gradedControl = GradedControlConvert.INSTANCE.convert(createReqVO);
        gradedControlMapper.insert(gradedControl);
        // 返回
        return gradedControl.getId();
    }

    @Override
    public void updateGradedControl(GradedControlUpdateReqVO updateReqVO) {
        // 校验存在
        validateGradedControlExists(updateReqVO.getId());
        // 更新
        GradedControlDO updateObj = GradedControlConvert.INSTANCE.convert(updateReqVO);
        gradedControlMapper.updateById(updateObj);
    }

    @Override
    public void deleteGradedControl(Long id) {
        // 校验存在
        validateGradedControlExists(id);
        // 删除
        gradedControlMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private GradedControlDO validateGradedControlExists(Long id) {
        GradedControlDO result = gradedControlMapper.selectById(id);
        if (result == null) {
            throw exception(GRADED_CONTROL_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchGradedControl(Set<Long> ids) {
        // 校验存在
        validateGradedControlExists(ids);
        // 删除
        gradedControlMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<GradedControlDO> validateGradedControlExists(Set<Long> ids) {
        List<GradedControlDO> resultList = gradedControlMapper
            .selectList(GradedControlDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(GradedControlDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            GRADED_CONTROL_NOT_EXISTS.getCode(),
            GRADED_CONTROL_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public GradedControlDO getGradedControl(Long id) {
        return gradedControlMapper.selectById(id);
    }

    @Override
    public List<GradedControlDO> getGradedControlList(Collection<Long> ids) {
        return gradedControlMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<GradedControlDO> getGradedControlPage(GradedControlPageReqVO pageReqVO) {
        return gradedControlMapper.selectPage(pageReqVO);
    }

    @Override
    public List<GradedControlDO> getGradedControlList(GradedControlExportReqVO exportReqVO) {
        return gradedControlMapper.selectList(exportReqVO);
    }

    @Override
    public List<GradedControlDO> getAllGradedControlList() {
        return gradedControlMapper.selectList(new GradedControlExportReqVO());
    }

    @Override
    public List<RiskInfoRespVO> getInfoByExportId(ReportRiskPageReqVO pageVO) {
        //获取已发布的报告
        ReportDO reportDO = reportMapper.selectOne(new LambdaQueryWrapper<ReportDO>().eq(ReportDO::getPushState, 1));
        if(null != reportDO){
            pageVO.setReportId(reportDO.getId());
        }
        return reportRiskMapper.getRiskInfoPage(pageVO);
    }

}

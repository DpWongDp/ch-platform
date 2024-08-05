package com.sn.platform.module.risk.service.report;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import com.sn.platform.module.risk.controller.admin.report.vo.*;
import com.sn.platform.module.risk.convert.report.ReportConvert;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import com.sn.platform.module.risk.dal.mysql.report.ReportMapper;
import com.sn.platform.module.risk.enums.report.ReportStateEnum;
import com.sn.platform.module.risk.event.assesstask.AssessTaskEvent;
import com.sn.platform.module.risk.event.enums.RiskEventTypeEnum;
import com.sn.platform.module.risk.service.reportrisk.ReportRiskService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_CREATED_FAIL;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.REPORT_NOT_EXISTS;

/**
 * 风险评估报告 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ReportServiceImpl implements ReportService {

    @Resource
    private ReportMapper reportMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private ReportRiskService reportRiskService;
    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReport(ReportCreateReqVO createReqVO) {
        // 插入
        ReportDO report = ReportConvert.INSTANCE.convert(createReqVO);
        reportMapper.insert(report);
        // 插入与风险评估绑定关系
        reportRiskService.bindReportInfo(report.getId(), createReqVO.getAssessTaskList());

        //发起 BPM 流程
        CommonResult<String> processInstance = bpmInstanceBizApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(ProcessKeyEnum.RISK_YEAR_REPORT_FLOW.getKey())
                        .setBusinessKey(String.valueOf(report.getId())));
        if(processInstance.isError()){
            throw exception(PROCESS_INSTANCE_CREATED_FAIL);
        }

        //更新业务状态和流程id
        ReportDO reportDO = new ReportDO().setId(report.getId()).setInstanceId(processInstance.getData());
        reportMapper.updateById(reportDO);

        //推送至事件中心
        this.publishToEvent(reportDO);

        // 返回
        return report.getId();
    }

    @Override
    public void updateReport(ReportUpdateReqVO updateReqVO) {
        // 校验存在
        validateReportExists(updateReqVO.getId());
        // 更新
        ReportDO updateObj = ReportConvert.INSTANCE.convert(updateReqVO);
        reportMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pushReport(Long id) {
        // 校验存在
        validateReportExists(id);
        reportMapper.updateById(new ReportDO().setId(id).setPushState(1));

        //将其他的状态更新为未发布
        List<ReportDO> reports = reportMapper.selectList(new LambdaQueryWrapper<ReportDO>()
                .ne(ReportDO::getId, id).eq(ReportDO::getPushState, 1));
        reports.stream().forEach(e -> {
            e.setPushState(0);
            reportMapper.updateById(e);
        });
    }

    @Override
    public void deleteReport(Long id) {
        // 校验存在
        validateReportExists(id);
        // 删除
        reportMapper.deleteById(id);
    }

    private void validateReportExists(Long id) {
        if (reportMapper.selectById(id) == null) {
            throw exception(REPORT_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchReport(Set<Long> ids) {
        // 校验存在
        validateReportExists(ids);
        // 删除
        reportMapper.deleteBatchIds(ids);
    }

    private void validateReportExists(Set<Long> ids) {
        Set<Long> idResult = reportMapper
            .selectList(ReportDO::getId, ids)
            .stream()
            .map(ReportDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            REPORT_NOT_EXISTS.getCode(),
            REPORT_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ReportDO getReport(Long id) {
        return reportMapper.selectById(id);
    }

    @Override
    public List<ReportDO> getReportList(Collection<Long> ids) {
        return reportMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ReportDO> getReportPage(ReportPageReqVO pageReqVO) {
        return reportMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ReportDO> getReportList(ReportExportReqVO exportReqVO) {
        return reportMapper.selectList(exportReqVO);
    }

    @Override
    public void approveTask(ReportHandleReqVO reqVO) {
        CommonResult<TaskRespResultDTO> result = bpmTaskApi.approveResult(reqVO);
        result.checkError();

        //更新业务状态
        ReportDO report = reportMapper.selectById(reqVO.getBusinessId());
        ReportStateEnum reportState = ReportStateEnum.valueOf(report.getState());
        //更新业务状态
        if(ObjectUtil.isEmpty(reqVO.getResult()) || TaskResultEnum.APPROVE.getResult().equals(reqVO.getResult())){
            ReportDO reportDO = new ReportDO().setId(report.getId())
                    .setState(reportState.getApproveType().getCode());
            reportMapper.updateById(reportDO);

            //推送至事件中心
            this.publishToEvent(reportDO);
        }else if(TaskResultEnum.REJECT.getResult().equals(reqVO.getResult())){
            ReportDO reportDO = new ReportDO().setId(report.getId())
                    .setState(reportState.getRejectType().getCode());
            reportMapper.updateById(reportDO);

            //推送至事件中心
            this.publishToEvent(reportDO);
        }
    }

    /**
     * 事件推送方法
     * 对于风险评估任务而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publishToEvent(Object data) {
        // 推送事件
        AssessTaskEvent event = AssessTaskEvent.of(data);
        BeanUtil.copyProperties(data, event);
        event.setExtended(RiskEventTypeEnum.RISK_REPOST.getSource());
        eventPublisher.publishEvent(event);
    }
}

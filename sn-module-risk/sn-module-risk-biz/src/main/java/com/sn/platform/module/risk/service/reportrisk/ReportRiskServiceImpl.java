package com.sn.platform.module.risk.service.reportrisk;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskReqVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.UpdateSortReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskExportReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskSelectReqVO;
import com.sn.platform.module.risk.convert.reportrisk.ReportRiskConvert;
import com.sn.platform.module.risk.convert.riskinfo.RiskInfoConvert;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import com.sn.platform.module.risk.dal.mysql.reportrisk.ReportRiskMapper;
import com.sn.platform.module.risk.dal.mysql.riskinfo.RiskInfoMapper;
import com.sn.platform.module.risk.enums.riskinfo.RiskTypeEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.REPORT_RISK_NOT_EXISTS;

/**
 * 评估报告与清单绑定 Service 实现类
 *
 * @author 生产安全
 */
@Service
@Validated
public class ReportRiskServiceImpl implements ReportRiskService {

    @Resource
    private ReportRiskMapper reportRiskMapper;
    @Resource
    private RiskInfoMapper riskInfoMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bindReportInfo(Long reportId, List<AssessTaskReqVO> list) {
        //风险评估清单列表
        List<RiskInfoDO> riskInfoList = new ArrayList<>();
        //风险报告绑定关系列表
        List<ReportRiskDO> reportRiskList = new ArrayList<>();
        //清单计算工具
        riskCheckTool(list, riskInfoList);

        //绑定报告和清单关系
        for(RiskInfoDO li: riskInfoList){
            ReportRiskDO reportRiskDO = new ReportRiskDO();
            reportRiskDO.setReportId(reportId);
            reportRiskDO.setRiskId(li.getId());
            reportRiskDO.setRiskVersion(li.getVersion());
            reportRiskDO.setRiskType(li.getType());
            reportRiskList.add(reportRiskDO);
        }
        riskInfoMapper.insertBatch(riskInfoList);
        reportRiskMapper.insertBatch(reportRiskList);
    }

    /**
     * 校验比较工具，用于比较列表中的清单
     */
    private void riskCheckTool(List<AssessTaskReqVO> list,List<RiskInfoDO> riskInfoList){
        List<Long> assessTaskIds = list.stream().map(AssessTaskReqVO::getAssessTaskId).collect(Collectors.toList());
        //风险范围(最高版本+1,存入库)
        List<RiskSelectReqVO> rangeList = riskInfoMapper.findByAssessTaskIdAndType(assessTaskIds, RiskTypeEnum.RISK_RANGE.getKey());
        for(RiskSelectReqVO vo : rangeList){
            //最高版本+1
            RiskInfoDO rangeInfoDO = RiskInfoConvert.INSTANCE.convert(vo);
            rangeInfoDO.setVersion(vo.getMaxVersion() + 1);
            riskInfoList.add(rangeInfoDO);
        }
        //风险对象(最高版本+1,并关联范围,存入库)
        List<RiskSelectReqVO> objectList = riskInfoMapper.findByAssessTaskIdAndType(assessTaskIds, RiskTypeEnum.RISK_OBJECT.getKey());
        for(RiskSelectReqVO vo : objectList){
            //最高版本+1,并找到范围进行关联
            RiskInfoDO objectInfoDO = RiskInfoConvert.INSTANCE.convert(vo);
            objectInfoDO.setVersion(vo.getMaxVersion() + 1);
            RiskInfoDO newRangeInfoDO = riskInfoList.stream().filter(i -> objectInfoDO.getRangeId().equals(i.getId()))
                    .findFirst().orElse(null);
            if(null != newRangeInfoDO){
                objectInfoDO.setRangeVersion(newRangeInfoDO.getVersion());
                riskInfoList.add(objectInfoDO);
            }
        }
        //风险清单(版本数量=1直接版本+1,版本数量!=1比较值和版本,绑定关系后进行入库)
        List<RiskSelectReqVO> infoDO = riskInfoMapper.findByAssessTaskIdAndType(assessTaskIds, RiskTypeEnum.RISK.getKey());
        for(RiskSelectReqVO vo : infoDO){
            RiskInfoDO riskInfoDO;
            if(1 == vo.getTotal()){
                riskInfoDO = RiskInfoConvert.INSTANCE.convert(vo);
                riskInfoDO.setVersion(vo.getMaxVersion() + 1);
            }else {
                riskInfoDO = riskInfoMapper.getMaxFactor(assessTaskIds, vo.getId());
                riskInfoDO.setVersion(vo.getVersion() + 1);
            }
            //绑定关系
            RiskInfoDO rangeInfo = riskInfoList.stream().filter(i -> riskInfoDO.getRangeId().equals(i.getId()))
                    .findFirst().orElse(null);
            RiskInfoDO objectInfo = riskInfoList.stream().filter(i -> riskInfoDO.getObjectId().equals(i.getId()))
                    .findFirst().orElse(null);
            if(null != rangeInfo && null != objectInfo){
                riskInfoDO.setRangeVersion(rangeInfo.getVersion());
                riskInfoDO.setObjectVersion(objectInfo.getVersion());
                riskInfoList.add(riskInfoDO);
            }
        }
    }

    @Override
    public Long createReportRisk(ReportRiskCreateReqVO createReqVO) {
        // 插入
        ReportRiskDO reportRisk = ReportRiskConvert.INSTANCE.convert(createReqVO);
        reportRiskMapper.insert(reportRisk);
        // 返回
        return reportRisk.getId();
    }

    @Override
    public void updateReportRisk(ReportRiskUpdateReqVO updateReqVO) {
        // 校验存在
        validateReportRiskExists(updateReqVO.getId());
        // 更新
        ReportRiskDO updateObj = ReportRiskConvert.INSTANCE.convert(updateReqVO);
        reportRiskMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdate(List<UpdateSortReqVO> vos) {
        List<ReportRiskDO> taskRiskList = new ArrayList<>();
        for(UpdateSortReqVO vo: vos){
            ReportRiskDO taskRiskDO = new ReportRiskDO();
            taskRiskDO.setId(vo.getId());
            taskRiskDO.setIndexSort(vo.getIndexSort());
            taskRiskDO.setDescription(vo.getDescription());
            taskRiskList.add(taskRiskDO);
        }
        reportRiskMapper.updateBatch(taskRiskList);
    }

    @Override
    public void deleteReportRisk(Long id) {
        // 校验存在
        validateReportRiskExists(id);
        // 删除
        reportRiskMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ReportRiskDO validateReportRiskExists(Long id) {
        ReportRiskDO result = reportRiskMapper.selectById(id);
        if (result == null) {
            throw exception(REPORT_RISK_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchReportRisk(Set<Long> ids) {
        // 校验存在
        validateReportRiskExists(ids);
        // 删除
        reportRiskMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ReportRiskDO> validateReportRiskExists(Set<Long> ids) {
        List<ReportRiskDO> resultList = reportRiskMapper
            .selectList(ReportRiskDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(ReportRiskDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            REPORT_RISK_NOT_EXISTS.getCode(),
            REPORT_RISK_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ReportRiskDO getReportRisk(Long id) {
        return reportRiskMapper.selectById(id);
    }

    @Override
    public List<ReportRiskDO> getReportRiskList(Collection<Long> ids) {
        return reportRiskMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ReportRiskDO> getReportRiskPage(ReportRiskPageReqVO pageReqVO) {
        return reportRiskMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PageResult<RiskInfoRespVO> getRiskInfoPage(ReportRiskPageReqVO pageReqVO) {
        Page<ReportRiskPageReqVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<RiskInfoRespVO> iPage = reportRiskMapper.getRiskInfoPage(page, pageReqVO);
        //一键排序进行序号保存
        if(ObjectUtil.isNotEmpty(pageReqVO.getIsSort()) && pageReqVO.getIsSort()){
            List<RiskInfoRespVO> records = reportRiskMapper.getRiskInfoPage(pageReqVO);
            for (int i = 0 ; i < records.size(); i++){
                reportRiskMapper.updateById(new ReportRiskDO().setId(records.get(i).getReportRiskId())
                        .setIndexSort(i));
            }
        }
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<RiskInfoRespVO> getReportRiskList(ReportRiskPageReqVO pageVO) {
        return reportRiskMapper.getRiskInfoPage(pageVO);
    }

    @Override
    public List<ReportRiskDO> getAllReportRiskList() {
        return reportRiskMapper.selectList(new ReportRiskExportReqVO());
    }

}

package com.sn.platform.module.risk.service.riskinfo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.*;
import com.sn.platform.module.risk.convert.riskinfo.RiskInfoConvert;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import com.sn.platform.module.risk.dal.mysql.assessmentmethodlevel.AssessmentMethodLevelMapper;
import com.sn.platform.module.risk.dal.mysql.assessmentmethodscore.AssessmentMethodScoreMapper;
import com.sn.platform.module.risk.dal.mysql.assesstaskrisk.AssessTaskRiskMapper;
import com.sn.platform.module.risk.dal.mysql.reportrisk.ReportRiskMapper;
import com.sn.platform.module.risk.dal.mysql.riskinfo.RiskInfoMapper;
import com.sn.platform.module.risk.enums.DictTypeConstants;
import com.sn.platform.module.risk.enums.riskinfo.RiskTypeEnum;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INFO_NOT_EXISTS;

/**
 * 安全风险管理-风险清单 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class RiskInfoServiceImpl implements RiskInfoService {

    @Resource
    private RiskInfoMapper infoMapper;
    @Resource
    private AssessTaskRiskMapper assessTaskRiskMapper;
    @Resource
    private ReportRiskMapper reportRiskMapper;
    @Resource
    private DeptApi deptApi;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AssessmentMethodScoreMapper assessmentMethodScoreMapper;
    @Resource
    private AssessmentMethodLevelMapper assessmentMethodLevelMapper;

    @Override
    public Long createInfo(RiskInfoCreateReqVO createReqVO) {
        // 插入
        RiskInfoDO info = RiskInfoConvert.INSTANCE.convert(createReqVO);
        infoMapper.insert(info);

        // 返回
        return info.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBindAssessTask(RiskInfoCreateReqVO createReqVO) {
        // 插入
        RiskInfoDO info = RiskInfoConvert.INSTANCE.convert(createReqVO);
        infoMapper.insert(info);

        //绑定评估信息
        AssessTaskRiskDO assessTaskRisk = new AssessTaskRiskDO();
        assessTaskRisk.setAssessTaskId(createReqVO.getAssessTaskId());
        assessTaskRisk.setRiskId(info.getId());
        assessTaskRisk.setRiskVersion(info.getVersion());
        assessTaskRisk.setRiskType(info.getType());
        assessTaskRisk.setBasics(0);
        assessTaskRiskMapper.insert(assessTaskRisk);

        // 返回
        return info.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBindReportTask(RiskInfoCreateReqVO createReqVO) {
        // 插入
        RiskInfoDO info = RiskInfoConvert.INSTANCE.convert(createReqVO);
        infoMapper.insert(info);

        //绑定评估信息
        ReportRiskDO taskRisk = new ReportRiskDO();
        taskRisk.setReportId(createReqVO.getRepostTaskId());
        taskRisk.setRiskId(info.getId());
        taskRisk.setRiskVersion(info.getVersion());
        taskRisk.setRiskType(info.getType());
        taskRisk.setBasics(0);
        reportRiskMapper.insert(taskRisk);

        // 返回
        return info.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInfo(RiskInfoUpdateReqVO updateReqVO) {
        // 校验存在
        validateInfoExists(updateReqVO.getId(), updateReqVO.getVersion());
        // 更新
        RiskInfoDO updateObj = RiskInfoConvert.INSTANCE.convert(updateReqVO);
        infoMapper.update(updateObj, new LambdaQueryWrapper<RiskInfoDO>()
                .eq(RiskInfoDO::getId, updateObj.getId()).eq(RiskInfoDO::getVersion, updateObj.getVersion()));

        //更新评估任务状态为已修改
        reportRiskMapper.update(new ReportRiskDO()
                .setUpdated(1),new LambdaQueryWrapper<ReportRiskDO>().eq(ReportRiskDO::getRiskId,
                updateObj.getId()).eq(ReportRiskDO::getRiskVersion, updateObj.getVersion()));
        assessTaskRiskMapper.update(new AssessTaskRiskDO()
                .setUpdated(1),new LambdaQueryWrapper<AssessTaskRiskDO>().eq(AssessTaskRiskDO::getRiskId,
                updateObj.getId()).eq(AssessTaskRiskDO::getRiskVersion, updateObj.getVersion()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteInfo(Long id, Integer version) {
        // 校验存在
        validateInfoExists(id, version);
        
        // 2024年4月11日: 存在关联关系的，不能进行删除
        boolean exists = infoMapper.exists(
                Wrappers.<RiskInfoDO>lambdaQuery()
                        .and(param -> param.eq(RiskInfoDO::getRangeId, id).eq(RiskInfoDO::getRangeVersion, version))
                        .or()
                        .and(param -> param.eq(RiskInfoDO::getObjectId, id).eq(RiskInfoDO::getObjectVersion, version))
        );
        if (exists) {
            throw ServiceExceptionUtil.exception("风险清单已引用当前数据，请解绑后操作");
        }
        
        // 删除
        infoMapper.delete(new LambdaQueryWrapper<RiskInfoDO>()
                .eq(RiskInfoDO::getId, id).eq(RiskInfoDO::getVersion, version));
        // 关联关系一起删除
        reportRiskMapper.delete(new LambdaQueryWrapper<ReportRiskDO>()
                .eq(ReportRiskDO::getRiskId, id).eq(ReportRiskDO::getRiskVersion, version));
        assessTaskRiskMapper.delete(new LambdaQueryWrapper<AssessTaskRiskDO>()
                .eq(AssessTaskRiskDO::getRiskId, id).eq(AssessTaskRiskDO::getRiskVersion, version));
    }

    private void validateInfoExists(Long id, Integer version) {
        if (infoMapper.selectOne(new LambdaQueryWrapper<RiskInfoDO>()
                .eq(RiskInfoDO::getId, id).eq(RiskInfoDO::getVersion, version)) == null) {
            throw exception(INFO_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchInfo(Set<Long> ids) {
        // 校验存在
        validateInfoExists(ids);
        // 删除
        infoMapper.deleteBatchIds(ids);
    }

    private void validateInfoExists(Set<Long> ids) {
        Set<Long> idResult = infoMapper
            .selectList(RiskInfoDO::getId, ids)
            .stream()
            .map(RiskInfoDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            INFO_NOT_EXISTS.getCode(),
            INFO_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public RiskInfoDO getInfo(Long id,Integer version) {
        return infoMapper.selectOne(new LambdaQueryWrapper<RiskInfoDO>()
                .eq(RiskInfoDO::getId, id).eq(RiskInfoDO::getVersion, version));
    }

    @Override
    public PageResult<RiskInfoDO> getInfoPage(RiskInfoPageReqVO pageReqVO) {
        return infoMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<RiskInfoDO> getReportInfoPage(RiskInfoPageReqVO pageReqVO) {
        Page<RiskInfoDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<RiskInfoDO> iPage = infoMapper.getReportInfoPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<RiskInfoDO> getInfoList(RiskInfoExportReqVO exportReqVO) {
        return infoMapper.selectList(exportReqVO);
    }

    @Override
    public List<RiskInfoRespVO> getAllRangeInfo() {
        return infoMapper.getAllRangeInfo();
    }

    @Override
    public RiskInfoCountVO getRiskInfoCount(Integer rangeType) {
        RiskInfoCountVO vo = new RiskInfoCountVO();
        vo.setRiskRangeTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK_RANGE.getKey())
                        .setRangeType(rangeType)));
        vo.setRiskObjectTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK_OBJECT.getKey())
                        .setRangeType(rangeType)));

        //不可接受
        BigDecimal noRisk = new BigDecimal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setNoRisk(0).setRangeType(rangeType)));
        //可接受
        BigDecimal risk = new BigDecimal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setNoRisk(1).setRangeType(rangeType)));
        BigDecimal riskTotal = noRisk.add(risk);
        vo.setRiskAcceptTotal(risk.longValue());
        vo.setRiskRejectTotal(noRisk.longValue());
        vo.setAcceptPercent(riskTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : noRisk.divide(riskTotal, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        return vo;
    }

    @Override
    public RiskLevelCountVO getRiskLevelCount(Integer rangeType) {
        RiskLevelCountVO vo =new RiskLevelCountVO();
        vo.setTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRangeType(rangeType)));
        vo.setOneLevelTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRiskLevel(1).setRangeType(rangeType)));
        vo.setTwoLevelTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRiskLevel(2).setRangeType(rangeType)));
        vo.setThreeLevelTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRiskLevel(3).setRangeType(rangeType)));
        vo.setFourLevelTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRiskLevel(4).setRangeType(rangeType)));
        vo.setFiveLevelTotal(infoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                        .setRiskLevel(5).setRangeType(rangeType)));
        return vo;
    }

    @Override
    public List<RiskRangeCountVO> getRiskRangeCount(Integer rangeType) {
        return infoMapper.getRiskRangeCount(rangeType);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void refreshInitData() {
        List<RiskInfoDO> riskInfoList = infoMapper.selectList();
        List<AssessmentMethodScoreDO> kenengxing = assessmentMethodScoreMapper.selectList(new LambdaQueryWrapper<AssessmentMethodScoreDO>()
                .eq(AssessmentMethodScoreDO::getType, "可能性(L)"));
        List<AssessmentMethodScoreDO> baolu = assessmentMethodScoreMapper.selectList(new LambdaQueryWrapper<AssessmentMethodScoreDO>()
                .eq(AssessmentMethodScoreDO::getType, "暴露频率(E)"));
        List<AssessmentMethodScoreDO> yanzhong = assessmentMethodScoreMapper.selectList(new LambdaQueryWrapper<AssessmentMethodScoreDO>()
                .eq(AssessmentMethodScoreDO::getType, "严重度(C)"));
        List<AssessmentMethodLevelDO> levelList = assessmentMethodLevelMapper.selectList(new LambdaQueryWrapper<>());
        for(RiskInfoDO list: riskInfoList){
            //更新部门id
            if(StringUtils.hasText(list.getDeptName())){
                StringBuilder deptIds = new StringBuilder();
                String[] names = list.getDeptName().split(",");
                for(String name: names){
                    CommonResult<DeptRespDTO> dept = deptApi.getByName(name);
                    DeptRespDTO checkedData = dept.getCheckedData();
                    deptIds.append(checkedData.getId()).append(",");
                }
                list.setDeptId(StringUtils.hasText(deptIds.toString()) ? deptIds.toString().substring(0, deptIds.toString().length() - 1)
                        : null);
                infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                        .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
            }
            //替换字典
            if(StringUtils.hasText(list.getDetailHarm())){
                StringBuilder dictIds = new StringBuilder();
                String[] dicts = list.getDetailHarm().split(",");
                for (String dict: dicts){
                    CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(new DictDataReqDTO()
                            .setDictType(DictTypeConstants.KNOWL_INCIDENT_TYPE));
                    List<DictDataRespDTO> dictDataList = dictList.getCheckedData();
                    for(DictDataRespDTO dto: dictDataList){
                        if(dict.equals(dto.getLabel())){
                            dictIds.append(dto.getValue()).append(",");
                        }
                    }
                }
                if(StringUtils.hasText(dictIds.toString())){
                    list.setDetailHarm(StringUtils.hasText(dictIds.toString()) ? dictIds.toString().substring(0, dictIds.toString().length() - 1)
                            : null);
                    infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                            .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                }

            }
            //更新LEC数值描述
            if(!StringUtils.hasText(list.getDetailMayRemark()) && null != list.getDetailMay()){
                for(AssessmentMethodScoreDO li: kenengxing){
                    if(li.getScore().compareTo(list.getDetailMay()) == 0){
                        list.setDetailMayRemark(li.getText());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                }
            }
            if(!StringUtils.hasText(list.getDetailExposeRemark()) && null != list.getDetailExpose()){
                for(AssessmentMethodScoreDO li: baolu){
                    if(li.getScore().compareTo(list.getDetailExpose()) == 0){
                        list.setDetailExposeRemark(li.getText());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                }
            }
            if(!StringUtils.hasText(list.getDetailLossRemark()) && null != list.getDetailLoss()){
                for(AssessmentMethodScoreDO li: yanzhong){
                    if(li.getScore().compareTo(list.getDetailLoss()) == 0){
                        list.setDetailLossRemark(li.getText());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                }
            }
            if(!StringUtils.hasText(list.getDetailFactorRemark()) && null != list.getDetailFactor()){
                for(AssessmentMethodLevelDO li: levelList){
                    if(list.getRiskLevel() == 1 && "一级".equals(li.getLevel())){
                        list.setDetailFactorRemark(li.getDegree());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                    if(list.getRiskLevel() == 2 && "二级".equals(li.getLevel())){
                        list.setDetailFactorRemark(li.getDegree());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                    if(list.getRiskLevel() == 3 && "三级".equals(li.getLevel())){
                        list.setDetailFactorRemark(li.getDegree());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                    if(list.getRiskLevel() == 4 && "四级".equals(li.getLevel())){
                        list.setDetailFactorRemark(li.getDegree());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                    if(list.getRiskLevel() == 5 && "五级".equals(li.getLevel())){
                        list.setDetailFactorRemark(li.getDegree());
                        infoMapper.update(list, new LambdaQueryWrapper<RiskInfoDO>()
                                .eq(RiskInfoDO::getId, list.getId()).eq(RiskInfoDO::getVersion, list.getVersion()));
                        break;
                    }
                }
            }

        }
    }
}

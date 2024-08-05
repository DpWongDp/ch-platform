package com.sn.platform.module.risk.service.inspectplan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.StrFormatter;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.convert.inspectplan.InspectPlanConvert;
import com.sn.platform.module.risk.convert.inspectplanbind.InspectPlanBindConvert;
import com.sn.platform.module.risk.convert.inspectrecord.InspectRecordConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.dal.mysql.inspectplan.InspectPlanMapper;
import com.sn.platform.module.risk.enums.inspectplan.InspectPlanPeriodEnum;
import com.sn.platform.module.risk.enums.inspectsignin.InspectSignInTypeEnum;
import com.sn.platform.module.risk.service.inspectplanbind.InspectPlanBindService;
import com.sn.platform.module.risk.service.inspectplanjob.InspectPlanJobService;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
import com.sn.platform.module.risk.service.inspectsignin.InspectSignInService;
import com.sn.platform.module.risk.service.notify.NotifyMessageService;
import com.sn.platform.module.risk.service.project.CheckProjectService;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import com.sn.platform.module.risk.util.RiskCronUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.*;

/**
 * 安全检查计划 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
@Slf4j
public class InspectPlanServiceImpl extends ServiceImpl<InspectPlanMapper, InspectPlanDO> implements InspectPlanService {
    
    @Resource
    private InspectPlanMapper inspectPlanMapper;
    @Resource
    private InspectPlanBindService inspectPlanBindService;
    @Resource
    private CheckProjectService projectService;
    @Resource
    @Lazy
    private InspectRecordService inspectRecordService;
    @Resource
    private InspectPlanJobService planJobService;
    @Resource
    private InspectSignInService signInService;
    @Resource
    private InspectRecordProjectBindService recordProjectBindService;
    @Resource
    private NotifyMessageService notifyMessageService;
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long createInspectPlan(InspectPlanCreateReqVO createReqVO) {
        // 插入
        InspectPlanDO inspectPlan = InspectPlanConvert.INSTANCE.convert(createReqVO);
        
        // 将生成检查记录的日期转换成 cron 表达式
        Integer periodType = inspectPlan.getPeriodType();
        InspectPlanPeriodEnum periodEnum = InspectPlanPeriodEnum.valueOf(periodType);
        LocalTime executeTime = Optional.ofNullable(createReqVO.getExecuteTime())
                .orElse(LocalTime.now(ZoneId.of("Asia/Shanghai")));
        // 通过控制频率，日期，执行时间来生成 corn 表达式
        String realTimeCorn = RiskCronUtil.getCron(inspectPlan.getPeriodDate(), periodEnum,
                executeTime.getHour(), executeTime.getMinute());
        inspectPlan.setCorn(realTimeCorn);
        // 检查频率
        inspectPlan.setInspectRate(generateInspectRate(periodEnum));
        inspectPlanMapper.insert(inspectPlan);
        
        // 插入绑定关系
        Collection<Long> projectIds = createReqVO.getProjectIds();
        if (CollUtil.isEmpty(projectIds)) {
            throw exception(INSPECT_PLAN_PROJECT_NOT_EMPTY);
        }
        projectIds.forEach(id -> {
            CheckProjectDO checkProject = projectService.getCheckProject(id);
            if (ObjectUtil.isNull(checkProject)) {
                log.warn("{} : [{}]", CHECK_PROJECT_NOT_EXISTS.getMsg(), id);
                throw exception(CHECK_PROJECT_NOT_EXISTS);
            }
            InspectPlanBindCreateReqVO planBindCreateReqVO = InspectPlanBindConvert.INSTANCE.convert(inspectPlan, checkProject);
            inspectPlanBindService.createInspectPlanBind(planBindCreateReqVO);
        });
        
        // 返回
        return inspectPlan.getId();
    }
    
    /**
     * 生成检查频率
     *
     * @param periodEnum 循环周期(1按周，2按月，3立即)
     * @return 频率
     */
    private String generateInspectRate(InspectPlanPeriodEnum periodEnum) {
        if (InspectPlanPeriodEnum.WEEK.equals(periodEnum)) {
            return "每周";
        } else if (InspectPlanPeriodEnum.MONTH.equals(periodEnum)) {
            return "每月";
        }
        return "立即执行";
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateInspectPlan(InspectPlanUpdateReqVO updateReqVO) {
        // 校验存在
        InspectPlanDO inspectPlan = validateInspectPlanExists(updateReqVO.getId());
        // 如果有更新检查频率
        if (ObjectUtil.isAllNotEmpty(updateReqVO.getPeriodType(), updateReqVO.getPeriodDate(), updateReqVO.getExecuteTime())) {
            // 将生成检查记录的日期转换成 cron 表达式
            Integer periodType = updateReqVO.getPeriodType();
            LocalTime executeTime = Optional.ofNullable(updateReqVO.getExecuteTime())
                    .orElse(LocalTime.now(ZoneId.of("Asia/Shanghai")));
            InspectPlanPeriodEnum periodEnum = InspectPlanPeriodEnum.valueOf(periodType);
            // 通过控制频率，日期，执行时间来生成 corn 表达式
            String corn = RiskCronUtil.getCron(
                    updateReqVO.getPeriodDate(), periodEnum, executeTime.getHour(), executeTime.getMinute());
            inspectPlan.setCorn(corn);
            // 检查频率
            inspectPlan.setInspectRate(generateInspectRate(periodEnum));
        }
        
        // 更新
        InspectPlanDO updateObj = InspectPlanConvert.INSTANCE.convert(updateReqVO);
        // 删除关系
        inspectPlanBindService.deleteBatchInspectPlanBindByPlanId(updateObj.getId());
        
        // 插入绑定关系
        List<Long> updateProjectIds = updateReqVO.getProjectIds();
        if (CollUtil.isEmpty(updateProjectIds)) {
            throw exception(INSPECT_PLAN_PROJECT_NOT_EXISTS);
        }
        updateProjectIds.forEach(id -> {
            CheckProjectDO checkProject = projectService.getCheckProject(id);
            if (ObjectUtil.isNull(checkProject)) {
                throw exception(CHECK_PROJECT_NOT_EXISTS);
            }
            InspectPlanBindCreateReqVO planBindCreateReqVO = InspectPlanBindConvert.INSTANCE.convert(updateObj, checkProject);
            inspectPlanBindService.createInspectPlanBind(planBindCreateReqVO);
        });
        
        inspectPlanMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteInspectPlan(Long id) {
        // 校验存在
        validateInspectPlanExists(id);
        // 删除关系
        inspectPlanBindService.deleteBatchInspectPlanBindByPlanId(id);
        // 删除
        inspectPlanMapper.deleteById(id);
    }
    
    private InspectPlanDO validateInspectPlanExists(Long id) {
        InspectPlanDO inspectPlanDO = inspectPlanMapper.selectById(id);
        if (inspectPlanDO == null) {
            throw exception(INSPECT_PLAN_NOT_EXISTS);
        }
        return inspectPlanDO;
    }
    
    @Override
    public void deleteBatchInspectPlan(Set<Long> ids) {
        // 校验存在
        validateInspectPlanExists(ids);
        // 删除
        inspectPlanMapper.deleteBatchIds(ids);
    }
    
    private void validateInspectPlanExists(Set<Long> ids) {
        Set<Long> idResult = inspectPlanMapper
                .selectList(InspectPlanDO::getId, ids)
                .stream()
                .map(InspectPlanDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_PLAN_NOT_EXISTS.getCode(),
                    INSPECT_PLAN_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }
    
    @Override
    public InspectPlanDO getInspectPlan(Long id) {
        return inspectPlanMapper.selectById(id);
    }
    
    @Override
    public List<InspectPlanDO> getInspectPlanList(Collection<Long> ids) {
        return inspectPlanMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<InspectPlanDO> getInspectPlanPage(InspectPlanPageReqVO pageReqVO) {
        return inspectPlanMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<InspectPlanDO> getInspectPlanList(InspectPlanExportReqVO exportReqVO) {
        return inspectPlanMapper.selectList(exportReqVO);
    }
    
    @Override
    public Boolean enabledInspectPlan(Long id) {
        // ——检查日期前3天，【3.2.3检查记录】+1（状态默认为“未检查）
        // ——检查日期前3天，组长及检查人员_【3.2.4我的检查记录】自动+1（状态默认为“未检查）
        // ——检查日期前3天、进行APP推送。推送内容：“3天后将进行[检查名称]，请知悉”、“明天将进行[检查名称]，请知悉”
        InspectPlanDO inspectPlanDO = inspectPlanMapper.selectById(id);
        if (ObjectUtil.isNull(inspectPlanDO)) {
            log.error("{}: [{}]", INSPECT_PLAN_NOT_EXISTS.getMsg(), id);
            throw exception(INSPECT_PLAN_NOT_EXISTS);
        }
        //  设置启用状态
        inspectPlanDO.setEnabled((byte) 1);
        inspectPlanMapper.updateById(inspectPlanDO);
        InspectPlanPeriodEnum periodEnum = InspectPlanPeriodEnum.valueOf(inspectPlanDO.getPeriodType());

        if (InspectPlanPeriodEnum.RIGHT_NOW.equals(periodEnum)) {
            // 立即创建的任务执行时间为当天
            createInspectRecord(inspectPlanDO);
            return true;
        }
        
        // 不是立即执行的任务，创建定时任务表
        InspectPlanJobCreateReqVO inspectPlanJobCreateReqVO = new InspectPlanJobCreateReqVO();
        inspectPlanJobCreateReqVO.setPlanId(inspectPlanDO.getId());
        inspectPlanJobCreateReqVO.setState(0);
        inspectPlanJobCreateReqVO.setCreateTime(LocalDateTimeUtils.now());
        planJobService.createInspectPlanJob(inspectPlanJobCreateReqVO);

        return true;
    }
    
    /**
     * 创建安全检查记录
     */
    private void createInspectRecord(InspectPlanDO inspectPlanDO) {
        InspectRecordCreateReqVO recordCreateReqVO = InspectRecordConvert.INSTANCE.convert(inspectPlanDO);
        
        // 创建签到表
        Long inspectRecordId = inspectRecordService.createInspectRecord(recordCreateReqVO);
        InspectRecordDO recordDO = inspectRecordService.getInspectRecord(inspectRecordId);
        bindingInspectorSignInRelationship(recordDO);
        
        // 2024年4月1日: 将原有的安全检查记录跟检查项目的关系绑定，使用新建的关系进行绑定并保存
        // 获取绑定关系
        List<InspectPlanBindDO> inspectPlanBindDOS = inspectPlanBindService.getBaseMapper().selectList(
                Wrappers.<InspectPlanBindDO>lambdaQuery()
                        .eq(InspectPlanBindDO::getPlanId, recordDO.getPlanId())
        );
        
        // 创建安全检查项目跟安全检查记录的关系
        if (CollUtil.isEmpty(inspectPlanBindDOS)) {
            log.warn("绑定关系获取失败, recordId: [{}], planId: [{}]", recordDO.getId(), recordDO.getPlanId());
            throw exception(StrFormatter.format("PlanId:{} 绑定关系获取失败", recordDO.getPlanId()));
        }
        // 绑定对应的关系
        inspectPlanBindDOS.parallelStream()
                .map(planBindDO -> {
                    InspectRecordProjectBindCreateReqVO bindCreateReqVO = new InspectRecordProjectBindCreateReqVO();
                    BeanUtils.copyProperties(planBindDO, bindCreateReqVO);
                    bindCreateReqVO.setInspectRecordId(recordDO.getId());
                    bindCreateReqVO.setInspectRecordName(recordDO.getInspectName());
                    CheckProjectDO checkProject = projectService.getCheckProject(planBindDO.getProjectId());
                    bindCreateReqVO.setStandard(checkProject.getStandard());
                    bindCreateReqVO.setInspectBasis(checkProject.getInspectBasis());
                    return bindCreateReqVO;
                })
                .forEach(recordProjectBindService::createInspectRecordProjectBind);
        
        // 发送站内信
        notifyMessageService.sendInspectRecordMessage(recordDO.getPlanId(), recordDO.getInspectName());
    }
    
    /**
     * 创建检查人员签到关系表
     */
    private void bindingInspectorSignInRelationship(InspectRecordDO inspectRecord) {
        String originalId = inspectRecord.getInspectorId();
        String[] ids = originalId.split(",");
        String originalName = inspectRecord.getInspectorName();
        String[] names = originalName.split(",");
        if (ArrayUtil.hasEmpty(ids, names) || ids.length != names.length) {
            log.error("检察人员ID和名称长度不对应: [{}]", JSONUtil.toJsonStr(inspectRecord));
            throw ServiceExceptionUtil.exception("检察人员ID和名称长度不对应");
        }
        for (int i = 0; i < ids.length; i++) {
            InspectSignInCreateReqVO signInCreateReqVO = new InspectSignInCreateReqVO();
            signInCreateReqVO.setRecordId(inspectRecord.getId());
            signInCreateReqVO.setRecordName(inspectRecord.getInspectName());
            signInCreateReqVO.setInspectorId(ids[i]);
            signInCreateReqVO.setInspectorName(names[i]);
            signInCreateReqVO.setType(InspectSignInTypeEnum.unregistered.ordinal());
            signInService.createInspectSignIn(signInCreateReqVO);
        }
    }
    
    @Override
    public Boolean disableInspectPlan(Long id) {
        // 状态停用时：
        // ——停止推送
        // ——组长及检查人员_【3.2.4我的检查记录】：不再自动新增记录
        InspectPlanDO inspectPlanDO = inspectPlanMapper.selectById(id);
        if (ObjectUtil.isNull(inspectPlanDO)) {
            log.error("{}: [{}]", INSPECT_PLAN_NOT_EXISTS.getMsg(), id);
            throw exception(INSPECT_PLAN_NOT_EXISTS);
        }
        //  设置禁用状态
        inspectPlanDO.setEnabled((byte) 0);
        inspectPlanMapper.updateById(inspectPlanDO);
        
        //  组长及检查人员_【3.2.4我的检查记录】：不再自动新增记录
        Set<Long> ids = planJobService
                .getInspectPlanJobList(new InspectPlanJobExportReqVO().setPlanId(id))
                .stream()
                .map(InspectPlanJobDO::getId)
                .collect(Collectors.toSet());
        planJobService.deleteBatchInspectPlanJob(ids);
        return true;
    }
    
}

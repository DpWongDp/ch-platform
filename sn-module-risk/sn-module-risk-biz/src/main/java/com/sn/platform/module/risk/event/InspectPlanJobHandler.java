package com.sn.platform.module.risk.event;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.ferry.enums.ferry.NetworkModeConstants;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.convert.inspectrecord.InspectRecordConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.enums.inspectsignin.InspectSignInTypeEnum;
import com.sn.platform.module.risk.service.inspectplan.InspectPlanService;
import com.sn.platform.module.risk.service.inspectplanjob.InspectPlanJobService;
import com.sn.platform.module.risk.service.inspectplantask.InspectPlanTaskService;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import com.sn.platform.module.risk.service.inspectsignin.InspectSignInService;
import com.sn.platform.module.risk.service.notify.NotifyMessageServiceImpl;
import com.sn.platform.module.risk.util.RiskCronUtil;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * <h1>检查计划任务服务处理器</h1>
 * @author laona
 * @since 2023/11/7
 */
@Slf4j
@Component
@SuppressWarnings("unused")
@ConditionalOnProperty(value = "network.mode", havingValue = NetworkModeConstants.LAN, matchIfMissing = true)
public class InspectPlanJobHandler {

    @Resource
    private InspectPlanTaskService planTaskService;
    @Resource
    private InspectPlanService planService;
    @Resource
    private InspectPlanJobService planJobService;
    @Resource
    private InspectRecordService inspectRecordService;
    @Resource
    private InspectSignInService signInService;
    @Resource
    private NotifyMessageServiceImpl notifyMessageService;
    
    
    /**
     * 生成当天需要处理的生成检查记录的定时任务
     */
    @XxlJob("generateInspectPlanJobHandler")
    public void generateInspectPlanJobHandler() {
        List<InspectPlanJobDO> inspectPlanJobList = planJobService.getBaseMapper().selectList();
        inspectPlanJobList.forEach(job -> {
            InspectPlanDO currentPlanDO = planService.getInspectPlan(job.getPlanId());
            if (ObjectUtil.isNull(currentPlanDO) || currentPlanDO.getEnabled() == 0) {
                log.warn("当前任务:[{}] 已经禁用，停止生成，并移除定时任务。", job.getPlanId());
                planJobService.deleteInspectPlanJob(job.getId());
                return;
            }
            if (log.isDebugEnabled()) {
                log.info("正在执行job: [{}], planId: [{}]", job.getId(), job.getPlanId());
            }
            String corn = currentPlanDO.getCorn();
            if (StrUtil.isBlankIfStr(corn)) {
                log.info(" cron 为空，不执行: [{}]", JSONObject.toJSON(currentPlanDO));
                planJobService.deleteInspectPlanJob(currentPlanDO.getId());
                return;
            }
            CronPattern cronPattern = CronPattern.of(corn);
            Date currentDate = new Date();
            Date nextDateAfter = RiskCronUtil.nextDateAfter(cronPattern, currentDate, false);
            
            // 判断能否执行
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(nextDateAfter);
            calendar.add(Calendar.DATE, -3);
            
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmm");
            // 当前时间
            long currentDateNum = Long.parseLong(simpleDateFormat.format(currentDate));
            // 下次执行时间提前三天的时间
            long nextDateSub3Day = Long.parseLong(simpleDateFormat.format(calendar.getTime()));
            
            // 是否为同一天
            if (nextDateSub3Day > currentDateNum) {
                if (log.isDebugEnabled()) {
                    log.warn("[generateInspectPlanJobHandler] 当前记录:[{}]-[{}]暂时不需要执行, 预期生成：[{}]。",
                            currentPlanDO.getId(), currentPlanDO.getName(), nextDateSub3Day);
                }
                return;
            }

            int year = DateUtil.year(nextDateAfter);
            int month = DateUtil.month(nextDateAfter);
            int dayOfMonth = DateUtil.dayOfMonth(nextDateAfter);

            Long planId = job.getPlanId();
            boolean exists = planTaskService.getBaseMapper().exists(
                    Wrappers.<InspectPlanTaskDO>lambdaQuery()
                            .eq(InspectPlanTaskDO::getPlanId, planId)
                            .eq(InspectPlanTaskDO::getYearNum, year)
                            .eq(InspectPlanTaskDO::getMonthNum, month)
                            .eq(InspectPlanTaskDO::getDayNum, dayOfMonth)
            );
            // 已经产生数据，无需处理
            if (exists) {
                log.warn("当前安全检查任务 [{}] 已经生成记录", planId);
                return;
            }
            
            // 生成检查记录
            Long recordId = createInspectRecord(currentPlanDO);
            InspectPlanTaskCreateReqVO planTaskCreateReqVO = new InspectPlanTaskCreateReqVO();
            planTaskCreateReqVO.setPlanId(planId);
            planTaskCreateReqVO.setHourNum(DateUtil.hour(nextDateAfter, true));
            planTaskCreateReqVO.setMinuteNum(DateUtil.minute(nextDateAfter));
            planTaskCreateReqVO.setDayNum(dayOfMonth);
            planTaskCreateReqVO.setMonthNum(month);
            planTaskCreateReqVO.setYearNum(year);
            planTaskCreateReqVO.setJobId(job.getId());
            planTaskCreateReqVO.setPlanId(job.getPlanId());
            planTaskCreateReqVO.setState(1);
            planTaskCreateReqVO.setRecordId(String.valueOf(recordId));
            planTaskCreateReqVO.setCreateTime(LocalDateTimeUtils.now());
            planTaskService.createInspectPlanTask(planTaskCreateReqVO);
        });
    }

    private Long createInspectRecord(InspectPlanDO inspectPlanDO) {
        InspectRecordCreateReqVO recordCreateReqVO = InspectRecordConvert.INSTANCE.convert(inspectPlanDO);
        // 2024年4月12日: 当前的安全检查日期更改为实际检查日期
        // recordCreateReqVO.setInspectDate(nextTimeDate);
        Long recordId = inspectRecordService.createInspectRecord(recordCreateReqVO);
        
        InspectRecordDO recordDO = inspectRecordService.getInspectRecord(recordId);
        // 检查检察人员签名信息绑定
        if (StrUtil.isNotBlank(recordDO.getInspectorId())) {
            bindingInspectorSignInRelationship(recordDO);
        }
        
        // 发送站内信
        notifyMessageService.sendInspectRecordMessage(recordDO.getPlanId(), recordDO.getInspectName());
        
        return recordId;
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
    
}

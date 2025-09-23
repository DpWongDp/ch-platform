package com.sn.platform.module.building.service.checkplan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.cron.pattern.CronPatternUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderSaveReqVO;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import com.sn.platform.module.building.dal.dataobject.checkplan.CheckPlanDO;
import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import com.sn.platform.module.building.dal.mysql.checkorderdevice.CheckOrderDeviceMapper;
import com.sn.platform.module.building.dal.mysql.checkplan.CheckPlanMapper;
import com.sn.platform.module.building.dal.mysql.checkplandevice.CheckPlanDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.enums.checkorder.CheckOrderStatusEnum;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import io.micrometer.core.instrument.binder.system.ProcessorMetrics;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.CHECK_PLAN_NOT_EXISTS;

/**
 * 盘点计划 Service 实现类
 *
 * @author 顺德农商行
 */
@Slf4j
@Service
@Validated
public class CheckPlanServiceImpl implements CheckPlanService {

    @Resource
    private CheckPlanMapper checkPlanMapper;
    @Resource
    private CheckOrderService checkOrderService;
    @Resource
    private CheckOrderDeviceMapper checkOrderDeviceMapper;
    @Resource
    private CheckPlanDeviceMapper checkPlanDeviceMapper;
    @Resource
    private AccountService accountService;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Autowired
    private AdminUserApi adminUserApi;
    private ProcessorMetrics processorMetrics;

    @Override
    public Long createCheckPlan(CheckPlanSaveReqVO createReqVO) {
        // 插入
        CheckPlanDO patrolPlan = BeanUtils.toBean(createReqVO, CheckPlanDO.class);
        LocalDateTime startTime = LocalDateTime.parse(createReqVO.getPeriodStringStartTime(), formatter);
        LocalDateTime endTime = LocalDateTime.parse(createReqVO.getPeriodStringEndTime(), formatter);
        patrolPlan.setPeriodStartTime(startTime);
        patrolPlan.setPeriodEndTime(endTime);
        if (createReqVO.getPatrolCycle() == DictTypeConstants.DAY_STATUS.longValue()) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime startsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
            // 转换为毫秒级时间戳
            long startTimetampMillis = startsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            LocalDateTime endsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
            // 转换为毫秒级时间戳
            long endTimestampMillis = endsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            // 获取cron
            CronPattern cronPattern = CronPattern.of(createReqVO.getCronString());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimetampMillis,
                    endTimestampMillis,
                    25,
                    true);
            patrolPlan.setCycleValue(matchedDates.size());
        } else {
            patrolPlan.setCycleValue(1);
        }

        checkPlanMapper.insert(patrolPlan);
        // 返回
        return patrolPlan.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public Long createCheckPlanAndProperty(CheckPlanSaveReqVO createReqVO) {
        Long patrolPlanId = this.createCheckPlan(createReqVO);
        // 插入资产计划关联资产数据
        LambdaQueryWrapper<CheckPlanDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckPlanDeviceDO::getPlanId, patrolPlanId);
        checkPlanDeviceMapper.delete(lqw);
        if (ObjectUtils.isNotEmpty(createReqVO.getPropertyDOList()) && createReqVO.getPropertyDOList().size() > 0) {
            createReqVO.getPropertyDOList().forEach(e -> {
                e.setPlanId(patrolPlanId);
            });
            checkPlanDeviceMapper.insertBatch(createReqVO.getPropertyDOList());
        }
        return patrolPlanId;
    }

    @Override
    public void updateCheckPlan(CheckPlanSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckPlanExists(updateReqVO.getId());
        // 更新
        CheckPlanDO updateObj = BeanUtils.toBean(updateReqVO, CheckPlanDO.class);
        LocalDateTime startTime = LocalDateTime.parse(updateReqVO.getPeriodStringStartTime(), formatter);
        LocalDateTime endTime = LocalDateTime.parse(updateReqVO.getPeriodStringEndTime(), formatter);
        updateObj.setPeriodStartTime(startTime);
        updateObj.setPeriodEndTime(endTime);
        if (updateReqVO.getPatrolCycle() == DictTypeConstants.DAY_STATUS.longValue()) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime startsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
            // 转换为毫秒级时间戳
            long startTimetampMillis = startsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            LocalDateTime endsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
            // 转换为毫秒级时间戳
            long endTimestampMillis = endsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            // 获取cron
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            CronPattern cronPattern = CronPattern.of(updateReqVO.getCronString());
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimetampMillis,
                    endTimestampMillis,
                    100,
                    true);
            updateObj.setCycleValue(matchedDates.size());
        } else if (updateReqVO.getPatrolCycle() == DictTypeConstants.WEEK_STATUS.longValue()) {
            List<Date> matchedDates = this.getWeekDates((updateReqVO.getCronString()));
            updateObj.setCycleValue(matchedDates.size());
        } else {
            updateObj.setCycleValue(1);
        }
        checkPlanMapper.updateById(updateObj);
        // 更改巡更关联的资产
        LambdaQueryWrapper<CheckPlanDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckPlanDeviceDO::getPlanId, updateReqVO.getId());
        checkPlanDeviceMapper.delete(lqw);
        if (ObjectUtils.isNotEmpty(updateReqVO.getPropertyDOList()) && updateReqVO.getPropertyDOList().size() > 0) {
            updateReqVO.getPropertyDOList().stream().forEach(e -> {
                e.setPlanId(updateReqVO.getId());
            });
            checkPlanDeviceMapper.insertBatch(updateReqVO.getPropertyDOList());
        }
    }

    @Override
    public void deleteCheckPlan(Long id) {
        // 校验存在
        validateCheckPlanExists(id);
        // 删除
        checkPlanMapper.deleteById(id);
    }

    private void validateCheckPlanExists(Long id) {
        if (checkPlanMapper.selectById(id) == null) {
            throw exception(CHECK_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public CheckPlanDO getCheckPlan(Long id) {
        List<AccountDO> accountDOList = new ArrayList<>();
        CheckPlanDO planDO = checkPlanMapper.selectById(id);
        if (ObjectUtils.isNotEmpty(planDO)) {
            LambdaQueryWrapper<CheckPlanDeviceDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, CheckPlanDeviceDO::getPlanId, planDO.getId());
            List<CheckPlanDeviceDO> list = checkPlanDeviceMapper.selectList(lqw);
            if (list.size() > 0) {
                for (CheckPlanDeviceDO patrolPlanDO : list) {
                    AccountDO accountDO = accountService.getAccount(Long.valueOf(patrolPlanDO.getPropertyId()));
                    accountDOList.add(accountDO);
                }
            }
        }
        // 转换
        if (planDO.getPeriodStartTime() != null) {
            planDO.setPeriodStringStartTime(planDO.getPeriodStartTime().format(formatter));
        }
        if (planDO != null) {
            planDO.setPeriodStringEndTime(planDO.getPeriodEndTime().format(formatter));
        }
        planDO.setAccountDOList(accountDOList);
        return planDO;
    }

    @Override
    public PageResult<CheckPlanDO> getCheckPlanPage(CheckPlanPageReqVO pageReqVO) {
        PageResult<CheckPlanDO> checkPlanDOPageResult = checkPlanMapper.selectPage(pageReqVO);
        if (ObjectUtils.isNotEmpty(checkPlanDOPageResult.getList()) && checkPlanDOPageResult.getList().size() > 0) {
            checkPlanDOPageResult.getList().forEach(e -> {
                if (e.getPeriodStartTime() != null) {
                    e.setPeriodStringStartTime(e.getPeriodStartTime().format(formatter));
                }
                if (e.getPeriodEndTime() != null) {
                    e.setPeriodStringEndTime(e.getPeriodEndTime().format(formatter));
                }
            });
        }
        return checkPlanDOPageResult;
    }

    @Override
    public void createCheckOrder() {
        List<CheckPlanDO> list = checkPlanMapper.selectList(
                Wrappers.<CheckPlanDO>lambdaQuery()
                        .eq(CheckPlanDO::getStatus, 1)
                        // 排除不在有限时期的计划
                        .le(CheckPlanDO::getPeriodStartTime, LocalDateTime.now())
                        .ge(CheckPlanDO::getPeriodEndTime, LocalDateTime.now())
        );

        // 获取本日的开始时间和结束时间
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        // 转换为毫秒级时间戳
        long startTimetampMillis = startTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        // 转换为毫秒级时间戳
        long endTimestampMillis = endTime.toEpochSecond(ZoneOffset.UTC) * 1000L;

        list.forEach(planDO -> {
            // 获取默认流程发起人
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            if (ObjectUtil.isNull(userRespDTO) || ObjectUtil.isNull(userRespDTO.getId())) {
                log.error("[createPatrolOrder] 当前租户({})没有默认流程处理人!", TenantContextHolder.getTenantId());
                return;
            }
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);

            // 获取cron
            CronPattern cronPattern = CronPattern.of(planDO.getCronString());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimetampMillis,
                    endTimestampMillis,
                    25,
                    true);
            if (CollUtil.isNotEmpty(matchedDates)) {
                matchedDates.forEach(_date -> {
                    // 根据返回的时间列表,增加工单数据
                    CheckOrderSaveReqVO patrolOrderCreateReqVO = new CheckOrderSaveReqVO();
                    patrolOrderCreateReqVO.setPlanId(planDO.getId());
                    _date.setHours(_date.getHours() + planDO.getProduceOrderTime());
                    patrolOrderCreateReqVO.setCompleteStartTime(_date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
                    // 判断是否是自动派单
                    if (1 == planDO.getPatrolStatus()){
                        //自动派单
                        if (ObjectUtil.isNull(planDO.getPlanUserId())){
                            log.error("[createPatrolOrder]-该自动派单的盘点计划未指定处理人，计划id为:[{}]", planDO.getId());
                            return;
                        }
                        AdminUserRespDTO processor = adminUserApi.getUser(planDO.getPlanUserId()).getUncheckedData();
                        if (ObjectUtil.isNull(processor)){
                            log.error("[createPatrolOrder]-该自动派单的盘点计划指定处理人不存在，计划id为:[{}]", planDO.getId());
                            return;
                        }
                        patrolOrderCreateReqVO.setUserId(processor.getId());
                        patrolOrderCreateReqVO.setUserName(processor.getNickname());
                    }
                    this.createCheckOrderAndDeviceRelationInfo(patrolOrderCreateReqVO);
                });
            }
        });
    }

    @Override
    public void updatePatrolPlanStatus(Long id, Long status) {
        CheckPlanDO planDO = new CheckPlanDO();
        planDO.setId(id);
        planDO.setStatus(status);
        checkPlanMapper.updateById(planDO);
    }

    @Override
    public void timeoutTest() {
        LocalDateTime now = LocalDateTime.now();
        LambdaQueryWrapper<CheckPlanDO> lqw = Wrappers.lambdaQuery();
        lqw.le(true, CheckPlanDO::getPeriodEndTime, now);
        List<CheckPlanDO> list = checkPlanMapper.selectList(lqw);
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(e -> {
                e.setStatus(2L);
                checkPlanMapper.updateById(e);
            });
        }
    }

    /**
     * 创建盘点任务
     * @param checkOrderSaveReqVO
     */
    public void createCheckOrderAndDeviceRelationInfo(CheckOrderSaveReqVO checkOrderSaveReqVO) {
        // 查找一条盘点计划
        CheckPlanDO patrolPlanDO = checkPlanMapper.selectById(checkOrderSaveReqVO.getPlanId());
        if (ObjectUtil.isNull(patrolPlanDO)) {
            log.error("[createPatrolOrderInfo] 当前盘点计划为空: [{}]", checkOrderSaveReqVO.getPlanId());
            return;
        }
        //有效时长
        int endPlusHour = Optional.ofNullable(patrolPlanDO.getPeriodOrderTime()).map(i -> i / 24).orElse(0);
        //如果是日盘
        if (Long.valueOf(4).equals(patrolPlanDO.getPatrolCycle())) {
            endPlusHour = 1;
        }
        checkOrderSaveReqVO.setOrderNumber(PropertyEnum.PD.getAttr() + System.currentTimeMillis());
        checkOrderSaveReqVO.setPlanName(patrolPlanDO.getPlanName());
        //结束时间=有效时长+开始时间
        checkOrderSaveReqVO.setCompleteEndTime(checkOrderSaveReqVO.getCompleteStartTime().plusHours(endPlusHour));
        checkOrderSaveReqVO.setPlanId(patrolPlanDO.getId());
        // 根据是否有处理人判断状态
        if (ObjectUtil.isNull(checkOrderSaveReqVO.getUserId())){
            //手动派单
            checkOrderSaveReqVO.setStatus(CheckOrderStatusEnum.waitDispatch.getOrdinal());
        }else{
            //自动派单 更新为【未开始】
            checkOrderSaveReqVO.setStatus(CheckOrderStatusEnum.waitStart.getOrdinal());
        }
        // 创建盘点工单和盘点设备记录
        Long checkOrderId = checkOrderService.createCheckOrder(checkOrderSaveReqVO);
        List<CheckPlanDeviceDO> list = checkPlanDeviceMapper.selectList(
                Wrappers.<CheckPlanDeviceDO>lambdaQuery()
                        .eq(CheckPlanDeviceDO::getPlanId, checkOrderSaveReqVO.getPlanId())
                        .eq(CheckPlanDeviceDO::getDeleted, false)
        );
        if (CollUtil.isEmpty(list)) {
            log.error("[createPatrolOrderInfo] : 盘点计划设备不能为空, planId: [{}]", checkOrderSaveReqVO.getPlanId());
            return;
        }
        list.stream()
                .map(planDeviceDO -> {
                    CheckOrderDeviceDO result = new CheckOrderDeviceDO();
                    result.setOrderId(checkOrderId);
                    result.setStatus(0);
                    result.setPropertyId(planDeviceDO.getPropertyId());
                    return result;
                })
                .forEach(checkOrderDeviceMapper::insert);
    }



    private  List<Date> getWeekDates(String cron) {
        // 获取本周一 00:00:00
        LocalDateTime mondayStart = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .atStartOfDay();

        // 获取本周日 23:59:59
        LocalDateTime sundayEnd = LocalDate.now()
                .with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))
                .atTime(23, 59, 59);

        long start = mondayStart.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long end = sundayEnd.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();

        // 匹配本周的日期
        return CronPatternUtil.matchedDates(cron, start, end, 20, true);
    }

}
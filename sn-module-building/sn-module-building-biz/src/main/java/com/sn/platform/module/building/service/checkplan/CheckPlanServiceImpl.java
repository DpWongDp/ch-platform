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
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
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
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Autowired
    private AdminUserApi adminUserApi;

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
            createReqVO.getPropertyDOList().stream().forEach(e -> {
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
            CronPattern cronPattern = CronPattern.of(updateReqVO.getCronString());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimetampMillis,
                    endTimestampMillis,
                    25,
                    true);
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
    public void createPatrolOrder() {
        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);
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

        list.forEach(e -> {
            // 重新设置租户
            Long tenantId = e.getTenantId();
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(tenantId);

            // 获取默认流程发起人
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);

            // 获取cron
            CronPattern cronPattern = CronPattern.of(e.getCronString());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimetampMillis,
                    endTimestampMillis,
                    25,
                    true);
            if (CollUtil.isNotEmpty(matchedDates)) {
                matchedDates.forEach(m -> {
                    // 根据返回的时间列表,增加工单数据
                    CheckOrderSaveReqVO patrolOrderCreateReqVO = new CheckOrderSaveReqVO();
                    patrolOrderCreateReqVO.setPlanId(e.getId());
                    m.setHours(m.getHours() + e.getProduceOrderTime());
                    patrolOrderCreateReqVO.setCompleteStartTime(m.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
                    this.createPatrolOrderInfo(patrolOrderCreateReqVO);

                });
            }
        });
    }

    @Override
    public void updatePatrolPlanStatus(Long id, Long status) {
        CheckPlanDO planDO = new CheckPlanDO();
        planDO.setStatus(status);
        LambdaQueryWrapper<CheckPlanDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckPlanDO::getId, id);
        checkPlanMapper.update(planDO, lqw);
    }

    @Override
    public void timeoutTest() {
        LocalDateTime now = LocalDateTime.now();
        LambdaQueryWrapper<CheckPlanDO> lqw = Wrappers.lambdaQuery();
        lqw.le(true, CheckPlanDO::getPeriodEndTime, now);
        List<CheckPlanDO> list = checkPlanMapper.selectList(lqw);
        if (ObjectUtil.isNotEmpty(list) && list.size() > 0) {
            list.stream().forEach(e -> {
                e.setStatus(2L);
                checkPlanMapper.updateById(e);
            });
        }
    }

    public void createPatrolOrderInfo(CheckOrderSaveReqVO patrolOrderCreateReqVO) {
        // LoginUser loginUser = new LoginUser();
        // loginUser.setId(Long.valueOf(1));
        // loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        // SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        // 查找一条盘点计划
        CheckPlanDO patrolPlanDO = checkPlanMapper.selectById(patrolOrderCreateReqVO.getPlanId());
        if (ObjectUtil.isNotEmpty(patrolPlanDO)) {
            patrolOrderCreateReqVO.setOrderNumber("PD" + System.currentTimeMillis());
            patrolOrderCreateReqVO.setPlanName(patrolPlanDO.getPlanName());
            patrolOrderCreateReqVO.setCompleteEndTime(patrolPlanDO.getPeriodEndTime());
            patrolOrderCreateReqVO.setPlanId(patrolPlanDO.getId());
            patrolOrderCreateReqVO.setStatus(0);
            Long patrolOrder = checkOrderService.createCheckData(patrolOrderCreateReqVO);
            LambdaQueryWrapper<CheckPlanDeviceDO> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(true, CheckPlanDeviceDO::getPlanId, patrolOrderCreateReqVO.getPlanId());
            List<CheckPlanDeviceDO> list = checkPlanDeviceMapper.selectList(wrapper);
            if (ObjectUtils.isNotEmpty(list) && list.size() > 0) {
                list.stream().forEach(e -> {
                    CheckOrderDeviceDO patrolOrderDeviceDO = new CheckOrderDeviceDO();
                    patrolOrderDeviceDO.setOrderId(patrolOrder);
                    patrolOrderDeviceDO.setStatus(0);
                    patrolOrderDeviceDO.setPropertyId(e.getPropertyId());
                    checkOrderDeviceMapper.insert(patrolOrderDeviceDO);
                });
            }
        }
    }

}
package com.sn.platform.module.building.service.patrolplan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.cron.pattern.CronPatternUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageItemRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderSaveReqVO;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.building.dal.dataobject.patrolplan.PatrolPlanDO;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.building.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.building.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import com.sn.platform.module.building.dal.mysql.patrolplan.PatrolPlanMapper;
import com.sn.platform.module.building.dal.mysql.patrolplandevice.PatrolPlanDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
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
import static com.sn.platform.module.building.enums.ErrorCodeConstants.PATROL_PLAN_NOT_EXISTS;

/**
 * 资产巡更计划 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
@Slf4j
public class PatrolPlanServiceImpl implements PatrolPlanService {

    @Resource
    private PatrolPlanMapper patrolPlanMapper;
    @Resource
    private PatrolPlanDeviceMapper patrolPlanDeviceMapper;
    @Resource
    private PatrolOrderService patrolOrderService;
    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;
    @Resource
    private PatrolOrderMapper patrolOrderMapper;
    @Resource
    private AccountService accountService;
    @Resource
    private BpmTaskApi bpmTaskApi;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private AdminUserApi adminUserApi;

    @Override
    public Long createPatrolPlan(PatrolPlanSaveReqVO createReqVO) {
        // 插入
        PatrolPlanDO patrolPlan = BeanUtils.toBean(createReqVO, PatrolPlanDO.class);
        LocalDateTime startTime = LocalDateTime.parse(createReqVO.getPeriodStringStartTime(), formatter);
        LocalDateTime endTime = LocalDateTime.parse(createReqVO.getPeriodStringEndTime(), formatter);
        patrolPlan.setPeriodStartTime(startTime);
        patrolPlan.setPeriodEndTime(endTime);
        if (createReqVO.getPatrolCycle() == 4) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime startsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
            // 转换为毫秒级时间戳
            long startTimetampMillis = startsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            LocalDateTime endsTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
            // 转换为毫秒级时间戳
            long endTimestampMillis = endsTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
            //获取cron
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

        patrolPlanMapper.insert(patrolPlan);
        // 返回
        return patrolPlan.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public Long createPatrolPlanAndProperty(PatrolPlanSaveReqVO createReqVO) {
        Long patrolPlanId = this.createPatrolPlan(createReqVO);
        //插入资产计划关联资产数据
        LambdaQueryWrapper<PatrolPlanDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolPlanDeviceDO::getPlanId, patrolPlanId);
        patrolPlanDeviceMapper.delete(lqw);
        if (ObjectUtils.isNotEmpty(createReqVO.getPropertyDOList()) && createReqVO.getPropertyDOList().size() > 0) {
            createReqVO.getPropertyDOList().stream().forEach(e -> {
                e.setPlanId(patrolPlanId);
            });
            patrolPlanDeviceMapper.insertBatch(createReqVO.getPropertyDOList());
        }
        return patrolPlanId;
    }

    @Override
    public void updatePatrolPlan(PatrolPlanSaveReqVO updateReqVO) {
        // 校验存在
        validatePatrolPlanExists(updateReqVO.getId());
        // 更新
        PatrolPlanDO updateObj = BeanUtils.toBean(updateReqVO, PatrolPlanDO.class);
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
            //获取cron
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
        patrolPlanMapper.updateById(updateObj);
        //更改巡更关联的资产
        LambdaQueryWrapper<PatrolPlanDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolPlanDeviceDO::getPlanId, updateReqVO.getId());
        patrolPlanDeviceMapper.delete(lqw);
        if (ObjectUtils.isNotEmpty(updateReqVO.getPropertyDOList()) && updateReqVO.getPropertyDOList().size() > 0) {
            updateReqVO.getPropertyDOList().stream().forEach(e -> {
                e.setPlanId(updateReqVO.getId());
            });
            patrolPlanDeviceMapper.insertBatch(updateReqVO.getPropertyDOList());
        }
    }

    @Override
    public void deletePatrolPlan(Long id) {
        // 校验存在
        validatePatrolPlanExists(id);
        // 删除
        patrolPlanMapper.deleteById(id);
    }

    private void validatePatrolPlanExists(Long id) {
        if (patrolPlanMapper.selectById(id) == null) {
            throw exception(PATROL_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public PatrolPlanDO getPatrolPlan(Long id) {
        List<AccountDO> accountDOList = new ArrayList<>();
        PatrolPlanDO planDO = patrolPlanMapper.selectById(id);
        if (ObjectUtils.isNotEmpty(planDO)) {
            LambdaQueryWrapper<PatrolPlanDeviceDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, PatrolPlanDeviceDO::getPlanId, planDO.getId());
            List<PatrolPlanDeviceDO> list = patrolPlanDeviceMapper.selectList(lqw);
            if (list.size() > 0) {
                for (PatrolPlanDeviceDO patrolPlanDO : list) {
                    AccountDO accountDO = accountService.getAccount(Long.valueOf(patrolPlanDO.getPropertyId()));
                    accountDOList.add(accountDO);
                }
            }
        }
        //转换
        planDO.setPeriodStringStartTime(planDO.getPeriodStartTime().format(formatter));
        planDO.setPeriodStringEndTime(planDO.getPeriodEndTime().format(formatter));
        planDO.setAccountDOList(accountDOList);
        return planDO;
    }

    @Override
    public PageResult<PatrolPlanDO> getPatrolPlanPage(PatrolPlanPageReqVO pageReqVO) {
        PageResult<PatrolPlanDO> patrolPlanDOPageResult = patrolPlanMapper.selectPage(pageReqVO);
        if (ObjectUtils.isNotEmpty(patrolPlanDOPageResult.getList()) && patrolPlanDOPageResult.getList().size() > 0) {
            patrolPlanDOPageResult.getList().forEach(e -> {
                e.setPeriodStringStartTime(e.getPeriodStartTime().format(formatter));
                e.setPeriodStringEndTime(e.getPeriodEndTime().format(formatter));
            });
        }
        return patrolPlanDOPageResult;
    }

    @Override
    public void updatePatrolPlanStatus(Long id, Long status) {
        PatrolPlanDO planDO = new PatrolPlanDO();
        planDO.setStatus(status);
        LambdaQueryWrapper<PatrolPlanDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolPlanDO::getId, id);
        patrolPlanMapper.update(planDO, lqw);
    }

    @Override
    public void createPatrolOrder() {
        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);
        List<PatrolPlanDO> list = patrolPlanMapper.selectList(
                Wrappers.<PatrolPlanDO>lambdaQuery()
                        .eq(PatrolPlanDO::getStatus, 1)
                        // 排除不在有限时期的计划
                        .le(PatrolPlanDO::getPeriodStartTime, LocalDateTime.now())
                        .ge(PatrolPlanDO::getPeriodEndTime, LocalDateTime.now())
        );
        //获取本日的开始时间和结束时间
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        // 转换为毫秒级时间戳
        long startTimetampMillis = startTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        // 转换为毫秒级时间戳
        long endTimestampMillis = endTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        list.forEach(e -> {
            //重新设置租户
            Long tenantId = e.getTenantId();
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(tenantId);

            //获取默认流程发起人
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);

            //获取cron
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
                    //根据返回的时间列表,增加工单数据
                    PatrolOrderSaveReqVO patrolOrderCreateReqVO = new PatrolOrderSaveReqVO();
                    patrolOrderCreateReqVO.setPlanId(e.getId());
                    m.setHours(m.getHours() + e.getProduceOrderTime());
                    patrolOrderCreateReqVO.setCompleteStartTime(m.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
                    this.createPatrolOrderInfo(patrolOrderCreateReqVO);

                });
            }
        });
    }

    public void createPatrolOrderInfo(PatrolOrderSaveReqVO patrolOrderCreateReqVO) {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(Long.valueOf(1));
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        //查找一条维保计划
        PatrolPlanDO patrolPlanDO = patrolPlanMapper.selectById(patrolOrderCreateReqVO.getPlanId());
        if (ObjectUtil.isNotEmpty(patrolPlanDO)) {
            patrolOrderCreateReqVO.setOrderNumber("PD" + System.currentTimeMillis());
            patrolOrderCreateReqVO.setPlanName(patrolPlanDO.getPlanName());
            patrolOrderCreateReqVO.setCompleteEndTime(patrolPlanDO.getPeriodEndTime());
            patrolOrderCreateReqVO.setPlanId(patrolPlanDO.getId());
            patrolOrderCreateReqVO.setStatus(0);
            patrolOrderCreateReqVO.setPatrolStatus(patrolPlanDO.getPatrolStatus());
            patrolOrderCreateReqVO.setPlanUserId(patrolPlanDO.getPlanUserId());
            Long patrolOrder = patrolOrderService.createPatrolData(patrolOrderCreateReqVO);
            LambdaQueryWrapper<PatrolPlanDeviceDO> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(true, PatrolPlanDeviceDO::getPlanId, patrolOrderCreateReqVO.getPlanId());
            List<PatrolPlanDeviceDO> list = patrolPlanDeviceMapper.selectList(wrapper);
            if (ObjectUtils.isNotEmpty(list) && list.size() > 0) {
                list.stream().forEach(e -> {
                    PatrolOrderDeviceDO patrolOrderDeviceDO = new PatrolOrderDeviceDO();
                    patrolOrderDeviceDO.setOrderId(patrolOrder);
                    patrolOrderDeviceDO.setStatus(0);
                    patrolOrderDeviceDO.setPropertyId(e.getPropertyId());
                    patrolOrderDeviceMapper.insert(patrolOrderDeviceDO);
                });
            }
        }
    }

    @Override
    public void updatePatrolOrderStatus() {
        log.info("开始执行工单状态更新");

        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);

        List<PatrolOrderDO> list = patrolOrderMapper.selectList(
                Wrappers.<PatrolOrderDO>lambdaQuery()
                        .lt(PatrolOrderDO::getCompleteStartTime, LocalDateTime.now())
                        .eq(PatrolOrderDO::getStatus, DictTypeConstants.NOT_START_STATUS)
        );

        if (ObjectUtil.isNotEmpty(list)) {
            list.forEach(order -> {
                // 设置租户上下文
                TenantContextHolder.setTenantId(order.getTenantId());

                // 获取任务信息
                BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
                dto.setUserId(order.getUserId());
                dto.setProcessInstanceId(order.getInstanceId());
                dto.setUserCurrentId(order.getUserId());

                CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
                if (taskApi.isSuccess()) {
                    BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                    reqDTO.setUserId(order.getUserId());
                    reqDTO.setId(taskApi.getData().getId());
                    reqDTO.setResult(1);
                    reqDTO.setReason("同意");
                    reqDTO.setBusinessId(order.getId().toString());
                    reqDTO.setVariables(
                            MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(),
                                    String.format("[%s]", order.getUserId()))
                    );

                    // 通过审批操作
                    bpmTaskApi.approveResult(reqDTO);

                    // 更新状态
                    order.setStatus(DictTypeConstants.PENDING_PROCESS_STATUS);
                    order.setTaskStartTime(LocalDateTime.now());
                    patrolOrderMapper.updateById(order);
                }
            });
        }

        log.info("工单状态更新完成");
    }

    public void updatePatrolNoPlanTest() {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(Long.valueOf(235L));
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        //当前时间
        LocalDateTime now = LocalDateTime.now();
        LambdaQueryWrapper<PatrolOrderDO> lqw = Wrappers.lambdaQuery();
        String ids = "9d1923a8-ad64-11ef-a698-f46b8c024682";
        lqw.eq(true, PatrolOrderDO::getInstanceId, ids);
        PatrolOrderDO list = patrolOrderMapper.selectById("1862049726272651266");
        if (ObjectUtil.isNotEmpty(list)) {
//            list.stream().forEach(e->{
            BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
            dto.setUserId(235L);
            dto.setProcessInstanceId(list.getInstanceId());
            CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
            BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
            System.out.println(taskApi.getData());
            reqDTO.setUserId(235L);
            reqDTO.setId(taskApi.getData().getId());
            reqDTO.setResult(0);
            reqDTO.setReason("同意");
            reqDTO.setBusinessId(list.getId().toString());
            reqDTO.setVariables(
                    MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", 235))
            );
            // 通过审批操作
            CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.rejectResult(reqDTO);
            System.out.println(commonResult.getData());
//            });
        }

    }

    @Override
    public void timeoutTest() {
        LocalDateTime now = LocalDateTime.now();
        LambdaQueryWrapper<PatrolPlanDO> lqw = Wrappers.lambdaQuery();
        lqw.le(true, PatrolPlanDO::getPeriodEndTime, now);
        List<PatrolPlanDO> list = patrolPlanMapper.selectList(lqw);
        if (ObjectUtil.isNotEmpty(list) && list.size() > 0) {
            list.stream().forEach(e -> {
                e.setStatus(2L);
                patrolPlanMapper.updateById(e);
            });
        }
    }
}
package com.sn.platform.module.building.service.checkorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderDeviceTypeRespVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderHandleRespVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderSaveReqVO;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkeventalarm.CheckEventAlarmDO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import com.sn.platform.module.building.dal.mysql.checkeventalarm.CheckEventAlarmMapper;
import com.sn.platform.module.building.dal.mysql.checkorder.CheckOrderMapper;
import com.sn.platform.module.building.dal.mysql.checkorderdevice.CheckOrderDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.enums.checkorder.CheckOrderStatusEnum;
import com.sn.platform.module.building.enums.checkorderdevice.CheckOrderDeviceStatusEnum;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产盘点工单 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
@Slf4j
public class CheckOrderServiceImpl implements CheckOrderService {

    @Resource
    private CheckOrderMapper checkOrderMapper;
    @Resource
    private CheckOrderDeviceMapper checkOrderDeviceMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private CheckEventAlarmMapper checkEventAlarmMapper;

    @Override
    public Long createCheckOrder(CheckOrderSaveReqVO createReqVO) {
        // 插入
        CheckOrderDO checkOrder = BeanUtils.toBean(createReqVO, CheckOrderDO.class);
        checkOrderMapper.insert(checkOrder);
        // 返回
        return checkOrder.getId();
    }

    public Long createCheckData(CheckOrderSaveReqVO createReqVO) {
        // 登录账号
        Long patrolOrder = this.createCheckOrder(createReqVO);
        // 修改下工作流的编号
        createReqVO.setId(patrolOrder);
        this.updateCheckOrder(createReqVO);
        return patrolOrder;
    }

    @Override
    public void updateCheckOrder(CheckOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckOrderExists(updateReqVO.getId());
        // 更新
        CheckOrderDO updateObj = BeanUtils.toBean(updateReqVO, CheckOrderDO.class);
        checkOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckOrder(Long id) {
        // 校验存在
        validateCheckOrderExists(id);
        // 删除
        checkOrderMapper.deleteById(id);
    }

    private void validateCheckOrderExists(Long id) {
        if (checkOrderMapper.selectById(id) == null) {
            throw exception(CHECK_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public CheckOrderDO getCheckOrder(Long id) {
        CheckOrderDO checkOrderDO = checkOrderMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(checkOrderDO)) {
            CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(checkOrderDO.getUserId());
            if (user.isSuccess()) {
                Optional.ofNullable(user.getData())
                        .map(AdminUserRespDTO::getNickname)
                        .ifPresent(checkOrderDO::setUserName);
            }
        }
        return checkOrderDO;
    }

    @Override
    public PageResult<CheckOrderDO> getCheckOrderPage(CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageResult.getList()) && pageResult.getList().size() > 0) {
            pageResult.getList().forEach(e -> {
                CheckOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = checkOrderDeviceMapper.selectTotalByOrderId(e.getId());
                e.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
                e.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
                e.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
                if (e.getPatrolAssetsTotal() == 0) {
                    e.setCompletionRate(0F);
                } else {
                    BigDecimal finishedBD = BigDecimal.valueOf(e.getPatrolledAssetsTotal());
                    BigDecimal totalBD = BigDecimal.valueOf(e.getPatrolAssetsTotal());
                    float completionRate = finishedBD
                            .divide(totalBD, 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100))
                            .setScale(2, RoundingMode.HALF_UP).floatValue();
                    e.setCompletionRate(completionRate);
                }
            });
        }
        return pageResult;
    }

    @Override
    public PageResult<CheckOrderDO> getMyCheckOrderPage(CheckOrderPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (ObjectUtil.isNotEmpty(loginUser)) {
            pageReqVO.setUserId(loginUser.getId());
        }
        PageResult<CheckOrderDO> pageResult = checkOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageResult.getList()) && pageResult.getList().size() > 0) {
            pageResult.getList().stream().forEach(e -> {
                CheckOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = checkOrderDeviceMapper.selectTotalByOrderId(e.getId());
                e.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
                e.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
                e.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
                if (e.getPatrolAssetsTotal() == 0) {
                    e.setCompletionRate(0F);
                } else {
                    BigDecimal finishedBD = BigDecimal.valueOf(e.getPatrolledAssetsTotal());
                    BigDecimal totalBD = BigDecimal.valueOf(e.getPatrolAssetsTotal());
                    float completionRate = finishedBD
                            .divide(totalBD, 4, RoundingMode.HALF_UP) // 先保留4位，避免中间计算精度丢失
                            .multiply(BigDecimal.valueOf(100))
                            .setScale(2, RoundingMode.HALF_UP).floatValue();
                    e.setCompletionRate(completionRate);

                }
            });
        }
        return pageResult;
    }

    @Override
    public Boolean cancelOrder(PatrolOrderSaveReqVO createReqVO) {
        CheckOrderDO patrolOrderSaveReqVO = new CheckOrderDO();
        patrolOrderSaveReqVO.setStatus(DictTypeConstants.CANCELLED_STATUS);
        return checkOrderMapper.update(patrolOrderSaveReqVO,
                Wrappers.<CheckOrderDO>lambdaQuery()
                        .eq(CheckOrderDO::getId, createReqVO.getId())
        ) > 0;
    }

    @Override
    public Boolean dispatchTransferOrder(PatrolOrderSaveReqVO createReqVO) {
        LocalDateTime now = LocalDateTime.now();
        CheckOrderDO patrolOrderDO1 = checkOrderMapper.selectById(createReqVO.getId());
        CheckOrderDO patrolOrderDO = new CheckOrderDO();
        if (ObjectUtil.isNotEmpty(patrolOrderDO1)) {
            if (now.isBefore(patrolOrderDO1.getCompleteStartTime())) {
                patrolOrderDO.setStatus(DictTypeConstants.NOT_START_STATUS);
            } else {
                patrolOrderDO.setStatus(DictTypeConstants.PENDING_PROCESS_STATUS);
            }
        }
        patrolOrderDO.setUserId(createReqVO.getUserId());
        patrolOrderDO.setUserName(createReqVO.getUserName());
        int update = checkOrderMapper.update(
                patrolOrderDO,
                Wrappers.<CheckOrderDO>lambdaQuery()
                        .eq(CheckOrderDO::getId, createReqVO.getId())
        );
        // 工作流
        // BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        // reqDTO.setResult(1);
        // reqDTO.setReason("同意");
        // reqDTO.setBusinessId(createReqVO.getId().toString());
        // reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId())));
        // reqDTO.setId(createReqVO.getProcTaskId());
        // CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        // if (commonResult.isError()) {
        //     log.error("盘点工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
        //     throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        // }
        // if (ObjectUtils.isEmpty(commonResult.getData())) {
        //     log.error("盘点工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        // }
        // if (!now.isBefore(patrolOrderDO1.getCompleteStartTime())) {
        //     BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
        //     dto.setUserId(createReqVO.getUserId());
        //     dto.setProcessInstanceId(createReqVO.getInstanceId());
        //     dto.setUserCurrentId(createReqVO.getUserId());
        //     // CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
        //     // if (taskApi.isSuccess()) {
        //     //     BpmTaskHandleReqDTO reqDTOs = new BpmTaskHandleReqDTO();
        //     //     // System.out.println(taskApi.getData());
        //     //     reqDTOs.setUserId(createReqVO.getUserId());
        //     //     reqDTOs.setId(taskApi.getData().getId());
        //     //     reqDTOs.setResult(1);
        //     //     reqDTOs.setReason("同意");
        //     //     reqDTOs.setBusinessId(createReqVO.getId().toString());
        //     //     reqDTOs.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId())));
        //     //     // 通过审批操作
        //     //     // CommonResult<TaskRespResultDTO> commonResults = bpmTaskApi.approveResult(reqDTOs);
        //     // }
        // }
        return update > 0;
    }

    @Override
    public Boolean transferOrder(PatrolOrderSaveReqVO createReqVO) {
        CheckOrderDO patrolOrderDO = new CheckOrderDO();
        patrolOrderDO.setUserId(createReqVO.getUserId());
        CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(createReqVO.getUserId());
        if (ObjectUtil.isNotEmpty(user.getData())) {
            patrolOrderDO.setUserName(user.getData().getNickname());
        }
        LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDO::getId, createReqVO.getId());
        return checkOrderMapper.update(patrolOrderDO, lqw) > 0;
    }

    @Override
    public String handlerMaintenance(CheckOrderHandleRespVO handleReqVO) {
        CheckOrderDO currentCheckOrder = checkOrderMapper.selectById(handleReqVO.getId());
        if (ObjectUtil.isNull(currentCheckOrder)) {
            log.error("[handlerMaintenance] 盘点任务不存在: [{}]", handleReqVO.getId());
            throw ServiceExceptionUtil.exception("盘点任务不存在:" + handleReqVO.getId());
        }
        if (!ObjectUtil.equal(currentCheckOrder.getUserId(), SecurityFrameworkUtils.getLoginUserId())) {
            log.error("[handlerMaintenance] 当前用户({})不是任务执行人({})",
                    SecurityFrameworkUtils.getLoginUserId(), currentCheckOrder.getUserId());
            throw ServiceExceptionUtil.exception("当前用户不是任务执行人");
        }
        // 获取数据，如果是盘亏，需要新增一条告警记录。如果是盘赢和正常，则修改状态，最后全部设备都处理了，则更新工作流数据
        List<CheckOrderDeviceDO> deviceList = handleReqVO.getOrderDeviceDOList();
        if (CollUtil.isNotEmpty(deviceList)) {
            // 需要过滤掉已经盘点过的资产
            deviceList.stream()
                    .filter(device -> {
                        CheckOrderDeviceDO oldDevice = checkOrderDeviceMapper.selectOne(
                                new LambdaQueryWrapper<CheckOrderDeviceDO>()
                                        .eq(CheckOrderDeviceDO::getOrderId, handleReqVO.getId())
                                        .eq(CheckOrderDeviceDO::getPropertyId, device.getPropertyId())
                                        .ne(CheckOrderDeviceDO::getStatus, CheckOrderDeviceStatusEnum.TO_BE_CHECKED.getOrdinal())
                        );
                        //已经盘点过
                        return ObjectUtil.isNull(oldDevice);
                    })
                    .forEach(e -> {
                        if (e.getStatus() == CheckOrderDeviceStatusEnum.INVENTORY_LOSS.getOrdinal()) {
                            // 生成告警记录
                            CheckEventAlarmDO checkEventAlarmDO = new CheckEventAlarmDO();
                            checkEventAlarmDO.setStatus(DictTypeConstants.ALARM_HANDLE_NOT_STATUS);
                            checkEventAlarmDO.setAlarmCode(PropertyEnum.GJ.getAttr() + System.currentTimeMillis());
                            checkEventAlarmDO.setKeepWatchTime(LocalDateTime.now());
                            checkEventAlarmDO.setAlarmContent("盘亏数据生成一张工单,内容:" + e.getRemarks() + "!");
                            checkEventAlarmDO.setAlarmTime(LocalDateTime.now());
                            checkEventAlarmDO.setOrderCode(currentCheckOrder.getOrderNumber());
                            checkEventAlarmDO.setOrderName(currentCheckOrder.getPlanName());
                            checkEventAlarmDO.setAssetName(e.getAccountDO().getPropertyName());
                            checkEventAlarmDO.setAssetNumber(e.getAccountDO().getPropertyCode());
                            checkEventAlarmMapper.insert(checkEventAlarmDO);
                        }
                        // 修改状态
                        CheckOrderDeviceDO checkOrderDeviceDO = new CheckOrderDeviceDO();
                        checkOrderDeviceDO.setStatus(e.getStatus());
                        checkOrderDeviceDO.setCheckStatus(1);
                        checkOrderDeviceDO.setRemarks(e.getRemarks());
                        LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
                        lqw.eq(true, CheckOrderDeviceDO::getId, e.getId());
                        checkOrderDeviceMapper.update(checkOrderDeviceDO, lqw);
                    });
        }
        // 判断是否资产都已经盘点完了。如果盘点完了则更新工作流。再根据时间去确定超时，正常，状态
        LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDeviceDO::getOrderId, handleReqVO.getId());
        lqw.eq(true, CheckOrderDeviceDO::getStatus, CheckOrderDeviceStatusEnum.TO_BE_CHECKED.getOrdinal());
        Long total = checkOrderDeviceMapper.selectCount(lqw);
        // 当待盘的数量减少为0.则代表数量都已经盘点了。则可以修改工作流的状态
        if (total < 1) {
            CheckOrderDO checkOrderDO = new CheckOrderDO();
            LocalDateTime now = LocalDateTime.now();
            if (now.isAfter(currentCheckOrder.getCompleteEndTime())) {
                // 超时完成
                checkOrderDO.setStatus(CheckOrderStatusEnum.timeOutDone.getOrdinal());
            }else {
                // 任务有效期内完成->正常完成
                checkOrderDO.setStatus(CheckOrderStatusEnum.done.getOrdinal());
            }
            checkOrderDO.setTaskEndTime(now);
            LambdaQueryWrapper<CheckOrderDO> checkDO = Wrappers.lambdaQuery();
            checkDO.eq(true, CheckOrderDO::getId, handleReqVO.getId());
            checkOrderMapper.update(checkOrderDO, checkDO);
        }
        return null;
    }

    @Override
    public PageResult<CheckOrderDO> getPatrolOrderAccountPage(CheckOrderPageReqVO pageReqVO) {
        return checkOrderMapper.selectLeftPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean suspendOrder(PatrolOrderSaveReqVO createReqVO) {
        CheckOrderDO checkOrderDO = checkOrderMapper.selectById(createReqVO.getId());
        if (ObjectUtil.isNotEmpty(checkOrderDO)) {
            checkOrderDO.setStatus(DictTypeConstants.PAUSED_STATUS);
        }
        checkOrderMapper.updateById(checkOrderDO);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean recoveryOrder(PatrolOrderSaveReqVO createReqVO) {
        CheckOrderDO checkOrderDO = checkOrderMapper.selectById(createReqVO.getId());
        if (ObjectUtil.isNotEmpty(checkOrderDO)) {
            checkOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
        }
        checkOrderMapper.updateById(checkOrderDO);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean suspendBatchOrder(List<PatrolOrderSaveReqVO> createReqVO) {
        // 批量暂停,先判断是否存在处理中,如果都是处理中，则修改状态，否则报出错误
        if (CollUtil.isEmpty(createReqVO)) {
            return true;
        }
        for (PatrolOrderSaveReqVO patrolOrderSaveReqVO : createReqVO) {
            if (!DictTypeConstants.PROCESS_PROGRESS_STATUS.equals(patrolOrderSaveReqVO.getStatus())) {
                throw exception(CHECK_PLAN_SUSPEND_DATA_NOT_EXISTS);
            }
        }
        createReqVO.forEach(e -> {
            CheckOrderDO checkOrderDO = new CheckOrderDO();
            checkOrderDO.setStatus(DictTypeConstants.PAUSED_STATUS);
            checkOrderMapper.update(checkOrderDO,
                    Wrappers.<CheckOrderDO>lambdaQuery().eq(CheckOrderDO::getId, e.getId()));
        });
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean recoveryBatchOrder(List<PatrolOrderSaveReqVO> createReqVO) {
        // 批量恢复,先判断是否存在暂停中,如果都是暂停中，则修改状态，否则报出错误
        if (CollUtil.isEmpty(createReqVO)) {
            return true;
        }
        for (PatrolOrderSaveReqVO patrolOrderSaveReqVO : createReqVO) {
            if (!DictTypeConstants.PAUSED_STATUS.equals(patrolOrderSaveReqVO.getStatus())) {
                throw exception(CHECK_PLAN_RECOVERY_DATA_NOT_EXISTS);
            }
        }
        createReqVO.forEach(e -> {
            CheckOrderDO checkOrderDO = new CheckOrderDO();
            checkOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
            LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, CheckOrderDO::getId, e.getId());
            checkOrderMapper.update(checkOrderDO, lqw);
        });
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelBatchOrder(List<PatrolOrderSaveReqVO> createReqVO) {
        // 批量取消工单
        if (CollUtil.isEmpty(createReqVO)) {
            return true;
        }
        for (PatrolOrderSaveReqVO patrolOrderSaveReqVO : createReqVO) {
            if (patrolOrderSaveReqVO.getStatus() > DictTypeConstants.PAUSED_STATUS) {
                throw exception(CHECK_PLAN_DATA_NOT_EXISTS);
            }
        }
        createReqVO.forEach(e -> {
            CheckOrderDO checkOrderDO = new CheckOrderDO();
            checkOrderDO.setStatus(DictTypeConstants.CANCELLED_STATUS);
            checkOrderMapper.update(checkOrderDO, Wrappers.<CheckOrderDO>lambdaQuery()
                    .eq(CheckOrderDO::getId, e.getId()));
        });
        return true;
    }

    @Override
    public String handlerStatusOrder(CheckOrderHandleRespVO handleReqVO) {
        CheckOrderDO checkOrderDO = checkOrderMapper.selectById(handleReqVO.getId());
        if (ObjectUtil.isNull(checkOrderDO)) {
            return null;
        }
        if (DictTypeConstants.PENDING_PROCESS_STATUS.equals(checkOrderDO.getStatus())) {
            LocalDateTime now = LocalDateTime.now();
            checkOrderDO.setTaskStartTime(now);
            checkOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
            checkOrderMapper.updateById(checkOrderDO);
        }
        return null;
    }

    @Override
    public void updateCheckOrderStatus() {
        Long tenantId = TenantContextHolder.getTenantId();
        log.info("[updateCheckOrderStatus] 开始执行盘点工单状态更新, 租户ID: [{}]", tenantId);
        // 查询 当前时间>=任务开始时间 且 状态为【未开始】的盘点工单
        List<CheckOrderDO> checkOrderDOList = checkOrderMapper.selectList(
                Wrappers.<CheckOrderDO>lambdaQuery()
                        .lt(CheckOrderDO::getCompleteStartTime, LocalDateTime.now())
                        .eq(CheckOrderDO::getStatus, CheckOrderStatusEnum.waitStart.getOrdinal())
        );
        if (CollUtil.isEmpty(checkOrderDOList)) {
            log.warn("[updateCheckOrderStatus] 当前租户({})没有可生成的资产盘点任务", tenantId);
            return;
        }
        // 当前时间 > 任务开始时间，则将状态设置为待处理
        checkOrderDOList.forEach(order -> {
            order.setStatus(CheckOrderStatusEnum.waitProcess.getOrdinal());
            checkOrderMapper.updateById(order);
        });
        log.info("[updateCheckOrderStatus] 盘点工单状态更新完成,处理数量:{}", checkOrderDOList.size());
    }

    @Override
    public void handlerCompleted() {
        log.info("[handlerCompleted] 开始执行盘点工单完成状态处理");

        // 查询待派单、待处理、处理中、已暂停的工单
        List<CheckOrderDO> list = checkOrderMapper.selectList(
                Wrappers.<CheckOrderDO>lambdaQuery()
                        .eq(CheckOrderDO::getStatus, CheckOrderStatusEnum.waitDispatch.getOrdinal())
                        .or()
                        .eq(CheckOrderDO::getStatus, CheckOrderStatusEnum.waitProcess.getOrdinal())
                        .or()
                        .eq(CheckOrderDO::getStatus, CheckOrderStatusEnum.handing.getOrdinal())
                        .or()
                        .eq(CheckOrderDO::getStatus,CheckOrderStatusEnum.paused.getOrdinal())
        );
        if (CollUtil.isEmpty(list)) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();

        list.forEach(order -> {

            // 获取默认流程发起人
            AdminUserRespDTO processUser = adminUserApi.getProcessUser().getUncheckedData();
            SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser().setId(processUser.getId())
                    .setUserType(UserTypeEnum.ADMIN.getValue()));

            // 检查是否超时未完成
            LocalDateTime expireTime = order.getCompleteEndTime().plusHours(48);
            if (now.isAfter(expireTime)) {
                // 更新工单状态为超时未完成
                order.setStatus(DictTypeConstants.TIMEOUT_NOT_COMPLETED_STATUS);
                checkOrderMapper.updateById(order);
            }
        });

        log.info("[handlerCompleted] 盘点工单完成状态处理完成,处理数量:{}", list.size());
    }
}
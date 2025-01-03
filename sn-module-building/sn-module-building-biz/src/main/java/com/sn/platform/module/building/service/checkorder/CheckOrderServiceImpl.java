package com.sn.platform.module.building.service.checkorder;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.*;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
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
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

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
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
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
        //登录账号
        Long patrolOrder = this.createCheckOrder(createReqVO);
        //将数据关联到设备
        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        // 工作流派单人参数赋值
        Set<Long> longs = new HashSet<>();
        longs.add(1L);
        Map<String, Object> processVariables = new HashMap<>();
        processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), longs);
        processInstanceCreateReqDTO.setBusinessKey(patrolOrder.toString());
        processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.PROPERTY_CHECK_PLAN_FLOW.getKey());
        CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
        if (rpcResult.isError()) {
            //log.error("创建工作流失败: [{}]", rpcResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
        }
        //修改下工作流的编号
        createReqVO.setId(patrolOrder);
        createReqVO.setInstanceId(rpcResult.getData());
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
                Optional.ofNullable(user.getData()).map(AdminUserRespDTO::getNickname).ifPresent(checkOrderDO::setUserName);
            }
        }
        return checkOrderDO;
    }

    @Override
    public PageResult<CheckOrderDO> getCheckOrderPage(CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageResult.getList()) && pageResult.getList().size() > 0) {
            pageResult.getList().stream().forEach(e -> {
                CheckOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = checkOrderDeviceMapper.selectTotalByOrderId(e.getId());
                e.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
                e.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
                e.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
                if (e.getPatrolAssetsTotal() == 0) {
                    e.setCompletionRate(0);
                } else {
                    e.setCompletionRate(e.getPatrolledAssetsTotal() / e.getPatrolAssetsTotal() * 100);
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
                    e.setCompletionRate(0);
                } else {
                    e.setCompletionRate(e.getPatrolledAssetsTotal() / e.getPatrolAssetsTotal() * 100);
                }
            });
        }
        return pageResult;
    }

    @Override
    public Boolean cancelOrder(PatrolOrderSaveReqVO createReqVO) {
        CheckOrderDO patrolOrderSaveReqVO = new CheckOrderDO();
        patrolOrderSaveReqVO.setStatus(DictTypeConstants.CANCELLED_STATUS);
        LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDO::getId, createReqVO.getId());
        int update = checkOrderMapper.update(patrolOrderSaveReqVO, lqw);
        //工作流
        bpmProcessInstanceApi.cancelProcessInstanceByStartUser(createReqVO.getInstanceId(), "取消");
        return true;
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
        LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDO::getId, createReqVO.getId());
        int update = checkOrderMapper.update(patrolOrderDO, lqw);
        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason("同意");
        reqDTO.setBusinessId(createReqVO.getId().toString());
        reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId())));
        reqDTO.setId(createReqVO.getProcTaskId());
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        if (commonResult.isError()) {
            log.error("盘点工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("盘点工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        if (!now.isBefore(patrolOrderDO1.getCompleteStartTime())) {
            BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
            dto.setUserId(createReqVO.getUserId());
            dto.setProcessInstanceId(createReqVO.getInstanceId());
            dto.setUserCurrentId(createReqVO.getUserId());
            CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
            if (taskApi.isSuccess()) {
                BpmTaskHandleReqDTO reqDTOs = new BpmTaskHandleReqDTO();
                System.out.println(taskApi.getData());
                reqDTOs.setUserId(createReqVO.getUserId());
                reqDTOs.setId(taskApi.getData().getId());
                reqDTOs.setResult(1);
                reqDTOs.setReason("同意");
                reqDTOs.setBusinessId(createReqVO.getId().toString());
                reqDTOs.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId())));
                // 通过审批操作
                CommonResult<TaskRespResultDTO> commonResults = bpmTaskApi.approveResult(reqDTOs);
            }
        }
        return true;
    }

    @Override
    public Boolean transferOrder(PatrolOrderSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        CheckOrderDO patrolOrderDO = new CheckOrderDO();
        patrolOrderDO.setUserId(createReqVO.getUserId());
        CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(createReqVO.getUserId());
        if (ObjectUtil.isNotEmpty(user.getData())) {
            patrolOrderDO.setUserName(user.getData().getNickname());
        }
        LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDO::getId, createReqVO.getId());
        int update = checkOrderMapper.update(patrolOrderDO, lqw);

        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason("同意");
        reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId())));
        CommonResult<Boolean> commonResult = bpmTaskApi.transferTask(createReqVO.getProcTaskId(), "同意转单", createReqVO.getUserId(), loginUser.getId());
        if (commonResult.isError()) {
            log.error("盘点工单事件: [{}] 转单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("盘点工单事件: [{}] 转单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        return true;
    }

    @Override
    public String handlerMaintenance(CheckOrderHandleRespVO handleReqVO) {
        //获取数据，如果是盘亏，需要新增一条告警记录。如果是盘赢和正常，则修改状态，最后全部设备都处理了，则更新工作流数据
        if (ObjectUtil.isNotEmpty(handleReqVO.getOrderDeviceDOList()) && handleReqVO.getOrderDeviceDOList().size() > 0) {
            handleReqVO.getOrderDeviceDOList().stream().forEach(e -> {
                if (e.getStatus() == 3) {
                    //生成告警记录
                    CheckEventAlarmDO checkEventAlarmDO = new CheckEventAlarmDO();
                    checkEventAlarmDO.setStatus(DictTypeConstants.ALARM_HANDLE_NOT_STATUS.toString());
                    checkEventAlarmDO.setAlarmCode("bp" + System.currentTimeMillis());
                    checkEventAlarmDO.setKeepWatchTime(LocalDateTime.now());
                    checkEventAlarmDO.setAlarmContent("盘亏数据生成一张工单,内容:" + e.getRemarks() + "!");
                    checkEventAlarmDO.setAlarmTime(LocalDateTime.now());
                    checkEventAlarmDO.setStatus("0");
                    checkEventAlarmDO.setAssetName(e.getAccountDO().getPropertyName());
                    checkEventAlarmDO.setAssetNumber(e.getAccountDO().getPropertyCode());
                    checkEventAlarmMapper.insert(checkEventAlarmDO);
                }
                //修改状态
                CheckOrderDeviceDO checkOrderDeviceDO = new CheckOrderDeviceDO();
                checkOrderDeviceDO.setStatus(e.getStatus());
                checkOrderDeviceDO.setCheckStatus(1);
                checkOrderDeviceDO.setRemarks(e.getRemarks());
                LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true, CheckOrderDeviceDO::getId, e.getId());
                checkOrderDeviceMapper.update(checkOrderDeviceDO, lqw);
            });
        }
        //判断是否资产都已经盘点完了。如果盘点完了则更新工作流。再根据时间去确定超时，正常，状态
        LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, CheckOrderDeviceDO::getOrderId, handleReqVO.getId());
        lqw.eq(true, CheckOrderDeviceDO::getStatus, "0");
        Long total = checkOrderDeviceMapper.selectCount(lqw);
        CheckOrderDO checkOrderDO1 = checkOrderMapper.selectById(handleReqVO.getId());
        //当待盘的数量减少为0.则代表数量都已经盘点了。则可以修改工作流的状态
        if (total < 1) {
            Integer status = DictTypeConstants.COMPLETED_NORMALLY_STATUS;
            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(checkOrderDO1.getCompleteEndTime())) {
                //正常完成
                //处理数据
                BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                reqDTO.setResult(1);
                reqDTO.setReason("同意");
                reqDTO.setBusinessId(checkOrderDO1.getId().toString());
                reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", checkOrderDO1.getUserId())));
                reqDTO.setId(handleReqVO.getProcTaskId());
                CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
                if (commonResult.isError()) {
                    log.error("盘点工单事件: [{}] 处理工单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
                    throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
                }
            } else {
                //超时完成
                status = DictTypeConstants.TIMEOUT_COMPLETED_STATUS;
            }
            CheckOrderDO checkOrderDO = new CheckOrderDO();
            checkOrderDO.setStatus(status);
            checkOrderDO.setTaskEndTime(LocalDateTime.now());
            LambdaQueryWrapper<CheckOrderDO> checkDO = Wrappers.lambdaQuery();
            checkDO.eq(true, CheckOrderDO::getId, handleReqVO.getId());
            checkOrderMapper.update(checkOrderDO, checkDO);
        }
        return null;
    }

    @Override
    public PageResult<CheckOrderDO> getPatrolOrderAccountPage(CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderMapper.selectLeftPage(pageReqVO);
        return pageResult;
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
        AtomicReference<Boolean> result = new AtomicReference<>(true);
        //批量暂停,先判断是否存在处理中,如果都是处理中，则修改状态，否则报出错误
        if (ObjectUtil.isNotEmpty(createReqVO) && createReqVO.size() > 0) {
            createReqVO.stream().forEach(e -> {
                if (!DictTypeConstants.PROCESS_PROGRESS_STATUS.equals(e.getStatus())) {
                    result.set(false);
                }
            });
            if (result.get()) {
                createReqVO.stream().forEach(e -> {
                    CheckOrderDO checkOrderDO = new CheckOrderDO();
                    checkOrderDO.setStatus(DictTypeConstants.PAUSED_STATUS);
                    LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, CheckOrderDO::getId, e.getId());
                    checkOrderMapper.update(checkOrderDO, lqw);
                });
            } else {
                throw exception(CHECK_PLAN_SUSPEND_DATA_NOT_EXISTS);
            }

        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean recoveryBatchOrder(List<PatrolOrderSaveReqVO> createReqVO) {
        AtomicReference<Boolean> result = new AtomicReference<>(true);
        //批量恢复,先判断是否存在暂停中,如果都是暂停中，则修改状态，否则报出错误
        if (ObjectUtil.isNotEmpty(createReqVO) && createReqVO.size() > 0) {
            createReqVO.stream().forEach(e -> {
                if (!DictTypeConstants.PAUSED_STATUS.equals(e.getStatus())) {
                    result.set(false);
                }
            });
            if (result.get()) {
                createReqVO.stream().forEach(e -> {
                    CheckOrderDO checkOrderDO = new CheckOrderDO();
                    checkOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
                    LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, CheckOrderDO::getId, e.getId());
                    checkOrderMapper.update(checkOrderDO, lqw);
                });
            } else {
                throw exception(CHECK_PLAN_RECOVERY_DATA_NOT_EXISTS);
            }

        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelBatchOrder(List<PatrolOrderSaveReqVO> createReqVO) {
        AtomicReference<Boolean> result = new AtomicReference<>(true);
        //批量取消工单
        if (ObjectUtil.isNotEmpty(createReqVO) && createReqVO.size() > 0) {
            createReqVO.stream().forEach(e -> {
                if (e.getStatus() > DictTypeConstants.PAUSED_STATUS) {
                    result.set(false);
                }
            });
            if (result.get()) {
                createReqVO.stream().forEach(e -> {
                    CheckOrderDO checkOrderDO = new CheckOrderDO();
                    checkOrderDO.setStatus(DictTypeConstants.CANCELLED_STATUS);
                    LambdaQueryWrapper<CheckOrderDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, CheckOrderDO::getId, e.getId());
                    checkOrderMapper.update(checkOrderDO, lqw);
                    //先修改状态，再更新工作流流程
                    //工作流
                    bpmProcessInstanceApi.cancelProcessInstanceByStartUser(e.getInstanceId(), "取消");
                });

            } else {
                throw exception(CHECK_PLAN_DATA_NOT_EXISTS);
            }

        }
        return true;
    }

    @Override
    public String handlerStatusOrder(CheckOrderHandleRespVO handleReqVO) {
        CheckOrderDO checkOrderDO = checkOrderMapper.selectById(handleReqVO.getId());
        if (ObjectUtil.isNotEmpty(checkOrderDO)) {
            if (DictTypeConstants.PENDING_PROCESS_STATUS.equals(checkOrderDO.getStatus())) {
                LocalDateTime now = LocalDateTime.now();
                checkOrderDO.setTaskStartTime(now);
                checkOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
                checkOrderMapper.updateById(checkOrderDO);
                //将工作流的状态更改为数据
                //工作流
                BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                reqDTO.setResult(1);
                reqDTO.setReason("同意");
                reqDTO.setBusinessId(checkOrderDO.getId().toString());
                reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", checkOrderDO.getUserId())));
                reqDTO.setId(handleReqVO.getProcTaskId());
                CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
                if (commonResult.isError()) {
                    log.error("盘点工单事件: [{}] 开始盘点工单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
                    throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
                }
                if (ObjectUtils.isEmpty(commonResult.getData())) {
                    log.error("盘点工单事件: [{}] 开始盘点工单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
                }
            }
        }
        return null;
    }

    @Override
    public void updatePatrolOrderStatus() {
        log.info("开始执行盘点工单状态更新");

        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);

        List<CheckOrderDO> list = checkOrderMapper.selectList(Wrappers.<CheckOrderDO>lambdaQuery().lt(CheckOrderDO::getCompleteStartTime, LocalDateTime.now()).eq(CheckOrderDO::getStatus, DictTypeConstants.NOT_START_STATUS));

        if (ObjectUtil.isNotEmpty(list)) {
            list.forEach(order -> {
                // 设置租户上下文
                TenantContextHolder.setTenantId(order.getTenantId());

                // 获取默认流程发起人
                AdminUserRespDTO processUser = adminUserApi.getProcessUser().getUncheckedData();
                SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser().setId(processUser.getId()).setUserType(UserTypeEnum.ADMIN.getValue()));

                // 获取任务信息
                BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
                dto.setUserId(order.getUserId());
                dto.setProcessInstanceId(order.getInstanceId());
                dto.setUserCurrentId(order.getUserId());

                CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
                if (taskApi.isSuccess()) {
                    log.info("工单[{}]获取到任务信息", order.getId());

                    BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                    reqDTO.setUserId(order.getUserId());
                    reqDTO.setId(taskApi.getData().getId());
                    reqDTO.setResult(1);
                    reqDTO.setReason("同意");
                    reqDTO.setBusinessId(order.getId().toString());
                    reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", order.getUserId())));

                    // 通过审批操作
                    CommonResult<TaskRespResultDTO> approveResult = bpmTaskApi.approveResult(reqDTO);
                    if (approveResult.isSuccess()) {
                        // 如果工作流修改成功,则同步业务状态
                        order.setStatus(DictTypeConstants.PENDING_PROCESS_STATUS);
                        checkOrderMapper.updateById(order);
                        log.info("工单[{}]状态更新成功", order.getId());
                    } else {
                        log.warn("工单[{}]审批失败", order.getId());
                    }
                }
            });
        }

        log.info("盘点工单状态更新完成,处理数量:{}", list.size());
    }

    @Override
    public void handlerCompleted() {
        log.info("开始执行盘点工单完成状态处理");

        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);

        // 查询待处理和处理中的工单
        List<CheckOrderDO> list = checkOrderMapper.selectList(Wrappers.<CheckOrderDO>lambdaQuery().eq(CheckOrderDO::getStatus, DictTypeConstants.PENDING_PROCESS_STATUS).or().eq(CheckOrderDO::getStatus, DictTypeConstants.PROCESS_PROGRESS_STATUS));

        if (ObjectUtil.isNotEmpty(list)) {
            LocalDateTime now = LocalDateTime.now();

            list.forEach(order -> {
                // 设置租户上下文
                TenantContextHolder.setTenantId(order.getTenantId());

                // 获取默认流程发起人
                AdminUserRespDTO processUser = adminUserApi.getProcessUser().getUncheckedData();
                SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser().setId(processUser.getId()).setUserType(UserTypeEnum.ADMIN.getValue()));

                // 检查是否超时未完成
                if (!order.getCompleteEndTime().plusHours(48).isBefore(now)) {
                    // 获取任务信息
                    BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
                    dto.setUserId(order.getUserId());
                    dto.setProcessInstanceId(order.getInstanceId());
                    dto.setUserCurrentId(order.getUserId());

                    CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
                    if (taskApi.isSuccess()) {
                        log.info("盘点工单[{}]获取到任务信息", order.getId());

                        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                        reqDTO.setUserId(order.getUserId());
                        reqDTO.setId(taskApi.getData().getId());
                        reqDTO.setResult(3);  // 超时结果
                        reqDTO.setReason("同意");
                        reqDTO.setBusinessId(order.getId().toString());
                        reqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", order.getUserId())));

                        // 通过审批操作
                        bpmTaskApi.approveResult(reqDTO);

                        // 更新工单状态为超时未完成
                        order.setStatus(DictTypeConstants.TIMEOUT_NOT_COMPLETED_STATUS);
                        checkOrderMapper.updateById(order);
                    }
                }
            });
        }

        log.info("盘点工单完成状态处理完成,处理数量:{}", list.size());
    }
}
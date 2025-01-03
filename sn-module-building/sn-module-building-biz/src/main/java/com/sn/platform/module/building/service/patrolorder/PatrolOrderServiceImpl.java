package com.sn.platform.module.building.service.patrolorder;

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
import com.sn.platform.module.building.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceTypeRespVO;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.building.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.building.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产巡更工单 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
@Slf4j
public class PatrolOrderServiceImpl implements PatrolOrderService {

    @Resource
    private PatrolOrderMapper patrolOrderMapper;
    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataApi dictDataApi;

    @Override
    public Long createPatrolOrder(PatrolOrderSaveReqVO createReqVO) {
        // 插入
        PatrolOrderDO patrolOrder = BeanUtils.toBean(createReqVO, PatrolOrderDO.class);
        patrolOrderMapper.insert(patrolOrder);

        // 返回
        return patrolOrder.getId();
    }

    public Long createPatrolData(PatrolOrderSaveReqVO createReqVO) {
        Long patrolOrder = this.createPatrolOrder(createReqVO);
        //将数据关联到设备
        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        // 工作流派单人参数赋值
        Set<Long> longs = new HashSet<>();
        longs.add(1L);
        Map<String, Object> processVariables = new HashMap<>();
        processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), longs);
        processInstanceCreateReqDTO.setBusinessKey(patrolOrder.toString());
        processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.PROPERTY_PATROL_ORDER_FLOW.getKey());
        CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
        if (rpcResult.isError()) {
            log.error("创建工作流失败: [{}]", rpcResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
        }

        //修改下工作流的编号
        createReqVO.setId(patrolOrder);
        createReqVO.setInstanceId(rpcResult.getData());
        this.updatePatrolOrder(createReqVO);
        if (DictTypeConstants.PROPERTY_EXECUTOR_USER_YES_STATUS.toString().equals(createReqVO.getPatrolStatus().toString())) {
            BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
            dto.setUserId(1825725787995918337L);
            dto.setProcessInstanceId(rpcResult.getData());
            CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
            BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
            System.out.println(taskApi.getData());
            reqDTO.setId(taskApi.getData().getId());
            reqDTO.setResult(1);
            reqDTO.setReason("同意");
            reqDTO.setBusinessId(patrolOrder.toString());
            reqDTO.setVariables(
                    MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getPlanUserId()))
            );
            // 通过审批操作
            CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
            System.out.println(commonResult.getData());
        }

        return patrolOrder;
    }

    @Override
    public void updatePatrolOrder(PatrolOrderSaveReqVO updateReqVO) {
        // 校验存在
        validatePatrolOrderExists(updateReqVO.getId());
        // 更新
        PatrolOrderDO updateObj = BeanUtils.toBean(updateReqVO, PatrolOrderDO.class);
        patrolOrderMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolOrder(Long id) {
        // 校验存在
        validatePatrolOrderExists(id);
        // 删除
        patrolOrderMapper.deleteById(id);
    }

    private void validatePatrolOrderExists(Long id) {
        if (patrolOrderMapper.selectById(id) == null) {
            throw exception(PATROL_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public PatrolOrderDO getPatrolOrder(Long id) {
        PatrolOrderDO patrolOrderDO = patrolOrderMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(patrolOrderDO)) {
            LambdaQueryWrapper<PatrolOrderDeviceDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, PatrolOrderDeviceDO::getOrderId, patrolOrderDO.getId());
            patrolOrderDO.setPatrolOrderDeviceDOList(patrolOrderDeviceMapper.selectList(lqw));
            if (ObjectUtil.isNotEmpty(patrolOrderDO.getUserId())) {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(patrolOrderDO.getUserId());
                if (user.isSuccess()) {
                    patrolOrderDO.setUserName(user.getData().getNickname());
                }
            }
        }

        return patrolOrderDO;
    }

    @Override
    public PageResult<PatrolOrderDO> getPatrolOrderPage(PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderDO> pageResult = patrolOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageResult.getList()) && pageResult.getList().size() > 0) {
            pageResult.getList().stream().forEach(e -> {
                PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(e.getId());
                e.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
                e.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
                e.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
                e.setReportExceptionsTotal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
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
    public PageResult<PatrolOrderDO> getMyPatrolOrderPage(PatrolOrderPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (ObjectUtil.isNotEmpty(loginUser)) {
            pageReqVO.setUserId(loginUser.getId());
        }
        PageResult<PatrolOrderDO> pageResult = patrolOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageResult.getList()) && pageResult.getList().size() > 0) {
            pageResult.getList().stream().forEach(e -> {
                PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(e.getId());
                e.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
                e.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
                e.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
                e.setReportExceptionsTotal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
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
    public List<PatrolOrderReportRespVO> getMyPatrolOrderList(PatrolOrderListReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (ObjectUtil.isNotEmpty(loginUser)) {
            pageReqVO.setUserId(loginUser.getId());
        }
        List<PatrolOrderReportRespVO> list = new ArrayList<>();
        List<PatrolOrderDO> pageResult = patrolOrderMapper.selectListByReqVO(pageReqVO);
        pageResult.forEach(e -> {
            // 更新
            PatrolOrderReportRespVO updateObj = BeanUtils.toBean(e, PatrolOrderReportRespVO.class);
            PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(e.getId());
            updateObj.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
            updateObj.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
            updateObj.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
            updateObj.setReportExceptionsTotal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
            if (updateObj.getPatrolAssetsTotal() == 0) {
                updateObj.setCompletionRate(0);
            } else {
                updateObj.setCompletionRate(updateObj.getPatrolledAssetsTotal() / updateObj.getPatrolAssetsTotal() * 100);
            }
            CommonResult<DictDataRespDTO> propertyPatrolOrderStatus = dictDataApi.getDictData("property_patrol_order_status", e.getStatus().toString());
            if (propertyPatrolOrderStatus.isSuccess()) {
                updateObj.setStatusName(propertyPatrolOrderStatus.getData().getLabel());
            }
            list.add(updateObj);
        });
        return list;
    }

    @Override
    public PageResult<PatrolOrderReportRespVO> getPatrolOrderNumPage(PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderReportRespVO> voPageResult = new PageResult<>();
        List<PatrolOrderReportRespVO> list = new ArrayList<>();
        PageResult<PatrolOrderDO> pageResult = patrolOrderMapper.selectPage(pageReqVO);
        voPageResult.setTotal(pageResult.getTotal());
        pageResult.getList().forEach(e -> {
            // 更新
            PatrolOrderReportRespVO updateObj = BeanUtils.toBean(e, PatrolOrderReportRespVO.class);
            PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(e.getId());
            updateObj.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
            updateObj.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
            updateObj.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
            updateObj.setReportExceptionsTotal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
            if (updateObj.getPatrolAssetsTotal() == 0) {
                updateObj.setCompletionRate(0);
            } else {
                updateObj.setCompletionRate(updateObj.getPatrolledAssetsTotal() / updateObj.getPatrolAssetsTotal() * 100);
            }
            list.add(updateObj);
        });
        voPageResult.setList(list);
        return voPageResult;
    }

    @Override
    public List<PatrolOrderReportRespVO> getPatrolOrderNumList(PatrolOrderListReqVO pageReqVO) {
        List<PatrolOrderReportRespVO> list = new ArrayList<>();
        List<PatrolOrderDO> pageResult = patrolOrderMapper.selectListByReqVO(pageReqVO);
        pageResult.forEach(e -> {
            // 更新
            PatrolOrderReportRespVO updateObj = BeanUtils.toBean(e, PatrolOrderReportRespVO.class);
            PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(e.getId());
            updateObj.setPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
            updateObj.setPatrolledAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
            updateObj.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
            updateObj.setReportExceptionsTotal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
            if (updateObj.getPatrolAssetsTotal() == 0) {
                updateObj.setCompletionRate(0);
            } else {
                updateObj.setCompletionRate(updateObj.getPatrolledAssetsTotal() / updateObj.getPatrolAssetsTotal() * 100);
            }
            CommonResult<DictDataRespDTO> propertyPatrolOrderStatus = dictDataApi.getDictData("property_patrol_order_status", e.getStatus().toString());
            if (propertyPatrolOrderStatus.isSuccess()) {
                updateObj.setStatusName(propertyPatrolOrderStatus.getData().getLabel());
            }
            list.add(updateObj);
        });
        return list;
    }

    @Override
    public Boolean cancelOrder(PatrolOrderSaveReqVO createReqVO) {
        PatrolOrderDO patrolOrderSaveReqVO = new PatrolOrderDO();
        patrolOrderSaveReqVO.setStatus(DictTypeConstants.CANCELLED_STATUS);
        LambdaQueryWrapper<PatrolOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolOrderDO::getId, createReqVO.getId());
        int update = patrolOrderMapper.update(patrolOrderSaveReqVO, lqw);
        //工作流
        bpmProcessInstanceApi.cancelProcessInstanceByStartUser(createReqVO.getInstanceId(), "取消");
        return true;
    }

    @Override
    public Boolean dispatchTransferOrder(PatrolOrderSaveReqVO createReqVO) {
        LocalDateTime now = LocalDateTime.now();
        PatrolOrderDO patrolOrderDO1 = patrolOrderMapper.selectById(createReqVO.getId());
        PatrolOrderDO patrolOrderDO = new PatrolOrderDO();
        patrolOrderDO.setUserId(createReqVO.getUserId());
        patrolOrderDO.setUserName(createReqVO.getUserName());
        LambdaQueryWrapper<PatrolOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolOrderDO::getId, createReqVO.getId());
        if (ObjectUtil.isNotEmpty(patrolOrderDO1)) {
            if (now.isBefore(patrolOrderDO1.getCompleteStartTime())) {
                patrolOrderDO.setStatus(DictTypeConstants.NOT_START_STATUS);
            } else {
                patrolOrderDO.setStatus(DictTypeConstants.PENDING_PROCESS_STATUS);
                //获取工单状态

            }
        }
        int update = patrolOrderMapper.update(patrolOrderDO, lqw);

        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason("同意");
        reqDTO.setBusinessId(createReqVO.getId().toString());
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId()))
        );
        reqDTO.setId(createReqVO.getProcTaskId());
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        if (commonResult.isError()) {
            log.error("巡更工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("巡更工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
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
                reqDTOs.setVariables(
                        MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId()))
                );
                // 通过审批操作
                CommonResult<TaskRespResultDTO> commonResults = bpmTaskApi.approveResult(reqDTOs);
            }
        }

        return true;
    }

    @Override
    public Boolean transferOrder(PatrolOrderSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        PatrolOrderDO patrolOrderDO = new PatrolOrderDO();
        patrolOrderDO.setUserId(createReqVO.getUserId());
        CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(createReqVO.getUserId());
        if (ObjectUtil.isNotEmpty(user.getData())) {
            patrolOrderDO.setUserName(user.getData().getNickname());
        }
        LambdaQueryWrapper<PatrolOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolOrderDO::getId, createReqVO.getId());
        int update = patrolOrderMapper.update(patrolOrderDO, lqw);
        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason("同意");
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", createReqVO.getUserId()))
        );
        CommonResult<Boolean> commonResult = bpmTaskApi.transferTask(createReqVO.getProcTaskId(), "同意转单", createReqVO.getUserId(), loginUser.getId());
        if (commonResult.isError()) {
            log.error("巡更工单事件: [{}] 转单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("巡更工单事件: [{}] 转单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        return true;
    }

    @Override
    public String handlerMaintenance(PatrolOrderHandleReqVO handleReqVO) {
        //获取视频巡更任务完成状态，更新数据-状态。
        //数据整合，拿到最新状态更新工作流
        //修改状态
        LocalDateTime now = LocalDateTime.now();
        PatrolOrderDeviceDO patrolOrderDeviceDO = new PatrolOrderDeviceDO();
        patrolOrderDeviceDO.setStatus(1);
        patrolOrderDeviceDO.setEndTime(now);
        patrolOrderDeviceDO.setStartTime(now.minusSeconds(30));
        LambdaQueryWrapper<PatrolOrderDeviceDO> lqws = Wrappers.lambdaQuery();
        lqws.eq(true, PatrolOrderDeviceDO::getId, handleReqVO.getPatrolOrderDeviceId());
        patrolOrderDeviceMapper.update(patrolOrderDeviceDO, lqws);
        return null;
    }

    @Override
    public PageResult<PatrolOrderDO> getPatrolOrderAccountPage(PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderDO> pageResult = patrolOrderMapper.selectLeftPage(pageReqVO);
        return pageResult;
    }

    @Override
    public List<PatrolOrderDO> getPatrolOrderList(PatrolOrderPageReqVO pageReqVO) {
//        List<PatrolOrderDO> list=patrolOrderMapper.selectListByReqVO(pageReqVO);
        return null;
    }

    @Override
    public Boolean handlerStartsOrder(PatrolOrderSaveReqVO createReqVO) {
        PatrolOrderDO patrolOrderDO = patrolOrderMapper.selectById(createReqVO.getId());
        if (ObjectUtil.isNotEmpty(patrolOrderDO)) {
            if (DictTypeConstants.PENDING_PROCESS_STATUS.equals(patrolOrderDO.getStatus())) {
                LocalDateTime now = LocalDateTime.now();
                patrolOrderDO.setTaskStartTime(now);
                patrolOrderDO.setStatus(DictTypeConstants.PROCESS_PROGRESS_STATUS);
                patrolOrderMapper.updateById(patrolOrderDO);
                //将工作流的状态更改为数据

                //工作流
                BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                reqDTO.setResult(1);
                reqDTO.setReason("同意");
                reqDTO.setBusinessId(patrolOrderDO.getId().toString());
                reqDTO.setVariables(
                        MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", patrolOrderDO.getUserId()))
                );
                reqDTO.setId(createReqVO.getProcTaskId());
                reqDTO.setUserId(patrolOrderDO.getUserId());
                CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
                if (commonResult.isError()) {
                    log.error("巡更工单事件: [{}] 巡更开始异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
                    throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
                }
                if (ObjectUtils.isEmpty(commonResult.getData())) {
                    log.error("巡更工单事件: [{}] 巡更开始结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
                }
            }
        }
        return true;
    }

    @Override
    public PatrolOrderStatisticsRespVO getPatrolOrderAccountStatistics(Long id) {
        PatrolOrderStatisticsRespVO respVO = new PatrolOrderStatisticsRespVO();
        PatrolOrderDO patrolOrder = this.getPatrolOrder(id);
        if (ObjectUtil.isNotEmpty(patrolOrder)) {
            PatrolOrderDeviceTypeRespVO patrolOrderDeviceTypeRespVO = patrolOrderDeviceMapper.selectTotalByOrderId(patrolOrder.getId());
            respVO.setAssetsTotal(patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolAssetsTotal() : 0);
            respVO.setAssetsNormal(patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPatrolledAssetsTotal() : 0);
            respVO.setAssetsAbnormal(patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() != null ? patrolOrderDeviceTypeRespVO.getReportExceptionsTotal() : 0);
            respVO.setPendingPatrolAssetsTotal(patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() != null ? patrolOrderDeviceTypeRespVO.getPendingPatrolAssetsTotal() : 0);
            if (ObjectUtil.isNotEmpty(patrolOrder.getTaskStartTime()) && ObjectUtil.isNotEmpty(patrolOrder.getTaskEndTime())) {
                long hoursDiff = ChronoUnit.MINUTES.between(patrolOrder.getTaskStartTime(), patrolOrder.getTaskEndTime());
                respVO.setTaskTime(hoursDiff);
            } else {
                respVO.setTaskTime(0L);
            }
        }

        return respVO;
    }

    @Override
    public String handlerPatrolReport(PatrolOrderHandleReqVO handleReqVO) {
        PatrolOrderDO patrolOrderDO = patrolOrderMapper.selectById(handleReqVO.getId());
        if (ObjectUtil.isNotEmpty(patrolOrderDO)) {
            BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(patrolOrderDO.getCompleteEndTime())) {
                //正常完成
                patrolOrderDO.setStatus(DictTypeConstants.COMPLETED_NORMALLY_STATUS);
                reqDTO.setResult(1);
            } else {
                //超时完成
                patrolOrderDO.setStatus(DictTypeConstants.TIMEOUT_COMPLETED_STATUS);
                reqDTO.setResult(2);
            }
            patrolOrderDO.setTaskEndTime(now);
            patrolOrderDO.setReportInfo(handleReqVO.getReportInfo());
            patrolOrderMapper.updateById(patrolOrderDO);
            //工作流

            reqDTO.setReason("同意");
            reqDTO.setBusinessId(patrolOrderDO.getId().toString());
            reqDTO.setVariables(
                    MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", patrolOrderDO.getUserId()))
            );
            reqDTO.setId(handleReqVO.getProcTaskId());
            reqDTO.setUserId(patrolOrderDO.getUserId());
            CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
            if (commonResult.isError()) {
                log.error("巡更工单事件: [{}] 处理巡更报告工单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
                throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
            }
            if (ObjectUtils.isEmpty(commonResult.getData())) {
                log.error("巡更工单事件: [{}] 处理巡更报告工单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
            }
        }
        return null;
    }

    @Override
    public void handlerCompleted() {
        log.info("开始执行工单完成状态处理");

        // 忽略租户查询所有数据
        TenantContextHolder.setIgnore(true);

        // 查询待处理和处理中的工单
        List<PatrolOrderDO> list = patrolOrderMapper.selectList(
                Wrappers.<PatrolOrderDO>lambdaQuery()
                        .eq(PatrolOrderDO::getStatus, DictTypeConstants.PENDING_PROCESS_STATUS)
                        .or()
                        .eq(PatrolOrderDO::getStatus, DictTypeConstants.PROCESS_PROGRESS_STATUS)
        );

        if (ObjectUtil.isNotEmpty(list)) {
            LocalDateTime now = LocalDateTime.now();

            list.forEach(order -> {
                // 设置租户上下文
                TenantContextHolder.setTenantId(order.getTenantId());

                // 获取默认流程发起人
                AdminUserRespDTO processUser = adminUserApi.getProcessUser().getUncheckedData();
                SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser()
                        .setId(processUser.getId())
                        .setUserType(UserTypeEnum.ADMIN.getValue()));

                // 检查是否超时未完成
                if (!order.getCompleteEndTime().plusHours(48).isBefore(now)) {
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
                        reqDTO.setResult(3);  // 超时结果
                        reqDTO.setReason("同意");
                        reqDTO.setBusinessId(order.getId().toString());
                        reqDTO.setVariables(
                                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(),
                                        String.format("[%s]", order.getUserId()))
                        );

                        // 通过审批操作
                        CommonResult<TaskRespResultDTO> approveResult = bpmTaskApi.approveResult(reqDTO);
                        if (approveResult.isSuccess()) {
                            // 更新工单状态为超时未完成
                            order.setStatus(DictTypeConstants.TIMEOUT_NOT_COMPLETED_STATUS);
                            patrolOrderMapper.updateById(order);
                            log.info("工单[{}]已更新为超时未完成状态", order.getId());
                        }
                    }
                }
            });
        }

        log.info("工单完成状态处理完成,处理数量:{}", list.size());
    }

}
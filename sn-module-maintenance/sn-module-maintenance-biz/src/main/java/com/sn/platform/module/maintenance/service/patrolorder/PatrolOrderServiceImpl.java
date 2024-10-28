package com.sn.platform.module.maintenance.service.patrolorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.cron.pattern.CronPatternUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.*;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventLevelEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderHandlingReqVo;
import com.sn.platform.module.maintenance.convert.patrolorder.PatrolOrderConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolorderdeitems.PatrolOrderDeitemsMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolplan.PatrolPlanMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolplandevice.PatrolPlanDeviceMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolstandarditems.PatrolStandardItemsMapper;
import com.sn.platform.module.maintenance.enums.DataTypeConstants;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.service.patrolorderdevice.PatrolOrderDeviceService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

/**
 * 巡检工单记录管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
@Slf4j
@AllArgsConstructor
public class PatrolOrderServiceImpl implements PatrolOrderService {

    @Resource
    private PatrolOrderMapper patrolOrderMapper;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;
    @Resource
    private PatrolOrderDeitemsMapper patrolOrderDeitemsMapper;
    @Resource
    private PatrolPlanMapper patrolPlanMapper;
    @Resource
    private PatrolOrderDeviceService patrolOrderDeviceService;
    @Resource
    private PatrolPlanDeviceMapper patrolPlanDeviceMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private CenterOrderApi centerOrderApi;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private AdminUserApi adminUserApi;
    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Resource
    private PatrolStandardItemsMapper patrolStandardItemsMapper;

    public PatrolOrderServiceImpl() {
    }

    @Override
    public Long createPatrolOrder(PatrolOrderCreateReqVO createReqVO) {
        // 插入
        PatrolOrderDO patrolOrder = PatrolOrderConvert.INSTANCE.convert(createReqVO);
        patrolOrderMapper.insert(patrolOrder);
        // 返回
        return patrolOrder.getId();
    }

    @Override
    public void updatePatrolOrder(PatrolOrderUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolOrderExists(updateReqVO.getId());
        // 更新
        PatrolOrderDO updateObj = PatrolOrderConvert.INSTANCE.convert(updateReqVO);
        patrolOrderMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolOrder(Long id) {
        // 校验存在
        validatePatrolOrderExists(id);
        // 删除
        patrolOrderMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private PatrolOrderDO validatePatrolOrderExists(Long id) {
        PatrolOrderDO result = patrolOrderMapper.selectById(id);
        if (result == null) {
            throw exception(PATROL_ORDER_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPatrolOrder(Set<Long> ids) {
        // 校验存在
        validatePatrolOrderExists(ids);
        // 删除
        patrolOrderMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PatrolOrderDO> validatePatrolOrderExists(Set<Long> ids) {
        List<PatrolOrderDO> resultList = patrolOrderMapper
                .selectList(PatrolOrderDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(PatrolOrderDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    PATROL_ORDER_NOT_EXISTS.getCode(),
                    PATROL_ORDER_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PatrolOrderRespVO getPatrolOrder(Long id) {
        PatrolOrderRespVO patrolOrderRespVO=PatrolOrderConvert.INSTANCE.convert(patrolOrderMapper.selectById(id));
        LambdaQueryWrapper<PatrolOrderDeviceDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,PatrolOrderDeviceDO::getOrderId,id);
        List<PatrolOrderDeviceDO> list=patrolOrderDeviceMapper.selectList(lqw);
        if (list.size()>0){
            for (PatrolOrderDeviceDO te:list) {
                te.setDeviceRespDTO(deviceApi.getDevice(te.getDeviceId()).getData());
            }
            patrolOrderRespVO.setPatrolOrderDeviceList(list);
        }
        patrolOrderRespVO.setPatrolPlanDO(patrolPlanMapper.selectById(patrolOrderRespVO.getPlanId()));
        return patrolOrderRespVO;
    }

    @Override
    public List<PatrolOrderDO> getPatrolOrderList(Collection<Long> ids) {
        return patrolOrderMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolOrderRespVO> getPatrolOrderPage(PatrolOrderPageReqVO pageReqVO) {
        //构建一体化平台需要分类状态
        buildParamYth(pageReqVO);
        PageResult<PatrolOrderRespVO> pageResult=PatrolOrderConvert.INSTANCE.convertPage(patrolOrderMapper.selectPage(pageReqVO));
        if (pageResult.getList().size()>0){
            pageResult.getList().stream().forEach(e -> {
                LambdaQueryWrapper<PatrolOrderDeviceDO> lqw = new LambdaQueryWrapper<>();
                lqw.eq(true, PatrolOrderDeviceDO::getOrderId, e.getId());
                e.setTotalDeviceSize(patrolOrderDeviceMapper.selectCount(lqw).intValue());
                LambdaQueryWrapper<PatrolOrderDeviceDO> te = Wrappers.lambdaQuery();
                te.eq(true, PatrolOrderDeviceDO::getOrderId, e.getId());
                te.eq(true, PatrolOrderDeviceDO::getStatus,DataTypeConstants.MAINTENANCE_ORDER_ONTCHECKED_TYPE);
                e.setOntCheckedDeviceSize(patrolOrderDeviceMapper.selectCount(te).intValue());
                LambdaQueryWrapper<PatrolOrderDeviceDO> de = Wrappers.lambdaQuery();
                de.eq(true, PatrolOrderDeviceDO::getOrderId, e.getId());
                de.eq(true, PatrolOrderDeviceDO::getStatus, DataTypeConstants.MAINTENANCE_CHECKED_TYPE);
                e.setCheckedDeviceSize(patrolOrderDeviceMapper.selectCount(de).intValue());
            });
        }

        return pageResult;
    }

    private void buildParamYth(PatrolOrderPageReqVO pageReqVO) {
        if (pageReqVO.getType() != null) {
            if (pageReqVO.getType() == 0) {
                pageReqVO.setStatusList(new ArrayList<Integer>(){{
                    add(0);
                    add(1);
                    add(2);
                }});
            }
            if (pageReqVO.getType() == 2) {
                pageReqVO.setStatusList(new ArrayList<Integer>(){{
                    add(3);
                }});
            }
        }
    }

    @Override
    public List<PatrolOrderDO> getPatrolOrderList(PatrolOrderExportReqVO exportReqVO) {
        return patrolOrderMapper.selectList(exportReqVO);
    }

    @Override
    public List<PatrolOrderDO> getAllPatrolOrderList() {
        return patrolOrderMapper.selectList(new PatrolOrderExportReqVO());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean approveMaintenance(PatrolMaintenanceReqVO reqVO) {
        //修改工单的状态
        LambdaQueryWrapper<PatrolOrderDO> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(true, PatrolOrderDO::getId, reqVO.getId());
        PatrolOrderDO patrolOrderDO = patrolOrderMapper.selectOne(lambdaQueryWrapper);
        if (patrolOrderDO != null) {
            patrolOrderDO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue()));
            patrolOrderDO.setCompleteEndTime(LocalDateTime.now());
            patrolOrderMapper.updateById(patrolOrderDO);
        }
        TemplateOrderHandlingReqVo reqDTO=new TemplateOrderHandlingReqVo();
        //测试数据
        reqDTO.setId(reqVO.getProcTaskId());
        reqDTO.setResult(1);
        reqDTO.setReason(reqVO.getReason());
        reqDTO.setBusinessId(String.valueOf(reqVO.getId()));
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", SecurityFrameworkUtils.getLoginUserId()))
        );
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        if (commonResult.isError()) {
            log.error("维保工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("维保工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        //存入事件中心
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_PATROL.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_PATROL.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue()));
        createReqDTO.setBusinessKey(reqVO.getId().toString());
        createReqDTO.setUserId(patrolOrderDO.getUserId());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("修改事件失败！");
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean rejectMaintenance(PatrolMaintenanceReqVO reqVO) {
        //修改工单的状态
        LambdaQueryWrapper<PatrolOrderDO> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(true, PatrolOrderDO::getId, reqVO.getId());
        PatrolOrderDO patrolOrderDO = patrolOrderMapper.selectOne(lambdaQueryWrapper);
        if (patrolOrderDO != null) {
            patrolOrderDO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_2.getValue()));
            patrolOrderMapper.updateById(patrolOrderDO);
        }
        //处理设备关联的题目
        LambdaQueryWrapper<PatrolOrderDeviceDO> lqwd=Wrappers.lambdaQuery();
        lqwd.eq(true,PatrolOrderDeviceDO::getOrderId,reqVO.getId());
        List<PatrolOrderDeviceDO> respVOList=patrolOrderDeviceMapper.selectList(lqwd);
        if (respVOList.size()>0){
            respVOList.forEach(e->{
                e.setStatus(0);
                patrolOrderDeviceMapper.updateById(e);
                PatrolOrderDeitemsDO deitemsDO=new PatrolOrderDeitemsDO();
                deitemsDO.setColumn5("");
                LambdaQueryWrapper<PatrolOrderDeitemsDO> lambdaQuery=Wrappers.lambdaQuery();
                lambdaQuery.eq(true,PatrolOrderDeitemsDO::getDeviceInfId,e.getId());
                patrolOrderDeitemsMapper.update(deitemsDO,lambdaQuery);
            });
        }
        TemplateOrderHandlingReqVo reqDTO=new TemplateOrderHandlingReqVo();
        // 不通过审批操作,测试数据
        reqDTO.setBusinessId(String.valueOf(reqVO.getId()));
        reqDTO.setId(reqVO.getProcTaskId());
        reqDTO.setResult(0);
        reqDTO.setReason(reqVO.getReason());
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", patrolOrderDO.getUserId()))
        );
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.rejectResult(reqDTO);
        if (commonResult.isError()) {
            log.error("维保工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("维保工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }

        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handlerMaintenance(PatrolOrderHandleReqVO handleReqVO) {
        //更新工单状态
        PatrolOrderUpdateReqVO patrolOrderUpdateReqVO = new PatrolOrderUpdateReqVO();
        patrolOrderUpdateReqVO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_3.getValue()));
        patrolOrderUpdateReqVO.setId(handleReqVO.getId());
        this.updatePatrolOrder(patrolOrderUpdateReqVO);
        //更新设备是否维保状态
        if (handleReqVO.getDeviceDOList().size() > 0) {
            handleReqVO.getDeviceDOList().stream().forEach(e -> {
                //查看题目是否都填写了,如果是的话，需要把设备值修改为已经维保了
                boolean result = e.getList().stream().allMatch(element -> element.getColumn5() != null);
                //修改设备标准的答案
                patrolOrderDeitemsMapper.saveOrUpdateBatch(e.getList());
                if (result) {
                    //修改所属设备的状态(已维保)
                    LambdaQueryWrapper<PatrolOrderDeviceDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, PatrolOrderDeviceDO::getId, e.getId());
                    PatrolOrderDeviceDO te = new PatrolOrderDeviceDO();
                    te.setStatus(1);
                    patrolOrderDeviceMapper.update(te, lqw);
                }
            });
        }
        //处理工单工作流 测试
        TemplateOrderHandlingReqVo HandlingReqVo = new TemplateOrderHandlingReqVo();
        HandlingReqVo.setId(handleReqVO.getProcTaskId());
        HandlingReqVo.setResult(1);
        HandlingReqVo.setReason("同意");
        HandlingReqVo.setBusinessId(String.valueOf(handleReqVO.getId()));
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(HandlingReqVo);
        if (commonResult.isError()) {
            log.error("巡检工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(HandlingReqVo), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("巡检工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(HandlingReqVo), JSONObject.toJSON(commonResult));
        }
    }

    @Transactional(rollbackFor = ServiceException.class)
    @Override
    public void createMaintenance(PatrolOrderCreateReqVO createReqVO) {
        //根据租户id指定当前登录用户，主要用于设定流程发起人
        AdminUserRespDTO user = adminUserApi.getProcessUser().getCheckedData();
        if (ObjectUtil.isNull(user)){
            //没有默认用户
            log.error("当前租户未创建流程默认发起人，巡检流程发起失败！租户id:[{}],巡检计划id:[{}]",
                    TenantContextHolder.getTenantId(),
                    createReqVO.getPlanId());
            return;
        }
        LoginUser loginUser = new LoginUser()
                .setId(user.getId())
                .setUserType(UserTypeEnum.ADMIN.getValue());
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        //查找一条巡检计划
        PatrolPlanDO patrolPlanDO = patrolPlanMapper.selectById(createReqVO.getPlanId());
        if (ObjectUtil.isNotEmpty(patrolPlanDO)) {
            PatrolOrderCreateReqVO patrolOrderCreateReqVO = new PatrolOrderCreateReqVO();
            patrolOrderCreateReqVO.setOrderCode("XJ"+System.currentTimeMillis());
            patrolOrderCreateReqVO.setName(patrolPlanDO.getPatrolName()+System.currentTimeMillis());
            patrolOrderCreateReqVO.setPlanId(patrolPlanDO.getId());
            patrolOrderCreateReqVO.setCompleteStartTime(createReqVO.getCompleteStartTime());
            patrolOrderCreateReqVO.setStatus(0);
            if (ObjectUtil.isNotEmpty(patrolPlanDO.getPatrolUserId())){
                patrolOrderCreateReqVO.setUserId(patrolPlanDO.getPatrolUserId());
            }
            Long id = this.createPatrolOrder(patrolOrderCreateReqVO);
            //存入事件中心
            CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
            createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_PATROL.getValue());
            createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_PATROL.getCode());
            createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
            createReqDTO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_1.getValue()));
            createReqDTO.setBusinessKey(String.valueOf(id));
            if (patrolPlanDO.getPatrolUserId()!=null){
                createReqDTO.setOriginId(patrolPlanDO.getPatrolUserId().toString());
            }
            //防止提前生成工单事件时间有误
            LocalDateTime localDateTime = patrolOrderCreateReqVO.getCompleteStartTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
            createReqDTO.setEventTime(localDateTime);
            createReqDTO.setUserId(patrolPlanDO.getPatrolUserId());

            CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
            if (event.isError() || StringUtils.isBlank(event.getData())) {
                throw exception("创建事件失败！");
            }
            LambdaQueryWrapper<PatrolPlanDeviceDO> teLqw = Wrappers.lambdaQuery();
            teLqw.eq(true, PatrolPlanDeviceDO::getMaintenancePlanId, patrolPlanDO.getId());
            List<PatrolPlanDeviceDO> planDeviceDOList = patrolPlanDeviceMapper.selectList(teLqw);
            if (planDeviceDOList.size() > 0) {
                planDeviceDOList.stream().forEach(e -> {
                    PatrolOrderDeviceCreateReqVO patrolOrderDeviceDO = new PatrolOrderDeviceCreateReqVO();
                    patrolOrderDeviceDO.setDeviceId(e.getDeviceId());
                    patrolOrderDeviceDO.setStatus(0);
                    patrolOrderDeviceDO.setOrderId(id);
                    //创建巡检工单
                    Long orderDeviceId=patrolOrderDeviceService.createPatrolOrderDevice(patrolOrderDeviceDO);
                    //创建设备关联的题目
                    //查询所关联的产品。获取产品关联的项目
                 CommonResult<DeviceRespDTO> commonResult=deviceApi.getDevice(e.getDeviceId());
                  if (commonResult.getCode()==0){
                     LambdaQueryWrapper<PatrolStandardDO> lqws=Wrappers.lambdaQuery();
                     lqws.eq(true,PatrolStandardDO::getDeviceTypeId,commonResult.getData().getProductId());
                      List<PatrolStandardItemsDO> list=patrolStandardItemsMapper.selectListByDeviceTypeId(Long.valueOf(commonResult.getData().getProductId()));
                      for (PatrolStandardItemsDO pa: list) {
                        PatrolOrderDeitemsDO patrolOrderDeitemsDO=new PatrolOrderDeitemsDO();
                        patrolOrderDeitemsDO.setDeviceInfId(orderDeviceId.toString());
                        patrolOrderDeitemsDO.setColumn1(pa.getColumn1());
                        patrolOrderDeitemsDO.setItemId(pa.getId().toString());
                        patrolOrderDeitemsDO.setItemsName(pa.getEmergencyProjectName());
                        patrolOrderDeitemsDO.setColumn2(pa.getColumn2());
                        patrolOrderDeitemsDO.setColumn3(pa.getColumn3());
                        patrolOrderDeitemsMapper.insert(patrolOrderDeitemsDO);
                      }
                  }
                });

            }
            //将数据关联到设备
            //设置租户信息
            TenantContextHolder.setTenantId(patrolPlanDO.getTenantId());
            TenantContextHolder.setIgnore(false);
            BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
            processInstanceCreateReqDTO.setBusinessKey(id.toString());
            processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.MAINTENANCE_TASK_FLOW.getKey());
            //改成角色的话，这里需要指定
            CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
            if (rpcResult.isError()) {
                log.error("创建工作流失败: [{}]", rpcResult.getMsg());
                throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
            }
            String InstanceId = rpcResult.getData();
            String status = MaintenanceEnums.MAINTENANCE_ORDER_TYPE_1.getValue();
            if (patrolPlanDO.getDispatchStatus() > 0) {
                BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
                //设置用户是在这里用到了
                dto.setUserId(SecurityFrameworkUtils.getLoginUserId());
                dto.setProcessInstanceId(rpcResult.getData());
                CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bpmTaskApi.getTaskApi(dto);
                BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
                reqDTO.setId(taskApi.getData().getId());
                reqDTO.setResult(1);
                reqDTO.setReason("同意");
                reqDTO.setBusinessId(String.valueOf(id));
                Map<String, Object> variables = new HashMap<>(10);
                //指定下一步处理人
                variables.put(TaskVariableEnum.ASSIGNS.getKey(), "[" + patrolPlanDO.getPatrolUserId() + "]");
                reqDTO.setVariables(variables);
                // 通过审批操作
                CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
                status = MaintenanceEnums.MAINTENANCE_ORDER_TYPE_2.getValue();
            }
            LambdaQueryWrapper<PatrolOrderDO> lqw = new LambdaQueryWrapper<>();
            lqw.eq(true, PatrolOrderDO::getId, id);
            PatrolOrderDO patrolOrderDO = new PatrolOrderDO();
            patrolOrderDO.setInstanceId(InstanceId);
            patrolOrderDO.setStatus(Integer.valueOf(status));
            patrolOrderMapper.update(patrolOrderDO, lqw);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void distributionMaintenance(Long id,Long userId,String procTaskId) {
        LambdaQueryWrapper<PatrolOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, PatrolOrderDO::getStatus, 1);
        PatrolOrderDO patrolOrderDO = new PatrolOrderDO();
        patrolOrderDO.setId(Long.valueOf(id));
        patrolOrderDO.setStatus(1);
        patrolOrderDO.setUserId(userId);
        patrolOrderMapper.updateById(patrolOrderDO);
        TemplateOrderHandlingReqVo templateOrderHandlingReqVo = new TemplateOrderHandlingReqVo();
        templateOrderHandlingReqVo.setId(procTaskId);
        templateOrderHandlingReqVo.setResult(1);
        templateOrderHandlingReqVo.setReason("同意");
        templateOrderHandlingReqVo.setBusinessId(String.valueOf(id));
        templateOrderHandlingReqVo.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", userId))
        );
        //存入事件中心
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_PATROL.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_PATROL.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_2.getValue()));
        createReqDTO.setBusinessKey(String.valueOf(id));
        createReqDTO.setUserId(userId);
        createReqDTO.setOriginId(userId.toString());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("创建事件失败！");
        }
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(templateOrderHandlingReqVo);
        if (commonResult.isError()) {
            log.error("巡检工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(templateOrderHandlingReqVo), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("巡检工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(templateOrderHandlingReqVo), JSONObject.toJSON(commonResult));
        }
    }

    @Override
    public List<MaintenanceDeviceRespVO> countDevice(String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MaintenanceDeviceRespVO> resultList = null;
        List<Map<String, String>> countTimeList = null;
        int capacity;
        Date currentDate = new Date();
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            capacity = 7;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天)
            capacity = 30;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            // 近一年(近12个月)
            capacity = 12;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                    countTimeList, DateField.MONTH, countType, 1);
        }

        if (CollUtil.isEmpty(countTimeList)) {
            log.error("非法统计类型: [{}]]", JSONUtil.toJsonStr(countTimeList));
            throw new IllegalArgumentException("非法统计类型");
        }
        // 获取统计数据
        for (Map<String, String> map : countTimeList) {
            String start = map.get(DataTypeConstants.KEY_START_TIME);
            String end = map.get(DataTypeConstants.KEY_END_TIME);
            MaintenanceDeviceRespVO maintenanceDeviceVO = patrolOrderDeviceMapper.countDeviceByTime(start, end);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MaintenanceDeviceRespVO(DateUtil.parse(start).toDateStr(), BigDecimal.ZERO);
            }
            // 统计维度是年的，则返回到月份即可 2023-05
            this.formatDimension(countType, maintenanceDeviceVO);
            resultList.add(maintenanceDeviceVO);
        }
        return resultList;
    }

    @Override
    public List<PatrolAnalysisOrderRespVO> countFinishRate(String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime=LocalDateTime.now();
        LocalDateTime startTime=null;
        // 近一周
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime =LocalDateTime.of(localDateTime.minusDays(6).toLocalDate(), LocalTime.MIN);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime=LocalDateTime.of(localDateTime.minusMonths(1).toLocalDate(), LocalTime.MIN);
            // 近一年(近12个月)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime= LocalDateTime.of(localDateTime.minusYears(1).toLocalDate(), LocalTime.MIN);

        }
        List<PatrolAnalysisOrderRespVO> list = patrolOrderMapper.countOrderStatus(startTime,localDateTime);
        if (list.size() > 0) {
            list.stream().forEach(e -> {;
                e.setName(MaintenanceEnums.getEnumType(DataTypeConstants.MAINTENANCE_ORFER_TYPE, e.getName()));
            });
        }
        return list;
    }

    @Override
    public List<PatrolAnalysisOrderRespVO> countDeviceStatus(String type) {
        List<PatrolAnalysisOrderRespVO> list=new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime=LocalDateTime.now();
        LocalDateTime startTime=null;
        // 近一周
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime =LocalDateTime.of(localDateTime.minusDays(6).toLocalDate(), LocalTime.MIN);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime=LocalDateTime.of(localDateTime.minusMonths(1).toLocalDate(), LocalTime.MIN);
            // 近一年(近12个月)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime= LocalDateTime.of(localDateTime.minusYears(1).toLocalDate(), LocalTime.MIN);
        }
        DictDataReqDTO dictDataReqDTO=new DictDataReqDTO();
        dictDataReqDTO.setDictType(DataTypeConstants.DEVICE_IMSPECT_TYPE);
        CommonResult<List<DictDataRespDTO>> dict=dictDataApi.getDictList(dictDataReqDTO);
        List<DictDataRespDTO> dtoList=dict.getData();
        if (dtoList.size()>0){
            for (DictDataRespDTO respDTO: dtoList ) {
                PatrolAnalysisOrderRespVO respVO=new PatrolAnalysisOrderRespVO();
                LambdaQueryWrapper<PatrolOrderDeviceDO> lqw=Wrappers.lambdaQuery();
                lqw.between(true,PatrolOrderDeviceDO::getCreateTime,startTime,localDateTime);
                lqw.eq(true,PatrolOrderDeviceDO::getStatus,Integer.valueOf(respDTO.getValue()));
                respVO.setValue(new BigDecimal(patrolOrderDeviceMapper.selectCount(lqw)));
                if (Integer.valueOf(respDTO.getValue())==0){
                    respVO.setName(DataTypeConstants.MAINTENANCE_DEVICE_ONTCHECKED_STATUS);
                }else {
                    respVO.setName(DataTypeConstants.MAINTENANCE_DEVICE_CHECKED_STATUS);
                }
                list.add(respVO);
            }
        }
        return list;
    }

    public void formatDimension(DateTypeEnum countType, MaintenanceDeviceRespVO maintenanceDeviceVO) {
        if (DateTypeEnum.YEAR.equals(countType)) {
            maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 7));
        }
    }
    @Override
    public List<PatrolOrderDeitemsDO> getDevideItems(Long id) {
        LambdaQueryWrapper<PatrolOrderDeitemsDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,PatrolOrderDeitemsDO::getDeviceInfId,id);
        return patrolOrderDeitemsMapper.selectList(lqw);
    }

    //定时任务
    @Override
    public void createPatrolOrderByJob(){
        //查询当前有效且已启动的巡检计划
        LocalDateTime now = LocalDateTime.now();
        List<PatrolPlanDO> list = patrolPlanMapper.selectList(now);
        //获取本日的开始时间和结束时间
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        // 转换为毫秒级时间戳
        long startTimestampMillis = startTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        long endTimestampMillis = endTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        list.forEach(e->{
            if (log.isDebugEnabled()) {
                log.info("正在执行job: [{}], planId: [{}], planContent: [{}]", e.getPatrolName(), e.getId(), e.getCronString());
            }
            String corn = e.getCronString();
            if (StrUtil.isBlankIfStr(corn)) {
                log.info(" cron 为空，不执行: [{}]", JSONObject.toJSON(e));
                return;
            }
            //获取cron
            CronPattern cronPattern = CronPattern.of(e.getCronString());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
            calendar.setTime(new Date());
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                    startTimestampMillis,
                    endTimestampMillis,
                    25,
                    true);
            if (CollUtil.isNotEmpty(matchedDates)) {
                //设置当前租户信息
                TenantContextHolder.setTenantId(e.getTenantId());
                TenantContextHolder.setIgnore(false);
                matchedDates.forEach(m->{
                    //根据返回的时间列表,增加工单数据
                    PatrolOrderCreateReqVO patrolOrderCreateReqVO = new PatrolOrderCreateReqVO();
                    patrolOrderCreateReqVO.setPlanId(e.getId());
                    m.setHours(m.getHours()+e.getRemindTime());
                    patrolOrderCreateReqVO.setCompleteStartTime(m);
                    this.createMaintenance(patrolOrderCreateReqVO);
                });
            }
        });
    }

    @Override
    public PageResult<PatrolOrderRespVO> selectLeftPage(PatrolOrderDevicePageReqVO pageReqVO) {
        PageResult<PatrolOrderRespVO> pageResult=PatrolOrderConvert.INSTANCE.convertPage(patrolOrderMapper.selectLeftPage(pageReqVO));
        return pageResult;
    }

    @Override
    public List<PatrolOrderDO> selectLeftList(PatrolOrderDevicePageReqVO pageReqVO) {
        List<PatrolOrderDO> patrolOrderDOS = patrolOrderMapper.selectLeftList(pageReqVO);
        if (ObjectUtil.isNotEmpty(patrolOrderDOS)&&patrolOrderDOS.size()>0){
            patrolOrderDOS.stream().forEach(e->{
                CommonResult<DictDataRespDTO> data = dictDataApi.getDictData("maintenanceOrderStatus", e.getStatus().toString());
                if (ObjectUtil.isNotEmpty(data.getData())){
                    e.setStatusName(data.getData().getLabel());
                }
                if (e.getUserId()!=null){
                    CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(e.getUserId());
                    if (ObjectUtil.isNotEmpty(user.getData())){
                        e.setUserName(user.getData().getNickname());
                    }
                }
            });
        }
        return patrolOrderDOS;
    }

    @Override
    public void updatePatrolOrderByJob() {

    }

}

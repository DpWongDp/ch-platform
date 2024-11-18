package com.sn.platform.module.maintenance.service.repairorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventLevelEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.*;
import com.sn.platform.module.maintenance.convert.repairorder.RepairOrderConvert;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.dal.mysql.repairevaluation.RepairEvaluationMapper;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.enums.DataTypeConstants;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.enums.RepairOrderStateEnum;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

;

/**
 * 报修工单管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Slf4j
@Validated
public class RepairOrderServiceImpl implements RepairOrderService {

    @Resource
    private RepairOrderMapper repairOrderMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private RepairEvaluationMapper repairEvaluationMapper;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private CenterOrderApi centerOrderApi;
    @Resource
    private SpaceApi spaceApi;
    @Resource
    private DeviceApi deviceApi;
    @Override
    public Long createRepairOrder(RepairOrderCreateReqVO createReqVO) {
        // 插入
        RepairOrderDO repairOrder = RepairOrderConvert.INSTANCE.convert(createReqVO);
        repairOrder.setCaseNo("BX"+System.currentTimeMillis());
        repairOrder.setRepairTime(LocalDateTime.now());
        repairOrderMapper.insert(repairOrder);
        // 返回
        return repairOrder.getId();
    }

    @Override
    public void updateRepairOrder(RepairOrderUpdateReqVO updateReqVO) {
        // 校验存在
        validateRepairOrderExists(updateReqVO.getId());
        // 更新
        RepairOrderDO updateObj = RepairOrderConvert.INSTANCE.convert(updateReqVO);
        repairOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteRepairOrder(Long id) {
        // 校验存在
        validateRepairOrderExists(id);
        // 删除
        repairOrderMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private RepairOrderDO validateRepairOrderExists(Long id) {
        RepairOrderDO result = repairOrderMapper.selectById(id);
        if (result == null) {
            throw exception(REPAIR_ORDER_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchRepairOrder(Set<Long> ids) {
        // 校验存在
        validateRepairOrderExists(ids);
        // 删除
        repairOrderMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<RepairOrderDO> validateRepairOrderExists(Set<Long> ids) {
        List<RepairOrderDO> resultList = repairOrderMapper
            .selectList(RepairOrderDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(RepairOrderDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            REPAIR_ORDER_NOT_EXISTS.getCode(),
            REPAIR_ORDER_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public RepairOrderRespVO getRepairOrder(Long id) {

        RepairOrderDO repairOrderDO=repairOrderMapper.selectById(id);
        RepairOrderRespVO repairOrderRespVO=RepairOrderConvert.INSTANCE.convert(repairOrderDO);
        if(StringUtils.isNotEmpty(repairOrderRespVO.getRepairPersonnel())){
            CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(repairOrderRespVO.getRepairPersonnel()));
            RepairUserRespDTO respDTO=new RepairUserRespDTO();
            if (user.isSuccess()){
                AdminUserRespDTO data = user.getData();
                if (ObjectUtils.isNotEmpty(data)){
                    respDTO.setMobile(data.getMobile());
                    respDTO.setNickname(data.getNickname());
                    respDTO.setDeptId(data.getDeptId());
                    respDTO.setId(data.getId());
                    //deptId根据部门查询id
                    CommonResult<DeptRespDTO> dept = deptApi.getDept(user.getData().getDeptId());
                    if (dept.isSuccess()){
                        if (ObjectUtils.isNotEmpty(dept.getData())){
                            respDTO.setDeptName(dept.getData().getName());
                        }
                    }
                }
            }
            repairOrderRespVO.setRepairPersonnelUser(respDTO);
        }
        if (StringUtils.isNotEmpty(repairOrderRespVO.getRepairUserId().toString())){
            CommonResult<AdminUserRespDTO> repairUser = adminUserApi.getUser(Long.valueOf(repairOrderRespVO.getRepairUserId().toString()));
            if (ObjectUtils.isNotEmpty(repairUser.getData())){
                repairOrderRespVO.setRepairUserName(repairUser.getData().getNickname());
            }
        }
        if (StringUtils.isNotEmpty(repairOrderRespVO.getDeviceLocationId())){
            CommonResult<SpaceRespDTO> space = spaceApi.getSpaceById(Long.valueOf(repairOrderRespVO.getDeviceLocationId()));
            if (ObjectUtils.isNotEmpty(space.getData())){
                repairOrderRespVO.setDeviceLocationName(space.getData().getSpaceName());
            }
        }
        if (repairOrderRespVO.getRepairDeviceId()!=null){
            CommonResult<DeviceRespDTO> deviceRespDTO=deviceApi.getDevice(Long.valueOf(repairOrderRespVO.getRepairDeviceId()));
            if (ObjectUtils.isNotEmpty(deviceRespDTO.getData())){
                repairOrderRespVO.setDeviceRespDTO(deviceRespDTO.getData());
            }
        }
        return repairOrderRespVO;
    }

    @Override
    public List<RepairOrderDO> getRepairOrderList(Collection<Long> ids) {
        return repairOrderMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RepairOrderDO> getRepairOrderPage(RepairOrderPageReqVO pageReqVO) {
        return repairOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RepairOrderDO> getRepairOrderList(RepairOrderExportReqVO exportReqVO) {
        List<RepairOrderDO> doList = repairOrderMapper.selectList(exportReqVO);
        if (ObjectUtil.isNotEmpty(doList)&&doList.size()>0){
            doList.stream().forEach(e->{
               if (e.getRepairUserId()!=null){
                   CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(e.getRepairUserId());
                   if (ObjectUtil.isNotEmpty(user.getData())){
                       e.setRepairUserName(user.getData().getNickname());
                   }
               }
                CommonResult<DictDataRespDTO> dataStatus = dictDataApi.getDictData("repair_status", e.getOrderStatus().toString());
                if (ObjectUtil.isNotEmpty(dataStatus.getData())){
                    e.setOrderStatusName(dataStatus.getData().getLabel());
                }
                CommonResult<DictDataRespDTO> data = dictDataApi.getDictData("repair_type", e.getRepairType().toString());
                if (ObjectUtil.isNotEmpty(data.getData())){
                    e.setRepairTypeName(data.getData().getLabel());
                }
            });
        }
        return doList;
    }
    @Override
    public List countFinishRate(String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime=LocalDateTime.now();
        LocalDateTime startTime=null;
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime =localDateTime.minusDays(6).withHour(0).withMinute(0).withSecond  (0);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime=localDateTime.minusDays(29).withHour(0).withMinute(0).withSecond(0);
            // 近一个月(近30天)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime=  localDateTime.minusMonths(11).withHour(0).withMinute(0).withSecond(0);
            // 近一年(近12个月)
        }
        LambdaQueryWrapper<RepairOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.between(true,RepairOrderDO::getRepairTime,startTime,localDateTime);
        List<RepairOrderDO> doList=repairOrderMapper.selectList(lqw);
        List<Map<String, Object>> list=new ArrayList<>();
        if (doList.size()>0){
            doList.stream().collect(Collectors.groupingBy(RepairOrderDO::getOrderStatus, Collectors.toList()))
                    .forEach((accountId, shopProductVoList) -> {
                        Map map=new HashMap();
                        String repairOrderType = MaintenanceEnums.getEnumType("repair_order_type", accountId);
                        if (StringUtils.isNotEmpty(repairOrderType)){
                            map.put(repairOrderType,shopProductVoList.size());
                            list.add(map);
                        }

                    });
        }
        return list;
    }

    @Override
    public Map countrepairOrderByType(String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<Map<String, String>> countTimeList = new ArrayList<>();
        int capacity;
        Date currentDate = new Date();
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            // 近一年(近12个月)
            DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                    countTimeList, DateField.MONTH, countType, 1);
        }

        if (CollUtil.isEmpty(countTimeList)) {
            log.error("非法统计类型: [{}]]", JSONUtil.toJsonStr(countTimeList));
            throw new IllegalArgumentException("非法统计类型");
        }
        List<String> stringList=new ArrayList<>();
        //获取枚举值类型
        DictDataReqDTO dictDataReqDTO=new DictDataReqDTO();
        dictDataReqDTO.setDictType("repair_type");
        CommonResult<List<DictDataRespDTO>> result=dictDataApi.getDictList(dictDataReqDTO);
        Map resultMap=new HashMap();
        if (result.getData().size()>0) {
            for (DictDataRespDTO d : result.getData()) {
                List<Integer> list = new ArrayList<>();
                // 获取统计数据
                for (Map<String, String> map : countTimeList) {
                    String start = map.get(DataTypeConstants.KEY_START_TIME);
                    String end = map.get(DataTypeConstants.KEY_END_TIME);
                    int total = repairOrderMapper.countDeviceByTime(start, end, d.getValue());
                    list.add(total);
                    if (DateTypeEnum.YEAR.equals(countType)) {
                        stringList.add(start.substring(0, 7));

                    }else{
                        stringList.add(start.substring(0, 10));
                    }

                }
                resultMap.put(d.getLabel(),list);

            }
            resultMap.put("date",new ArrayList<String>(new LinkedHashSet<String>(stringList)));
        }
        return resultMap;
    }

    @Override
    public void scoreRepairOrderFlowPath(RepairOrderEvaluationReqDO repairEvaluationDO) {
        RepairOrderDO repairOrderDO=repairOrderMapper.selectById(repairEvaluationDO.getOrderId());
        //增加评分信息
        repairEvaluationMapper.insert(repairEvaluationDO.getRepairEvaluationDO());
        //对接工作流
        //新增处理工单工作流
        RepairOrderHandlingReqVo handlingReqVo = new RepairOrderHandlingReqVo();
        handlingReqVo.setId(repairEvaluationDO.getProcTaskId());
        handlingReqVo.setResult(1);
        handlingReqVo.setReason("同意");
        handlingReqVo.setBusinessId(repairEvaluationDO.getOrderId());
        handlingReqVo.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", "1"))
        );
        TaskRespResultDTO taskRespResultDTO= this.approveMaintenance(handlingReqVo);
        System.out.println(taskRespResultDTO);
        //修改工单状态
        repairOrderDO.setOrderStatus(RepairOrderStateEnum.COMPLETED.getCode());
        repairOrderDO.setInstanceId(taskRespResultDTO.getProcessDefinitionKey());
        repairOrderMapper.updateById(repairOrderDO);
    }

    @Override
    public void distributionOrderFlowPath(String orderId,Long userId,String procTaskId) {
        RepairOrderDO repairOrderDO=repairOrderMapper.selectById(orderId);
        //对接工作流
        RepairOrderHandlingReqVo handlingReqVo = new RepairOrderHandlingReqVo();
        handlingReqVo.setId(procTaskId);
        handlingReqVo.setResult(1);
        handlingReqVo.setReason("同意");
        handlingReqVo.setBusinessId(orderId);
        handlingReqVo.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", userId))
        );
        TaskRespResultDTO taskRespResultDTO=this.approveMaintenance(handlingReqVo);
        repairOrderDO.setRepairPersonnel(userId.toString());
        //修改工单状态
        repairOrderDO.setOrderStatus(RepairOrderStateEnum.IN_PROGRESS.getCode());
        repairOrderMapper.updateById(repairOrderDO);
        //存入事件中心
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_REPAIR.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_REPAIR.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(RepairOrderStateEnum.IN_PROGRESS.getCode()));
        createReqDTO.setBusinessKey(String.valueOf(orderId));
        createReqDTO.setUserId(userId);
        createReqDTO.setOriginId(userId.toString());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("创建事件失败！");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createRepairOrderFlowPath(RepairOrderCreateReqVO createReqVO) {
        Long id=this.createRepairOrder(createReqVO);
         //新增工单数据
        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        processInstanceCreateReqDTO.setBusinessKey(id.toString());
        processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.MAINTENANCE_REPAIR_TASK_FLOW.getKey());
        Long userId = WebFrameworkUtils.getLoginUserId();
//        processInstanceCreateReqDTO.setVariables(
//                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", 235))
//        );
        //新增工单流信息
        RepairOrderDO repairOrderDO=new RepairOrderDO();
        CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(userId);
        if (user.isError()){
            createReqVO.setRepairUserId(userId.longValue());
            createReqVO.setRepairUserPhone(user.getData().getMobile());
        }
        CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
        if (rpcResult.isError()) {
            log.error("创建工作流失败: [{}]", rpcResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
        }
        LambdaQueryWrapper<RepairOrderDO> lqw = new LambdaQueryWrapper<>();
        lqw.eq(true, RepairOrderDO::getId, id);

        repairOrderDO.setInstanceId(rpcResult.getData());
       //修改InstanceId
        repairOrderMapper.update(repairOrderDO,lqw);
        //存入事件中心
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_REPAIR.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_REPAIR.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(RepairOrderStateEnum.PENDING_ASSIGNMENT.getCode()));
        createReqDTO.setBusinessKey(String.valueOf(id));
//        createReqDTO.setUserId(userId);
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("创建事件失败！");
        }
     return true;
    }

    @Override
    public Boolean headerRepairOrderFlowPath(RepairOrderUpdateReqVO updateReqVO) {
        //新增处理工单工作流
        RepairOrderHandlingReqVo handlingReqVo = new RepairOrderHandlingReqVo();

        handlingReqVo.setId(updateReqVO.getProcTaskId());
        handlingReqVo.setResult(1);
        handlingReqVo.setReason("同意");
        handlingReqVo.setBusinessId(String.valueOf(updateReqVO.getId()));
//        HandlingReqVo.setVariables(
//                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", "235"))
//        );
        TaskRespResultDTO taskRespResultDTO= this.approveMaintenance(handlingReqVo);
       updateReqVO.setOrderStatus(RepairOrderStateEnum.COMPLETED.getCode());
       updateReqVO.setFinishedTime(LocalDateTime.now());
        //更改工单信息
        this.updateRepairOrder(updateReqVO);
        //存入事件中心
        RepairOrderDO result = repairOrderMapper.selectById(updateReqVO.getId());
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_REPAIR.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_REPAIR.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(RepairOrderStateEnum.COMPLETED.getCode()));
        createReqDTO.setBusinessKey(updateReqVO.getId().toString());
        createReqDTO.setUserId(result.getRepairUserId());
        createReqDTO.setOriginId(result.getRepairUserId().toString());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("创建事件失败！");
        }
        return true;
    }
    @Override
    public TaskRespResultDTO approveMaintenance(RepairOrderHandlingReqVo reqVo) {
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqVo);
        if (commonResult.isError()) {
            log.error("报修工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(reqVo), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("报修工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(reqVo), JSONObject.toJSON(commonResult));
        }

        return commonResult.getData();
    }

    @Override
    public List<CountrepairOrderRespVO> workOrderTrends(String type) {
       List<CountrepairOrderRespVO> respVOList=new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<Map<String, String>> countTimeList = new ArrayList<>();
        int capacity;
        Date currentDate = new Date();
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            // 近一年(近12个月)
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
                   CountrepairOrderRespVO respVO=new CountrepairOrderRespVO();
                    int total = repairOrderMapper.countDeviceByTime(start, end, null);
                    respVO.setValue(total);
                    if (DateTypeEnum.YEAR.equals(countType)) {
                        start = start.substring(0, 7);

                    }
                    respVO.setDate(start);
                    respVOList.add(respVO);
        }
        return respVOList;
    }

}

package com.sn.platform.module.assets.service.eventalarm;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.enums.DataTypeConstants;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.*;
import com.sn.platform.module.assets.convert.eventalarm.EventAlarmConvert;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.eventalarm.EventAlarmMapper;
import com.sn.platform.module.assets.enums.device.DeviceAlarmEnum;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.EventAlarmPointCountDTO;
import com.sn.platform.module.security.api.security.dto.SecurityDeviceAlarmDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.EVENT_ALARM_NOT_EXISTS;

/**
 * 设备管理告警 Service 实现类
 *
 * @author tester11
 */
@Service
@Validated
@Slf4j
public class EventAlarmServiceImpl implements EventAlarmService {

    @Resource
    private EventAlarmMapper eventAlarmMapper;
//    @Resource
//    private BpmInstanceBizApi bpmInstanceBizApi;
//    @Resource
//    private BpmTaskApi bpmTaskApi;
    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private SecurityApi securityApi;

    @Override
    public String createEventAlarm(EventAlarmCreateReqVO createReqVO) {
        // 插入
        EventAlarmDO eventAlarm = EventAlarmConvert.INSTANCE.convert(createReqVO);
        eventAlarmMapper.insert(eventAlarm);
        // 返回
        return eventAlarm.getId();
    }

    @Override
    public void updateEventAlarm(EventAlarmUpdateReqVO updateReqVO) {
        // 校验存在
        validateEventAlarmExists(updateReqVO.getId());
        // 更新
        EventAlarmDO updateObj = EventAlarmConvert.INSTANCE.convert(updateReqVO);
        eventAlarmMapper.updateById(updateObj);
    }

    @Override
    public void deleteEventAlarm(String id) {
        // 校验存在
        validateEventAlarmExists(id);
        // 删除
        eventAlarmMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private EventAlarmDO validateEventAlarmExists(String id) {
        EventAlarmDO result = eventAlarmMapper.selectById(id);
        if (result == null) {
            throw exception(EVENT_ALARM_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchEventAlarm(Set<String> ids) {
        // 校验存在
        validateEventAlarmExists(ids);
        // 删除
        eventAlarmMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<EventAlarmDO> validateEventAlarmExists(Set<String> ids) {
        List<EventAlarmDO> resultList = eventAlarmMapper
            .selectList(EventAlarmDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(EventAlarmDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            EVENT_ALARM_NOT_EXISTS.getCode(),
            EVENT_ALARM_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public EventAlarmDO getEventAlarm(String id) {
        return eventAlarmMapper.selectById(id);
    }

    @Override
    public List<EventAlarmDO> getEventAlarmList(Collection<String> ids) {
        return eventAlarmMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO) {
        return eventAlarmMapper.selectPage(pageReqVO);
    }

    @Override
    public List<EventAlarmDO> getEventAlarmList(EventAlarmExportReqVO exportReqVO) {
        return eventAlarmMapper.selectList(exportReqVO);
    }

    @Override
    public List<EventAlarmDO> getAllEventAlarmList() {
        return eventAlarmMapper.selectList(new EventAlarmExportReqVO());
    }

    @Override
    public EventAlarmCountRespVO getEventAlarmInfo(EventAlarmExportReqVO exportReqVO) {
        EventAlarmCountRespVO respVO=new EventAlarmCountRespVO();
        Long total=eventAlarmMapper.selectCount();
        List<EventAlarmDO> list=eventAlarmMapper.selectList(exportReqVO);
        respVO.setTotal(total);
        respVO.setFilteredTotal(Long.valueOf(list.size()));
        Long toHandledTotal=list.stream().filter(s-> DeviceAlarmEnum.TOHANDLED_STATUS.getStatus().equals(s.getStatus())).count();
        respVO.setToHandledTotal(toHandledTotal);
        respVO.setHandledTotal(list.stream().filter(s->DeviceAlarmEnum.HANDLED_STATUS.getStatus().equals(s.getStatus())).count());
        respVO.setBillTotal(list.stream().filter(s->DeviceAlarmEnum.BILL_STATUS.getStatus().equals(s.getStatus())).count());
        return respVO;
    }

    @Override
    public List<EventAlarmMapByStatusRespVO> eventAlarmStatusStatistics(String dateType) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime=LocalDateTime.now();
        LocalDateTime startTime=null;
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime =localDateTime.minusWeeks(1);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime=localDateTime.minusMonths(1);
            // 近一个月(近30天)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime=  localDateTime.minusYears(1);
            // 近一年(近12个月)
        }
        return eventAlarmMapper.selectMapByStatus(startTime,localDateTime);
    }

    @Override
    public List<EventAlarmDateRespVO> eventAlarmDeviceStatistics(String deviceCode) {
        List<EventAlarmDateRespVO> list=new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", "year");
        int capacity;
        List<Map<String, String>> countTimeList = null;
        Date currentDate = new Date();
        // 近一年(近12个月)
        capacity = 12;
        countTimeList = new ArrayList<>(capacity);
        DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                countTimeList, DateField.MONTH, countType, 1);
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime startTime=null;
        LocalDateTime endTime=null;
        // 获取统计数据
        for (Map<String, String> map : countTimeList) {
            EventAlarmDateRespVO eventAlarmDateRespVO=new EventAlarmDateRespVO();
           Map<String,Object> map1=new HashMap<>();
            LambdaQueryWrapper<EventAlarmDO> lqw= Wrappers.lambdaQuery();
            startTime=LocalDateTime.parse(map.get(DataTypeConstants.KEY_START_TIME),dateTimeFormatter);
            endTime=LocalDateTime.parse(map.get(DataTypeConstants.KEY_END_TIME),dateTimeFormatter);
            lqw.between(true,EventAlarmDO::getAlarmTime,startTime,endTime);
            Long total=eventAlarmMapper.selectCount(lqw);
            eventAlarmDateRespVO.setValue(total);
            eventAlarmDateRespVO.setDate(map.get(DataTypeConstants.KEY_START_TIME));
            // 统计维度是年的，则返回到月份即可 2023-05
            if (DateTypeEnum.YEAR.equals(countType)) {
                map.get(DataTypeConstants.KEY_START_TIME).substring(0, 7);
            }

            list.add(eventAlarmDateRespVO);
        }
        return list;
    }

    @Override
    public Map<String,Object> eventAlarmTypeStatistics(String dateType) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
       Map<String,Object> objectMap=new HashMap<>();
        if (ObjectUtil.isNull(countType)) {
            //log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
       LocalDateTime localDateTime=LocalDateTime.now();
        LocalDateTime startTime=null;
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime =localDateTime.minusWeeks(1);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime=localDateTime.minusMonths(1);
            // 近一个月(近30天)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime=  localDateTime.minusYears(1);
            // 近一年(近12个月)
        }
        objectMap.put(DeviceAlarmEnum.TRUE_alarm.getAttr(),eventAlarmMapper.selectMapByIsFalse(startTime,localDateTime,DeviceAlarmEnum.TRUE_alarm.getStatus()));
        objectMap.put(DeviceAlarmEnum.FALSE_alarm.getAttr(),eventAlarmMapper.selectMapByIsFalse(startTime,localDateTime,DeviceAlarmEnum.FALSE_alarm.getStatus()));
        LambdaQueryWrapper<EventAlarmDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,EventAlarmDO::getStatus,DeviceAlarmEnum.HANDLED_STATUS.getStatus());
        lqw.between(EventAlarmDO::getAlarmTime,startTime,localDateTime);
        objectMap.put(DeviceAlarmEnum.HANDLED_STATUS.getAttr(),eventAlarmMapper.selectCount(lqw));
        return objectMap;
    }

    @Override
    public void createEventAlarmOrderFlowPath(EventAlarmCreateReqVO createReqVO) {
////新增工单数据
//        createReqVO.setId(IdGenerator.getGeneratorId());
//        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
//        processInstanceCreateReqDTO.setBusinessKey(createReqVO.getId());
//        processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.DEVICE_ALARM_TASK_FLOW.getKey());
//        processInstanceCreateReqDTO.setVariables(
//                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", "235"))
//        );
//        CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(235L, processInstanceCreateReqDTO);
//        if (rpcResult.isError()) {
//            log.error("创建工作流失败: [{}]", rpcResult.getMsg());
//           // throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
//        }
//        createReqVO.setEventCode("event:"+System.currentTimeMillis());
//        //新增工单流信息
//        createReqVO.setFlowId(rpcResult.getData());
//        this.createEventAlarm(createReqVO);
    }

    @Override
    public void headerEventAlarmOrderFlowPath(EventAlarmUpdateReqVO updateReqVO) {
//        BpmTaskHandleReqDTO reqVo=new BpmTaskHandleReqDTO();
//        reqVo.setId(updateReqVO.getFlowId());
//        reqVo.setResult(1);
//        reqVo.setReason("同意");
//        reqVo.setBusinessId(Long.valueOf(updateReqVO.getId()));
//        reqVo.setVariables(
//                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", "1"))
//        );
//        // 通过审批操作
//        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqVo);
//        if (commonResult.isError()) {
//            log.error("报修工单事件: [{}] 处理异常: [{}]", JSONObject.toJSON(reqVo), commonResult.getMsg());
//            //throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
//        }
//        if (ObjectUtils.isEmpty(commonResult.getData())) {
//            log.error("报修工单事件: [{}] 处理结果为空: [{}]", JSONObject.toJSON(reqVo), JSONObject.toJSON(commonResult));
//        }
//        //修改工单状态()
////        updateReqVO.setInstanceId(taskRespResultDTO.getProcessDefinitionKey());
////        updateReqVO.setOrderStatus(MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue());
//        //更改工单信息
//       updateEventAlarm(updateReqVO);
    }

    @Override
    public void distributionEventAlarmOrderFlowPath( Long orderId, Long userId, String procTaskId) {
//        EventAlarmDO eventAlarmDO=eventAlarmMapper.selectById(orderId);
//        //对接工作流
//        BpmTaskHandleReqDTO HandlingReqVo = new BpmTaskHandleReqDTO();
//        HandlingReqVo.setId(procTaskId);
//        HandlingReqVo.setResult(1);
//        HandlingReqVo.setReason("同意");
//        HandlingReqVo.setBusinessId(Long.valueOf(eventAlarmDO.getId()));
//        HandlingReqVo.setVariables(
//                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", userId))
//        );
//        // 通过审批操作
//        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(HandlingReqVo);
//        if (commonResult.isError()) {
//            log.error("设备告警工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(HandlingReqVo), commonResult.getMsg());
//            //throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
//        }
//        if (ObjectUtils.isEmpty(commonResult.getData())) {
//            log.error("设备告警工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(HandlingReqVo), JSONObject.toJSON(commonResult));
//        }
//        //修改工单状态
//        eventAlarmDO.setStatus(1);
//        eventAlarmMapper.updateById(eventAlarmDO);
    }

    @Override
    public PageResult<EventAlarmDO> getEventAlarmPageByLeft(EventAlarmProcessPageReqVO pageReqVO) {
        return eventAlarmMapper.selectPageByDevice(pageReqVO);
    }

    @Override
    public EventAlarmPointCountRespVO pointRoomEventAlarmStatistics(String spaceId) {
        EventAlarmPointCountRespVO respVO=new EventAlarmPointCountRespVO();
        SecurityDeviceAlarmDTO securityDeviceAlarmDTO=new SecurityDeviceAlarmDTO();
        securityDeviceAlarmDTO.setDeviceSpaceId(Long.valueOf(spaceId));
        CommonResult<EventAlarmPointCountDTO> result = securityApi.countroomAlarmStatistics(securityDeviceAlarmDTO);
        //转换
            BeanUtils.copyProperties(result.getData(),respVO);
        return respVO;
    }

    @Override
    public List<EventAlarmDO> getCarbonEventAlarmList(EventAlarmProcessReqVO exportReqVO) {
        return eventAlarmMapper.selectListCarbon(exportReqVO);
    }

    @Override
    public PageResult<EventAlarmDO> getSpaceCodePage(EventAlarmSpacePageReqVO pageVO) {
        Page<EventAlarmDO> page=new Page<>(pageVO.getPageNo(), pageVO.getPageSize());
        IPage<EventAlarmDO> doiPage=eventAlarmMapper.selectSpaceCodePage(page,pageVO);
        PageResult<EventAlarmDO> pageResult=new PageResult<>(doiPage.getRecords(),doiPage.getTotal());
        return pageResult;
    }

}

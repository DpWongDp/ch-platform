package com.sn.platform.module.security.service.alarm;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.TypeReference;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventLevelEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.security.api.security.dto.EventAlarmBusinessCreateDTO;
import com.sn.platform.module.security.api.security.dto.EventAlarmChildTypeRespDTO;
import com.sn.platform.module.security.api.security.dto.EventAlarmPointCountDTO;
import com.sn.platform.module.security.api.security.dto.SecurityDeviceAlarmDTO;
import com.sn.platform.module.security.controller.admin.alarm.vo.*;
import com.sn.platform.module.security.convert.alarm.AlarmEventConvert;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import com.sn.platform.module.security.dal.mysql.alarm.AlarmEventMapper;
import com.sn.platform.module.security.dal.mysql.alarmdetailrules.AlarmDetailRulesMapper;
import com.sn.platform.module.security.dal.mysql.alarmrules.AlarmRulesDOMapper;
import com.sn.platform.module.security.enums.security.*;
import com.sn.platform.module.security.mq.message.event.EventAlarmSendMessage;
import com.sn.platform.module.security.mq.producer.bim.BimProducer;
import com.sn.platform.module.security.mq.producer.event.EventProducer;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_EVENT_NOT_EXISTS;

/**
 * 安全管理告警 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
@Slf4j
public class AlarmEventServiceImpl implements AlarmEventService {

    @Resource
    private AlarmEventMapper alarmEventMapper;
    @Resource
    private AdminUserApi userApi;
    @Resource
    private BpmTaskApi bmpTaskApi;
    @Resource
    private DictDataApi dictDataApi;
    @Value("${bim.isPushBim}")
    private boolean isPushBim;
    @Value("${dt.ythAlarmPushUrl: }")
    private String ythAlarmPushUrl;
    @Value("${alarm.user}")
    private Integer userId ;
    @Resource
    private BpmInstanceBizApi bmpInstanceBizApi;

    @Resource
    private BimProducer bimProducer;

    @Resource
    private EventProducer eventProducer;

    @Resource
    private AlarmRulesDOMapper alarmRulesDOMapper;

    @Resource
    private AlarmDetailRulesMapper alarmDetailRulesMapper;

    @Value("${bimAlarmCountUrl}")
    protected String bimAlarmCountUrl;

    @Value("${dt.isDt:false}")
    private boolean isDt;

    @Resource
    private DeviceApi deviceApi;

    final static String APPROVE = "通过！";

    final static String BIM_PUSH_FRE = "BIM_PUSH_FRE";

    @Resource
    private RedisUtil redisUtil;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAlarmEvent(AlarmEventCreateReqVO createReqVO) {
        // 插入
        AlarmEventDO alarmEvent = AlarmEventConvert.INSTANCE.convert(createReqVO);
        alarmEvent.setId(IdGenerator.getGeneratorId());
        alarmEvent.setStatus(EventStatusEnum.WAITING.getScene());
        alarmEvent.setIsOrder(createReqVO.getIsOrder());
        //构造事件属性
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.AI_ALARM.getValue());
        createReqDTO.setEventName(EventTypeEnum.AI_ALARM.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(EventStatusEnum.WAITING.getScene());
        createReqDTO.setBusinessKey(String.valueOf(alarmEvent.getId()));
        createReqDTO.setDeviceCode(alarmEvent.getDeviceCode());
        createReqDTO.setDeviceId(alarmEvent.getDeviceId());
        //告警详细规则判断
        AlarmDetailRulesDO alarmDetailRulesDO = alarmDetailRulesMapper.selectOne(AlarmDetailRulesDO::getAlarmType, alarmEvent.getAlarmType(), AlarmDetailRulesDO::getStatus, 1);
        //是否在阈值之内
        if (alarmDetailRulesDO != null) {
           boolean isUp =  checkThreshold(alarmEvent, alarmDetailRulesDO);
            if (!isUp) {
                return null;
            }
            if (alarmDetailRulesDO.getIsReceive().equals(0)) {
                return null;
            }
            //判断更新频率是否新增
            boolean repeat =  checkRepeat(alarmDetailRulesDO, alarmEvent);
            if (!repeat) {
                return null;
            }
        }
        //告警规则判断
        AlarmRulesDO alarmRulesDO = alarmRulesDOMapper.selectOne(AlarmRulesDO::getOrderType, alarmEvent.getOrderType());
        //是否需要人工处理
        if (alarmRulesDO != null) {
            alarmEvent.setDealType(alarmRulesDO.getDealType());
            alarmEvent.setAlarmLevel(alarmRulesDO.getAlarmLevel());
            if (alarmRulesDO.getStatus().equals(0)) {
                return null;
            }
        }else {
            return null;
        }
        List<AlarmEventDO> alarmEventDOS = alarmEventMapper.selectList(AlarmEventDO::getEventCode, alarmEvent.getEventCode());
        if (alarmEventDOS.size() > 0) {
            throw exception("事件已录入！！");
        }
        //仅作记录
        if(Objects.equals(alarmEvent.getDealType(), DealTypeEnum.RECORD.getValue())) {
            alarmEvent.setStatus(EventStatusEnum.PROCESSED.getScene());
            createReqDTO.setStatus(EventStatusEnum.PROCESSED.getScene());
        }else {
            //推送告警到bim平台
            pushAlarmToBim(alarmEvent);
        }
        //推送事件中心
        eventProducer.sendEventSendMessage(createReqDTO);
        alarmEventMapper.insert(alarmEvent);
        // 返回
        return alarmEvent.getId();
    }

    private boolean checkRepeat(AlarmDetailRulesDO alarmDetailRulesDO, AlarmEventDO alarmEvent) {
        String key = String.valueOf(alarmEvent.getAlarmType());
        HashMap<String, Object> desc = JSON.parseObject(alarmEvent.getAlarmDesc(), new TypeReference<HashMap<String, Object>>() {
        });
        Object speed = desc.get("速度");
        Object plateNo = desc.get("车牌号");
        Object temp = desc.get("温度");
        if (!Objects.isNull(speed)) {
            key = key.concat(speed.toString());
        }
        if (!Objects.isNull(plateNo)) {
            key = key.concat(plateNo.toString());
        }
        if (!Objects.isNull(temp)) {
            key = key.concat(temp.toString());
        }
        Object check = redisUtil.get(key);
        if (!Objects.isNull(check)) {
            return false;
        }
        redisUtil.set(key, 1,alarmDetailRulesDO.getFrequency());
        return true;
    }

    private boolean checkThreshold(AlarmEventDO alarmEvent, AlarmDetailRulesDO alarmDetailRulesDO) {
        if (StringUtils.isNotBlank(alarmEvent.getAlarmDesc())) {
            HashMap<String, Object> desc = JSON.parseObject(alarmEvent.getAlarmDesc(), new TypeReference<HashMap<String, Object>>() {
            });
            BigDecimal real = BigDecimal.ZERO;
            Object speed = desc.get("速度");
            Object temp = desc.get("温度");
            if (!Objects.isNull(speed)) {
                real = new BigDecimal(speed.toString());
            }
            if (!Objects.isNull(temp)) {
                real = new BigDecimal(temp.toString());
            }
            //超限生成告警
            if((alarmDetailRulesDO.getThresholdUp().compareTo(real) < 0 &&  alarmDetailRulesDO.getThresholdDown().compareTo(real) > 0) && !real.equals(BigDecimal.ZERO)){
                return true;
            }
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAlarmEvent(AlarmEventDealReqVO updateReqVO) {
        // 校验存在
        validateAlarmEventExists(updateReqVO.getId());
        // 更新
        AlarmEventDO updateObj = alarmEventMapper.selectById(updateReqVO.getId());
        BpmTaskHandleReqDTO dto = new BpmTaskHandleReqDTO();
        if (updateReqVO.getStatus() <= updateObj.getStatus() && updateReqVO.getTaskId() != null) {
            throw exception("该状态不允许重复操作！！");
        }
        updateObj.setStatus(updateReqVO.getStatus());
        if (updateReqVO.getTaskId() != null) {
            dto.setId(updateReqVO.getTaskId());
        }
        if (Objects.equals(updateReqVO.getStatus(), EventStatusEnum.PROCESSING.getScene())) {
            if (StringUtils.isNotBlank(updateReqVO.getRemarks())) {
                dto.setReason(updateReqVO.getRemarks());
                updateObj.setRemarks(updateReqVO.getRemarks());
            }else {
                dto.setReason(APPROVE);
            }
            Map<String, Object> processVariables = new HashMap<>();
            //指定派单人
            Set<Long> as = new HashSet<>();
            as.add(updateReqVO.getUserId());
            updateReqVO.setAssignes(as);
            if (updateReqVO.getAssignes()!=null && updateReqVO.getAssignes().size()>0) {
                processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), updateReqVO.getAssignes());
            }
            dto.setVariables(processVariables);
            dto.setResult(AlarmResultEnum.NO.getValue());
            //更新事件状态
            CenterOrderBusinessReqDTO updateReqDTO = new CenterOrderBusinessReqDTO().setStatus(EventStatusEnum.PROCESSING.getScene()).setEventType(EventTypeEnum.AI_ALARM.getValue()).setBusinessKey(updateObj.getId())
                    .setDeviceCode(updateObj.getDeviceCode()).setDeviceId(updateObj.getDeviceId());
            eventProducer.sendEventSendMessage(updateReqDTO);
        } else  if (Objects.equals(updateReqVO.getStatus(), EventStatusEnum.PROCESSED.getScene())){
            //是否误判选择通路
            dto.setResult(AlarmResultEnum.YES.getValue());
            dto.setReason(APPROVE);
            if (updateReqVO.getIsFalse()==2) {
                //指定派单人
                Set<Long> as = new HashSet<>();
                as.add(Long.valueOf(userId));
                updateReqVO.setAssignes(as);
                Map<String, Object> processVariables = new HashMap<>();
                if (updateReqVO.getAssignes()!=null && updateReqVO.getAssignes().size()>0) {
                    processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), updateReqVO.getAssignes());
                }
                dto.setVariables(processVariables);
                updateObj.setStatus(EventStatusEnum.PROCESSED.getScene());
                updateObj.setIsFalse(updateReqVO.getIsFalse());
                dto.setResult(AlarmResultEnum.YES.getValue());
            }else {
                dto.setResult(AlarmResultEnum.NO.getValue());
                //存储文件
                if (StringUtils.isNotBlank(updateReqVO.getFileUrl()) ) {
                    updateObj.setHandleUrl(updateReqVO.getFileUrl());
                }
                if (StringUtils.isNotBlank(updateReqVO.getHandleResult()) ) {
                    updateObj.setHandleResult(updateReqVO.getHandleResult());
                    dto.setReason(updateReqVO.getHandleResult());
                }
            }
            //更新事件状态
            CenterOrderBusinessReqDTO updateReqDTO = new CenterOrderBusinessReqDTO().setStatus(EventStatusEnum.PROCESSED.getScene()).setEventType(EventTypeEnum.AI_ALARM.getValue()).setBusinessKey(updateObj.getId()) .setDeviceCode(updateObj.getDeviceCode()).setDeviceId(updateObj.getDeviceId());
            eventProducer.sendEventSendMessage(updateReqDTO);
            if (isPushBim) {
                bimProducer.sendBimSendMessage(updateObj.getDeviceCode(), BimDealResultEnum.CLOSE.getValue(), updateObj.getAlarmLevel(), updateObj.getOrderName(), updateObj.getEventCode(), updateObj.getAlarmTime());
            }
        }else  if (Objects.equals(updateReqVO.getStatus(), EventStatusEnum.WAITING.getScene())){
            BpmProcessInstanceCreateReqDTO create = new BpmProcessInstanceCreateReqDTO();
            create.setProcessDefinitionKey(ProcessKeyEnum.AI_ALARM_PROCESSING.getKey());
            //查询有派单权限的人id
            CommonResult<List<Long>> idFromCheck = userApi.getIdFromCheck(AlarmMeanEnum.getList());
            if (idFromCheck.isError() || idFromCheck.getData().size() == 0) {
                throw exception("获取派单用户失败！");
            }
            //工作流派单人参数赋值
            Set<Long> longs = new HashSet<>(idFromCheck.getData());
            Map<String, Object> processVariables = new HashMap<>();
            processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), longs);
            create.setVariables(processVariables);
            create.setBusinessKey(String.valueOf(updateObj.getId()));
            //创建流程实例
            CommonResult<String> processInstanceId = bmpInstanceBizApi.createProcessInstance(WebFrameworkUtils.getLoginUserId(), create);
            if (processInstanceId.isError() || StringUtils.isBlank(processInstanceId.getData())) {
                throw exception("创建流程失败！");
            }
            String processInstance = processInstanceId.getData();
            updateObj.setFlowId(processInstance);
        }
        if(updateReqVO.getIsFalse() != null && updateReqVO.getIsFalse() != 2 && !Objects.equals(updateReqVO.getStatus(), EventStatusEnum.WAITING.getScene())){
            dto.setBusinessId(Long.valueOf(updateReqVO.getId()));
            CommonResult<TaskRespResultDTO> taskRespResultDTOCommonResult = bmpTaskApi.approveResult(dto);
            if (taskRespResultDTOCommonResult.isError()) {
                throw exception("流程更新失败！"+taskRespResultDTOCommonResult.getMsg());
            }
        }
        alarmEventMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAlarmEventData(AlarmEventWebUpdateDataReqVO updateReqVO) {
        Collection<String> ids = Arrays.asList(updateReqVO.getIds().split(","));
        List<AlarmEventDO> alarmEventDOS = alarmEventMapper.selectBatchIds(ids);
        for (AlarmEventDO alarmEventDO : alarmEventDOS) {
            //误报结束
            if (updateReqVO.getIsFalse() != null && updateReqVO.getIsFalse().equals(2)) {
                alarmEventDO.setStatus(EventStatusEnum.PROCESSED.getScene());
                alarmEventDO.setIsFalse(updateReqVO.getIsFalse());
                //推送Bim告警
                pushAlarmToBim(alarmEventDO);
            }else {
                if (updateReqVO.getDtConfirm() != null) {
                    alarmEventDO.setDtConfirm(updateReqVO.getDtConfirm());
                    //状态为已完成
                    if(alarmEventDO.getPlatConfirm() && alarmEventDO.getDtConfirm()){
                        alarmEventDO.setStatus(EventStatusEnum.PROCESSED.getScene());
                        pushAlarmToBim(alarmEventDO);
                    }
                    //状态为处理中
                    if(alarmEventDO.getPlatConfirm() && !alarmEventDO.getDtConfirm()) {
                        alarmEventDO.setStatus(EventStatusEnum.PROCESSING.getScene());
                    }
                }
            }
        }
        // 更新
        alarmEventMapper.updateBatch(alarmEventDOS);
    }

    @Override
    public void deleteAlarmEvent(String id) {
        // 校验存在
        validateAlarmEventExists(id);
        // 删除
        alarmEventMapper.deleteById(id);
    }

    private void validateAlarmEventExists(String id) {
        if (alarmEventMapper.selectById(id) == null) {
            throw exception(ALARM_EVENT_NOT_EXISTS);
        }
    }

    @Override
    public AlarmEventDO getAlarmEvent(String id) {
        return alarmEventMapper.selectById(id);
    }

    @Override
    public List<AlarmEventDO> getAlarmEventList(Collection<String> ids) {
        return alarmEventMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AlarmEventDO> getAlarmEventPage(AlarmEventPageReqVO pageReqVO) {
        return alarmEventMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmEventDO> getAlarmEventList(AlarmEventExportReqVO exportReqVO) {
        return alarmEventMapper.selectList(exportReqVO);
    }

    @Override
    public void createAlarmEventBatch(List<AlarmEventCreateReqVO> createReqVO) {
        List<AlarmEventDO> insert = new ArrayList<>();
        // 插入
        for (AlarmEventCreateReqVO alarmEventCreateReqVO : createReqVO) {
            AlarmEventDO alarmEventDO = AlarmEventConvert.INSTANCE.convert(alarmEventCreateReqVO);
            insert.add(alarmEventDO);
        }
        alarmEventMapper.insertBatch(insert);
    }

    @Override
    public void updateAlarmEventBatch(List<AlarmEventUpdateReqVO> updateReqVO) {
        List<AlarmEventDO> update = new ArrayList<>();
        // 插入
        for (AlarmEventUpdateReqVO alarmEventUpdateReqVO : updateReqVO) {
            // 校验存在
            validateAlarmEventExists(alarmEventUpdateReqVO.getId());
            AlarmEventDO alarmEventDO = AlarmEventConvert.INSTANCE.convert(alarmEventUpdateReqVO);
            update.add(alarmEventDO);
        }
        alarmEventMapper.updateBatch(update);
    }

    @Override
    public void deleteAlarmEventBatch(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            for (String id : ids.split(",")) {
                // 校验存在
                validateAlarmEventExists(id);
                // 删除
                alarmEventMapper.deleteById(id);
            }
        }
    }

    @Override
    public Map<String, Object> analysisTodayAlarm(Integer orderType) {
        Map<String, Object> map = alarmEventMapper.thisDayAlarmNum(orderType);
        List<Map<String, Object>> alarmEventDOS = alarmEventMapper.thisDayAlarmNumByType(orderType);
        if (alarmEventDOS.size()>0) {
            DictDataReqDTO queryDTO = new DictDataReqDTO();
            queryDTO.setDictType(DictTypeEnum.ALARM_TYPE.getValue());
            CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
            if (!dictList.isSuccess()) {
                throw exception("菜单字典远程调用异常!!");
            }
            map.put("typeGroup", alarmEventDOS);
            for (Map<String, Object> alarmEventDO : alarmEventDOS) {
                alarmEventDO.put("rate",new BigDecimal(alarmEventDO.get("todayNum").toString()).multiply(BigDecimal.valueOf(100))
                        .divide(new BigDecimal(map.get("todayNum").toString()), 2, RoundingMode.HALF_UP));
                dictList.getData().forEach(dictDataRespDTO -> {
                    if (dictDataRespDTO.getValue().equals(alarmEventDO.get(DictTypeEnum.ALARM_TYPE.getValue()))) {
                        alarmEventDO.put(DictTypeEnum.ALARM_TYPE.getValue(), dictDataRespDTO.getLabel());
                    }
                });
            }
        }
        if (null == map) {
            map = new HashMap<>();
            map.put("todayNum", 0);
            map.put("dealNum", 0);
            map.put("toDealNum", 0);
        }
        return map;
    }

    @Override
    public Map<Integer, Object> analysisWeekTopPlace(Integer orderType) {
        Map<Integer, Object> re = new HashMap<>();
        Map<String, String> mapThisWeek = generateDateSpan(CountTypeEnum.WEEK);
        Map<String, String> mapPrevWeek = generatePreviousWeek();
        //本周事件数
        List<AlarmEventGroupShowVO> totalWeek = new ArrayList<>();
        List<AlarmEventGroupShowVO> totalWeekTemp = countTotalByTimeSpan(orderType,
                mapThisWeek.get(DateStrUtil.START_TIME_STR), mapThisWeek.get(DateStrUtil.END_TIME_STR));
        totalWeek = totalWeekTemp;
        if (totalWeekTemp.size() > 0) {
            if (totalWeekTemp.size() > 5) {
                totalWeek = totalWeekTemp.subList(0, 5);
            }
            final DecimalFormat decimalFormat = new DecimalFormat("#.##");
            Integer count = 1;
            //本周总事件数
            AlarmEventGroupShowVO thisWeek = alarmEventMapper.selectTotalCountByTime(orderType,null,
                    mapThisWeek.get(DateStrUtil.START_TIME_STR), mapThisWeek.get(DateStrUtil.END_TIME_STR));
            for (AlarmEventGroupShowVO alarmEventGroupShowVO : totalWeek) {
                //上周事件数
                AlarmEventGroupShowVO totalPrevWeek = selectTotalByTime(orderType,alarmEventGroupShowVO.getName(),
                        mapPrevWeek.get(DateStrUtil.START_TIME_STR), mapPrevWeek.get(DateStrUtil.END_TIME_STR));
                // 本周环比
                if (totalPrevWeek != null) {
                    alarmEventGroupShowVO.setWeekRate(decimalFormat.format(rate(alarmEventGroupShowVO.getTotal(), totalPrevWeek.getTotal())));
                }else{
                    alarmEventGroupShowVO.setWeekRate(String.valueOf(100));
                }
                alarmEventGroupShowVO.setRate(new BigDecimal(alarmEventGroupShowVO.getTotal().toString()).multiply(BigDecimal.valueOf(100))
                        .divide(thisWeek == null?BigDecimal.ZERO:thisWeek.getTotal(), 2, RoundingMode.HALF_UP));
                re.put(count,alarmEventGroupShowVO);
                count ++;
            }
        }
        return re;
    }


    /**
     * <h2>获取日期间隔</h2>
     * 目前只支持：当日，当月，当年
     * @param countTypeEnum 分析统计类型
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private   Map<String, String> generateDateSpan(CountTypeEnum countTypeEnum) {
        Map<String, String> dateSpanMap = new HashMap<>(2);
        if (CountTypeEnum.DAY.equals(countTypeEnum)) {
            // 按日
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfToday());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else if(CountTypeEnum.MONTH.equals(countTypeEnum)) {
            // 按月
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfThisMonth());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else if (CountTypeEnum.YEAR.equals(countTypeEnum)) {
            // 按年
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfThisYear());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else if (CountTypeEnum.WEEK.equals(countTypeEnum)) {
            // 按周
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfThisWeek());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else {
            throw exception("统计维度异常");
        }
        return dateSpanMap;
    }

    /**
     * <h2>获取昨天到昨天此时的时间戳</h2>
     * @return 如：{'startTime': '2023-06-30 10:15:59', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private Map<String, String> generateYesterday() {
        Map<String, String> map = new HashMap<>(2);
        DateTime yesterday = DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1);
        map.put(DateStrUtil.START_TIME_STR, DateUtil.beginOfDay(yesterday.toJdkDate()).toString());
        // 昨天
        map.put(DateStrUtil.END_TIME_STR, DateUtil.endOfDay(yesterday.toJdkDate()).toString());
        return map;
    }

    /**
     * <h2>获取上周到上周当天的时间戳</h2>
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private Map<String, String> generatePreviousWeek() {
        Map<String, String> map = new HashMap<>(2);
        map.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfLastWeek());
        // 去年今天
        map.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfLastWeek());
        return map;
    }

    /**
     * <h2>环比/同比计算逻辑</h2>
     * <p/>
     * 同比是以上年同期为基期相比较，即本期某一时间段与上年某一时间段相比， 可以理解为今年第 n 月与去年第 n 月的比较。
     * 计算公式：同比增长率＝（本期数－同期数）／同期数×100%
     * <p/>
     * 环比是与上一个相邻统计周期相比较，表明统计指标逐期的发展变化 , 可以理解为第 n 月与第 n-1 月的比较。
     * 计算公式：环比增长率 =（本期数－上期数）／上期数 ×100%
     * <p/>
     * 返回两位小数的百分比数值，例如 0.01 == 0.01%
     * @return 非法则为0，否则返回百分比数值部分
     */
    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if(previous.compareTo(BigDecimal.ZERO) > 0){
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
    /**
     * @author ZhangHuaHui
     * @description 根据地点名称统计前五周告警数
     * @date 2023/10/27 10:27
     */
    @Override
    public List<AlarmEventGroupShowVO> countTotalByTimeSpan(Integer orderType, String startTime, String endTime) {
        return alarmEventMapper.selectTotalByTimeSpan(orderType,startTime, endTime);
    }

    /**
     * @author ZhangHuaHui
     * @description 根据地点名称查询上周告警数
     * @date 2023/10/27 10:27
     */
    @Override
    public AlarmEventGroupShowVO selectTotalByTime(Integer orderType,String name,String startTime, String endTime) {
        return alarmEventMapper.selectTotalByTime(orderType,name,startTime, endTime);
    }


    @Override
    public List<AlarmCountRespVO> statisticsCountAlarmDate(Long userId, String dateType, String orderType) {
        List<AlarmCountRespVO> result = new ArrayList<>();
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusMonths(1);
        List<Map<String, Object>> countTimeList = new ArrayList<>();
        int type = DateTypeEnum.WEEK.getType();
        //默认近七天统计
        if(DateTypeEnum.MONTH.getValue().equals(dateType)) {
            startTime = endTime.minusMonths(1).plusDays(1);
            type = DateTypeEnum.MONTH.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        if(DateTypeEnum.YEAR.getValue().equals(dateType)){
            startTime = endTime.minusYears(1).plusMonths(1);
            type = DateTypeEnum.YEAR.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.MONTH.getCode(), null, null, startTime, endTime, true);
        }
        if(DateTypeEnum.WEEK.getValue().equals(dateType)){
            startTime = endTime.minusWeeks(1).plusDays(1);
            type = DateTypeEnum.WEEK.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        //已处理
        List<Map<String, Object>> fin = ObtainStatisticalResults(countTimeList, alarmEventMapper.statisticsAlarmByDateDealCount(type, null, startTime, endTime,EventStatusEnum.PROCESSED.getScene().toString(), orderType));
        //总数
        List<Map<String, Object>> all = ObtainStatisticalResults(countTimeList, alarmEventMapper.statisticsAlarmByDateCount(type, null, startTime, endTime,null, orderType));
        AlarmCountRespVO finVO = new AlarmCountRespVO();
        finVO.setName("已处理数");
        finVO.setData(fin);
        AlarmCountRespVO allVO = new AlarmCountRespVO();
        allVO.setName("告警总数");
        allVO.setData(all);
        result.add(finVO);
        result.add(allVO);
        return result;
    }

    @Override
    public List<Map<String, Object>> getAiAlarmCount(LocalDateTime time) {
        List<Map<String, Object>> data = alarmEventMapper.getAlarmNumByTypeTime(null, time);
        return data;
    }

    @Override
    public AlarmInfoCountVO getAlarmInfoCount(AlarmEventPageReqVO pageVO) {
        return alarmEventMapper.getAlarmInfoCount(pageVO);
    }
    
    @Override
    public BaseMapper<AlarmEventDO> getBaseMapper() {
        return alarmEventMapper;
    }

    @Override
    public void sendEventBusinessMessage(EventAlarmBusinessCreateDTO dto) {
        eventProducer.sendEventBusinessMessage(dto);
    }

    @Override
    public void updateBusiness(EventAlarmSendMessage message) {
        // 插入
        AlarmEventDO alarmEvent = new AlarmEventDO();
        BeanUtils.copyProperties(message, alarmEvent);
        alarmEvent.setId(IdGenerator.getGeneratorId());
        alarmEvent.setStatus(EventStatusEnum.WAITING.getScene());
        LoginUser loginUser = new LoginUser();
        loginUser.setId(Long.valueOf(userId));
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setTenantId(Long.valueOf(userId));
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        alarmEvent.setCreator(String.valueOf(Long.valueOf(userId)));
        alarmEvent.setIsOrder(0);
        alarmEvent.setEventCode("GD"+System.currentTimeMillis());
        DeviceQueryRespDTO dto=new DeviceQueryRespDTO();
        dto.setDeviceCode(message.getDeviceCode());
        DeviceRespDTO data = this.deviceApi.getByDeviceCode(dto).getCheckedData();
        alarmEvent.setDeviceName(data.getDeviceName());
        alarmEvent.setDeviceNameEn(data.getThirdId());
        alarmEvent.setDeviceId(String.valueOf(data.getId()));
        alarmEvent.setDevicePlace(data.getDevicePlace());
        alarmEvent.setAlarmAddress(data.getDevicePlace());
        alarmEvent.setOrderType(-1);
        alarmEvent.setDevicePlaceId(data.getDevicePlaceId());
        alarmEvent.setDeviceProductId(data.getProductId());
        alarmEvent.setAlarmType(message.getAlarmType());
        //推送告警到bim平台
        pushAlarmToBim(alarmEvent);
        alarmEventMapper.insert(alarmEvent);
        //todo 一体机推送接口
//        pushAlarmYthPlatForm(alarmEvent);
    }
    public void pushAlarmToBim(AlarmEventDO alarmEvent){
        //过期时间秒单位
        Object timeOut = redisUtil.get(BIM_PUSH_FRE);
        //bim推送優化
        Object alarmEventPushBim = redisUtil.get(alarmEvent.getDeviceCode().concat(alarmEvent.getAlarmType()+""));
        if (alarmEventPushBim == null) {
            if (isPushBim) {
                //告警状态推送
                Integer status = BimDealResultEnum.UNPROCESSED.getValue();
                if (alarmEvent.getStatus().equals(EventStatusEnum.PROCESSED.getScene())) {
                    status = BimDealResultEnum.CLOSE.getValue();
                }
                bimProducer.sendBimSendMessage(alarmEvent.getDeviceCode(), status, alarmEvent.getAlarmLevel(), alarmEvent.getOrderName(), alarmEvent.getEventCode(), alarmEvent.getAlarmTime());
                if (timeOut != null) {
                    redisUtil.set(alarmEvent.getDeviceCode().concat(alarmEvent.getAlarmType()+""), alarmEvent.getDeviceCode().concat(alarmEvent.getAlarmType()+""), Long.parseLong(timeOut.toString()));
                }else {
                    redisUtil.set(alarmEvent.getDeviceCode().concat(alarmEvent.getAlarmType()+""), alarmEvent.getDeviceCode().concat(alarmEvent.getAlarmType()+""), 300);
                }
            }
        }
    }

    private void pushAlarmYthPlatForm(AlarmEventDO alarmEvent) {
        try {
            String post = null;
            if (StringUtils.isNotBlank(ythAlarmPushUrl)) {
                post = HttpRequest.post(ythAlarmPushUrl)
                        .contentType(ContentType.JSON.getValue())
                        .body(JSON.toJSONString(alarmEvent))
                        .timeout(2000)
                        .execute()
                        .body();
            }
            log.error("获取推送一体机告警记录请求结果: [{}]", post);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("获取推送一体机记录请求结果失败！！！");
        }
    }


    private List<Map<String, Object>> ObtainStatisticalResults(List<Map<String, Object>> zero, List<Map<String, Object>> notZero){
        List<Map<String, Object>> result = new ArrayList<>();
        if (zero.size() > 0) {
            zero.forEach(time->{
                Map<String, Object> te1 = new HashMap<>();
                te1.put("name",time.get(DateStrUtil.START_TIME_STR));
                te1.put("value",BigDecimal.ZERO);
                if (notZero.size()>0) {
                    notZero.forEach(t->{
                        if(t.get("name").toString().equals(time.get(DateStrUtil.START_TIME_STR))){
                            te1.put("value",t.get("value"));
                        }
                    });
                }
                result.add(te1);
            });
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateYthAlarmEventData(AlarmEventYthUpdateDataReqVO updateReqVO) {
        // 校验存在
        Collection<String> ids = Arrays.asList(updateReqVO.getIds().split(","));
        List<AlarmEventDO> alarmEventDOS = alarmEventMapper.selectBatchIds(ids);
        for (AlarmEventDO alarmEventDO : alarmEventDOS) {
            if(alarmEventDO.getIsFalse() == 2 || alarmEventDO.getPlatConfirm()){
                throw exception("该告警已经处理误报或者确认！");
            }
            //误报结束
            if ((updateReqVO.getIsFalse() != null && updateReqVO.getIsFalse().equals(2))) {
                alarmEventDO.setStatus(EventStatusEnum.PROCESSED.getScene());
                alarmEventDO.setIsFalse(updateReqVO.getIsFalse());
                //推送关闭到bim
                pushAlarmToBim(alarmEventDO);
            }else {
                if (updateReqVO.getPlatConfirm() != null) {
                    alarmEventDO.setPlatConfirm(updateReqVO.getPlatConfirm());
                    //状态为处理中
                    if(alarmEventDO.getPlatConfirm() && alarmEventDO.getDtConfirm()){
                        alarmEventDO.setStatus(EventStatusEnum.PROCESSED.getScene());
                        //推送关闭到bim
                        pushAlarmToBim(alarmEventDO);
                    }
                    if(alarmEventDO.getPlatConfirm() && !alarmEventDO.getDtConfirm()) {
                        alarmEventDO.setStatus(EventStatusEnum.PROCESSING.getScene());
                    }
                }
            }
        }
        // 更新
        alarmEventMapper.updateBatch(alarmEventDOS);
    }

    @Override
    public Long getAlarmByTimeAndDeviceCode(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        LambdaQueryWrapper<AlarmEventDO> lqw= Wrappers.lambdaQuery();
        if (securityDeviceAlarmDTO.getStartTime()!=null && securityDeviceAlarmDTO.getEndTime()!=null){
            lqw.between(true,AlarmEventDO::getAlarmTime,securityDeviceAlarmDTO.getStartTime(),securityDeviceAlarmDTO.getEndTime());
        }
        if (StringUtils.isNotEmpty(securityDeviceAlarmDTO.getDeviceCode())){
            lqw.eq(true,AlarmEventDO::getDeviceCode,securityDeviceAlarmDTO.getDeviceCode());
        }
        if (StringUtils.isNotEmpty(securityDeviceAlarmDTO.getDeAlarmType())){
            lqw.eq(true,AlarmEventDO::getDeAlarmType,securityDeviceAlarmDTO.getDeAlarmType());
        }
        if (StringUtils.isNotEmpty(securityDeviceAlarmDTO.getDeParentType())){
            lqw.eq(true,AlarmEventDO::getAlarmType,securityDeviceAlarmDTO.getDeParentType());
        }
        if (securityDeviceAlarmDTO.getDeviceProductList()!=null&&securityDeviceAlarmDTO.getDeviceProductList().size()>0){
            lqw.in(true,AlarmEventDO::getDeviceProductId,securityDeviceAlarmDTO.getDeviceProductList());
        }
        return alarmEventMapper.selectCount(lqw);
    }

    @Override
    public List<String> countChildTypeByDevice(SecurityDeviceAlarmDTO securityDTO) {
        return alarmEventMapper.selectChildTypeByDevice(securityDTO.getStartTime(),securityDTO.getEndTime(),securityDTO.getDeviceCode());
    }

    @Override
    public List<EventAlarmChildTypeRespDTO> countMapByChildType(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return alarmEventMapper.selectMapByChildType(securityDeviceAlarmDTO);
    }

    @Override
    public EventAlarmPointCountDTO countroomAlarmStatistics(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return alarmEventMapper.recentThirtyAlarmNum(securityDeviceAlarmDTO.getDeviceSpaceId());
    }

    @Override
    public List<Map<String, Object>> analysisSecurityAlarmTypeCount(LocalDateTime time, LocalDateTime endTime) {
        //生产安全
        List<Map<String, Object>> data = alarmEventMapper.getAlarmByTypeAndTime(null, time, endTime, null);
        //低碳工厂
        if (isDt) {
            List<Map<String, Object>> dtData = obtainDtAlarmCountThisYear(time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), endTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            data.addAll(dtData);
        }
        return data;
    }

    private List<Map<String, Object>> obtainDtAlarmCountThisYear(String time, String endTime) {
        List<Map<String, Object>> result = new ArrayList<>();
        String post = HttpRequest.get(bimAlarmCountUrl.concat("?time=").concat(time).concat("&endTime=").concat(endTime))
                .contentType(ContentType.JSON.getValue())
                .timeout(2000)
                .execute()
                .body();
        String data = JSONUtil.parseObj(post).get("data").toString();
        List<Object> dataValue = JSONArray.parseArray(data);
        for (Object object : dataValue) {
            Map <String,Object> ret = (Map<String, Object>) object;//取出list里面的值转为map
            result.add(ret);
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> analysisThisYearAlarm(Integer alarmType, String time, String endTime) {
        if (time == null) {
            time = LocalDateTime.of(LocalDate.from(LocalDateTime.now().with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            endTime = LocalDateTime.of(LocalDate.from(LocalDateTime.now().with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        }
        return alarmEventMapper.getAlarmByTypeAndTime(null, LocalDateTime.parse(time, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), LocalDateTime.parse(endTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), alarmType);
    }

}

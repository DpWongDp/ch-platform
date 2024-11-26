package com.sn.platform.module.maintenance.service.templateorder;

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
import com.sn.platform.module.bpm.enums.DispatchTypeEnum;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventLevelEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.convert.templateorder.TemplateOrderConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.templateitems.TemplateItemsMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdeitems.TemplateOrderDeitemsMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdevice.TemplateOrderDeviceMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateplan.TemplatePlanMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateplandevice.TemplatePlanDeviceMapper;
import com.sn.platform.module.maintenance.enums.DataTypeConstants;
import com.sn.platform.module.maintenance.enums.MaintenanceAndPatrolOrderStateEnum;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.service.templateorderdevice.TemplateOrderDeviceService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

/**
 * 工单记录管理 Service 实现类
 *
 * @author 广西文船
 */
@AllArgsConstructor
@Slf4j
@Service
@Validated
public class TemplateOrderServiceImpl implements TemplateOrderService {

    @Resource
    private TemplateOrderMapper templateOrderMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private TemplatePlanDeviceMapper templatePlanDeviceMapper;
    @Resource
    private TemplateOrderDeviceService templateOrderDeviceService;
    @Resource
    private TemplateOrderDeviceMapper templateOrderDeviceMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private TemplateOrderDeitemsMapper templateOrderDeitemsMapper;
    @Resource
    private TemplatePlanMapper templatePlanMapper;
    @Resource
    private TemplateItemsMapper templateItemsMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private CenterOrderApi centerOrderApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createTemplateOrder(TemplateOrderCreateReqVO createReqVO) {
        // 插入
        TemplateOrderDO templateOrder = TemplateOrderConvert.INSTANCE.convert(createReqVO);
        templateOrderMapper.insert(templateOrder);
        // 返回
        return templateOrder.getId();
    }

    @Override
    public TemplateOrderDO createTemplateOrder(TemplateOrderCreateReqVO createReqVO, Integer dispatchStatus, Long planUserId) {
        // 设置初始工单状态
        Map<String, Object> variables = new HashMap<>();
        variables.put(TaskVariableEnum.AUTO.getKey(), DispatchTypeEnum.MANUAL.getValue());
        String status = MaintenanceAndPatrolOrderStateEnum.PENDING_ASSIGNMENT.getCode();

        //枚举
        if (DispatchTypeEnum.isAuto(dispatchStatus)) {
            variables.put(TaskVariableEnum.AUTO.getKey(), DispatchTypeEnum.AUTO.getValue());
            variables.put(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", planUserId));
            status = MaintenanceAndPatrolOrderStateEnum.PENDING_ASSIGNMENT.nextState().getCode();
        }

        // 插入
        TemplateOrderDO templateOrder = TemplateOrderConvert.INSTANCE.convert(createReqVO);
        templateOrder.setStatus(Integer.valueOf(status));
        templateOrderMapper.insert(templateOrder);

        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        processInstanceCreateReqDTO.setBusinessKey(String.valueOf(templateOrder.getId()));
        processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.MAINTENANCE_TASK_FLOW.getKey());

        processInstanceCreateReqDTO.setVariables(variables);

        String InstanceId = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO).getCheckedData();

        templateOrderMapper.updateById(new TemplateOrderDO()
                .setId(templateOrder.getId())
                .setInstanceId(InstanceId)
                .setStatus(Integer.valueOf(status)));

        templateOrder = templateOrderMapper.selectById(templateOrder.getId());
        // 返回
        return templateOrder;
    }

    @Override
    public void updateTemplateOrder(TemplateOrderUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateOrderExists(Long.valueOf(updateReqVO.getId()));
        // 更新
        TemplateOrderDO updateObj = TemplateOrderConvert.INSTANCE.convert(updateReqVO);
        templateOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplateOrder(Long id) {
        // 校验存在
        validateTemplateOrderExists(id);
        // 删除
        templateOrderMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private TemplateOrderDO validateTemplateOrderExists(Long id) {
        TemplateOrderDO result = templateOrderMapper.selectById(id);
        if (result == null) {
            throw exception(TEMPLATE_ORDER_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchTemplateOrder(Set<Long> ids) {
        // 校验存在
        validateTemplateOrderExists(ids);
        // 删除
        templateOrderMapper.deleteByIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<TemplateOrderDO> validateTemplateOrderExists(Set<Long> ids) {
        List<TemplateOrderDO> resultList = templateOrderMapper
                .selectList(TemplateOrderDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(TemplateOrderDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    TEMPLATE_ORDER_NOT_EXISTS.getCode(),
                    TEMPLATE_ORDER_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public TemplateOrderRespVO getTemplateOrder(Long id) {
        TemplateOrderRespVO templateOrderRespVO = TemplateOrderConvert.INSTANCE.convert(templateOrderMapper.selectById(id));
        LambdaQueryWrapper<TemplateOrderDeviceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, TemplateOrderDeviceDO::getOrderId, id);
        List<TemplateOrderDeviceDO> list = templateOrderDeviceMapper.selectList(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (TemplateOrderDeviceDO te : list) {
                te.setDeviceRespDTO(deviceApi.getDevice(te.getDeviceId()).getData());
            }
            templateOrderRespVO.setTemplateDeviceList(list);
        }
        templateOrderRespVO.setTemplatePlanDO(templatePlanMapper.selectById(templateOrderRespVO.getPlanId()));
        return templateOrderRespVO;
    }

    @Override
    public List<TemplateOrderDO> getTemplateOrderList(Collection<Long> ids) {
        return templateOrderMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplateOrderDO> getTemplateOrderPage(TemplateOrderPageReqVO pageReqVO) {
        buildParamYth(pageReqVO);
        PageResult<TemplateOrderDO> pageResult = templateOrderMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotNull(pageResult) && CollUtil.isNotEmpty(pageResult.getList())) {
            pageResult.getList().forEach(e -> {
                LambdaQueryWrapper<TemplateOrderDeviceDO> lqw = new LambdaQueryWrapper<>();
                lqw.eq(TemplateOrderDeviceDO::getOrderId, e.getId());
                e.setTotalDeviceSize(templateOrderDeviceMapper.selectCount(lqw).intValue());
                LambdaQueryWrapper<TemplateOrderDeviceDO> te = Wrappers.lambdaQuery();
                te.eq(TemplateOrderDeviceDO::getOrderId, e.getId());
                te.eq(TemplateOrderDeviceDO::getStatus, DataTypeConstants.MAINTENANCE_ORDER_ONTCHECKED_TYPE);
                e.setOntCheckedDeviceSize(templateOrderDeviceMapper.selectCount(te).intValue());
                LambdaQueryWrapper<TemplateOrderDeviceDO> de = Wrappers.lambdaQuery();
                de.eq(TemplateOrderDeviceDO::getOrderId, e.getId());
                de.eq(TemplateOrderDeviceDO::getStatus, DataTypeConstants.MAINTENANCE_CHECKED_TYPE);
                e.setCheckedDeviceSize(templateOrderDeviceMapper.selectCount(de).intValue());
            });

        }
        return pageResult;
    }

    private void buildParamYth(TemplateOrderPageReqVO pageReqVO) {
        if (pageReqVO.getType() != null) {
            if (pageReqVO.getType() == 0) {
                pageReqVO.setStatusList(List.of(0, 1, 2));
            }
            if (pageReqVO.getType() == 2) {
                pageReqVO.setStatusList(List.of(3));
            }
        }
    }

    @Override
    public List<TemplateOrderDO> getTemplateOrderList(TemplateOrderExportReqVO exportReqVO) {
        List<TemplateOrderDO> list = templateOrderMapper.selectList(exportReqVO);
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(e -> {
                CommonResult<DictDataRespDTO> data = dictDataApi.getDictData("maintenanceOrderStatus", e.getStatus().toString());
                if (ObjectUtil.isNotEmpty(data.getData())) {
                    e.setStatusName(data.getData().getLabel());
                }
                if (e.getUserId() != null) {
                    CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(e.getUserId());
                    if (ObjectUtil.isNotEmpty(user.getData())) {
                        e.setUserName(user.getData().getNickname());
                    }
                }
            });
        }
        return list;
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
            MaintenanceDeviceRespVO maintenanceDeviceVO = templateOrderDeviceMapper.countDeviceByTime(start, end);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MaintenanceDeviceRespVO(DateUtil.parse(start).toDateStr(), BigDecimal.ZERO);
            }
            // 统计维度是年的，则返回到月份即可 2023-05
            if (DateTypeEnum.YEAR.equals(countType)) {
                maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 7));
            }
            resultList.add(maintenanceDeviceVO);
        }
        return resultList;
    }

    @Override
    public List<TemplateAnalysisRespVO> countFinishRate(String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDateTime startTime = null;
        // 近一周
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusDays(6).toLocalDate(), LocalTime.MIN);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusMonths(1).toLocalDate(), LocalTime.MIN);
            // 近一年(近12个月)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusYears(1).toLocalDate(), LocalTime.MIN);
        }
        List<TemplateAnalysisRespVO> list = templateOrderMapper.countOrderStatus(startTime, localDateTime);
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(e -> e.setName(
                    MaintenanceEnums.getEnumType(DataTypeConstants.MAINTENANCE_ORFER_TYPE, e.getName()))
            );
        }
        return list;
    }

    @Override
    public List<TemplateAnalysisRespVO> countDeviceStatus(String type) {
        List<TemplateAnalysisRespVO> list = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDateTime startTime = null;
        // 近一周
        if (DateTypeEnum.WEEK.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusDays(6).toLocalDate(), LocalTime.MIN);
            // 近一个月(近30天)
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusMonths(1).toLocalDate(), LocalTime.MIN);
            // 近一年(近12个月)
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            startTime = LocalDateTime.of(localDateTime.minusYears(1).toLocalDate(), LocalTime.MIN);
        }
        DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
        dictDataReqDTO.setDictType(DataTypeConstants.DEVICE_IMSPECT_TYPE);
        CommonResult<List<DictDataRespDTO>> dict = dictDataApi.getDictList(dictDataReqDTO);
        List<DictDataRespDTO> dtoList = dict.getData();
        if (CollUtil.isNotEmpty(dtoList)) {
            for (DictDataRespDTO respDTO : dtoList) {
                TemplateAnalysisRespVO templateAnalysisRespVO = new TemplateAnalysisRespVO();
                LambdaQueryWrapper<TemplateOrderDeviceDO> lqw = Wrappers.lambdaQuery();
                lqw.between(true, TemplateOrderDeviceDO::getCreateTime, startTime, localDateTime);
                lqw.eq(true, TemplateOrderDeviceDO::getStatus, Integer.valueOf(respDTO.getValue()));
                templateAnalysisRespVO.setValue(new BigDecimal(templateOrderDeviceMapper.selectCount(lqw)));
                if (Integer.parseInt(respDTO.getValue()) == 0) {
                    templateAnalysisRespVO.setName(DataTypeConstants.TEMPLATE_DEVICE_ONTCHECKED_STATUS);
                } else {
                    templateAnalysisRespVO.setName(DataTypeConstants.TEMPLATE_DEVICE_CHECKED_STATUS);
                }
                list.add(templateAnalysisRespVO);
            }
        }
        //直接查维保设备
        return list;
    }

    @Override
    public Long createOrder(TemplateOrderCreateReqVO createReqVO) {
        // 插入工单
        TemplateOrderDO templateOrder = TemplateOrderConvert.INSTANCE.convert(createReqVO);
        templateOrderMapper.insert(templateOrder);
        return templateOrder.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean approveMaintenance(TemplateOrderHandlingReqVo templateOrderHandlingReqVo) {
        //修改工单的状态
        TemplateOrderDO templateOrderDO = templateOrderMapper.selectById(templateOrderHandlingReqVo.getBusinessId());
        if (templateOrderDO != null) {
            templateOrderDO.setStatus(Integer.valueOf(MaintenanceAndPatrolOrderStateEnum.COMPLETED.getCode()));
            templateOrderDO.setUserId(SecurityFrameworkUtils.getLoginUserId());
            templateOrderDO.setCompleteEndTime(new Date());
            templateOrderDO.setPeriodEndTime(new Date());
            templateOrderMapper.updateById(templateOrderDO);
        }
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(templateOrderHandlingReqVo);
        if (commonResult.isError()) {
            log.error("维保工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(templateOrderHandlingReqVo), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("维保工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(templateOrderHandlingReqVo), JSONObject.toJSON(commonResult));
        }
        //存入事件中心
        CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_TEMPLATE.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_TEMPLATE.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(MaintenanceAndPatrolOrderStateEnum.COMPLETED.getCode()));
        createReqDTO.setBusinessKey(templateOrderHandlingReqVo.getBusinessId());
        createReqDTO.setUserId(SecurityFrameworkUtils.getLoginUserId());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("修改事件失败！");
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean rejectMaintenance(TemplateOrderHandlingReqVo templateOrderHandlingReqVo) {
        //修改工单的状态
        TemplateOrderDO templateOrderDO = templateOrderMapper.selectById(Long.valueOf(templateOrderHandlingReqVo.getId()));
        if (templateOrderDO != null) {
            templateOrderDO.setStatus(Integer.valueOf(MaintenanceAndPatrolOrderStateEnum.IN_PROGRESS.getCode()));
            templateOrderMapper.updateById(templateOrderDO);
            LambdaQueryWrapper<TemplateOrderDeviceDO> lqwd = Wrappers.lambdaQuery();
            lqwd.eq(true, TemplateOrderDeviceDO::getOrderId, Long.valueOf(templateOrderHandlingReqVo.getId()));
            List<TemplateOrderDeviceDO> respVOList = templateOrderDeviceMapper.selectList(lqwd);
            if (CollUtil.isNotEmpty(respVOList)) {
                respVOList.forEach(e -> {
                    e.setStatus(0);
                    templateOrderDeviceMapper.updateById(e);
                    TemplateOrderDeitemsDO deitemsDO = new TemplateOrderDeitemsDO();
                    deitemsDO.setColumn5("");
                    LambdaQueryWrapper<TemplateOrderDeitemsDO> lambdaQuery = Wrappers.lambdaQuery();
                    lambdaQuery.eq(true, TemplateOrderDeitemsDO::getDeviceInfId, e.getId());
                    templateOrderDeitemsMapper.update(deitemsDO, lambdaQuery);
                });
            }

        }
        TemplateOrderHandlingReqVo reqDTO = new TemplateOrderHandlingReqVo();
        // 不通过审批操作,测试数据
        reqDTO.setBusinessId(templateOrderHandlingReqVo.getId());
        reqDTO.setId(templateOrderHandlingReqVo.getProcTaskId());
        reqDTO.setResult(0);
        reqDTO.setReason(templateOrderHandlingReqVo.getReason());
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", templateOrderDO.getUserId()))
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
    public void handlerMaintenance(TemplateOrderHandleReqVO handleReqVO) {

        //更新工单状态
        TemplateOrderUpdateReqVO templateOrderUpdateReqVO = new TemplateOrderUpdateReqVO();
        templateOrderUpdateReqVO.setStatus(Integer.valueOf(MaintenanceAndPatrolOrderStateEnum.UNDER_REVIEW.getCode()));
        templateOrderUpdateReqVO.setId(handleReqVO.getId());
        templateOrderUpdateReqVO.setPeriodEndTime(new Date());
        this.updateTemplateOrder(templateOrderUpdateReqVO);
        //更新设备是否维保状态
        if (ObjectUtil.isNotNull(handleReqVO) && CollUtil.isNotEmpty(handleReqVO.getDeviceDOList())) {
            handleReqVO.getDeviceDOList().forEach(e -> {
                //查看题目是否都填写了,如果是的话，需要把设备值修改为已经维保了
                boolean result = e.getList().stream().allMatch(element -> element.getColumn5() != null);
                if (result) {
                    //修改所属设备的状态(已维保)
                    LambdaQueryWrapper<TemplateOrderDeviceDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, TemplateOrderDeviceDO::getId, e.getId());
                    TemplateOrderDeviceDO te = new TemplateOrderDeviceDO();
                    te.setStatus(1);
                    templateOrderDeviceMapper.update(te, lqw);
                }
                //修改设备标准的答案
                templateOrderDeitemsMapper.saveOrUpdateBatch(e.getList());
            });
        }
        //处理工单工作流
        TemplateOrderHandlingReqVo handlingReqVo = new TemplateOrderHandlingReqVo();
        handlingReqVo.setId(handleReqVO.getProcTaskId());
        handlingReqVo.setResult(1);
        handlingReqVo.setReason("同意");
        handlingReqVo.setBusinessId(handleReqVO.getId());
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(handlingReqVo);
        if (commonResult.isError()) {
            log.error("维保工单事件: [{}] 审核异常: [{}]", JSONObject.toJSON(handleReqVO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("维保工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(handleReqVO), JSONObject.toJSON(commonResult));
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void createMaintenance(TemplateOrderCreateReqVO createReqVO) {
        //根据租户id指定当前登录用户，主要用于设定流程发起人
        AdminUserRespDTO user = adminUserApi.getProcessUser().getCheckedData();
        if (ObjectUtil.isNull(user)) {
            //没有默认用户
            log.error("当前租户未创建流程默认发起人，保养流程发起失败！租户id:[{}],保养计划id:[{}]",
                    TenantContextHolder.getTenantId(),
                    createReqVO.getPlanId());
            return;
        }
        LoginUser loginUser = new LoginUser()
                .setId(user.getId())
                .setUserType(UserTypeEnum.ADMIN.getValue());
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        //查找一条保养计划
        TemplatePlanDO templatePlanDO = templatePlanMapper.selectById(createReqVO.getPlanId());
        if (ObjectUtil.isNotEmpty(templatePlanDO)) {
            TemplateOrderCreateReqVO templateOrderDO = new TemplateOrderCreateReqVO();
            templateOrderDO.setOrderCode("WB" + System.currentTimeMillis());
            templateOrderDO.setName(templatePlanDO.getMaintenanceName() + System.currentTimeMillis());
            templateOrderDO.setPlanId(templatePlanDO.getId());
            templateOrderDO.setCompleteStartTime(createReqVO.getCompleteStartTime());
            if (ObjectUtil.isNotEmpty(templatePlanDO.getPlanUserId())) {
                templateOrderDO.setUserId(templatePlanDO.getPlanUserId());
            }
            TemplateOrderDO templateOrder = this.createTemplateOrder(templateOrderDO, templatePlanDO.getDispatchStatus(), templatePlanDO.getPlanUserId());

            List<TemplatePlanDeviceDO> planDeviceDOList = templatePlanDeviceMapper.selectList(Wrappers.<TemplatePlanDeviceDO>lambdaQuery()
                    .eq(TemplatePlanDeviceDO::getMaintenancePlanId, templatePlanDO.getId()));
            planDeviceDOList.forEach(e -> {
                TemplateOrderDeviceCreateReqVO templateOrderDeviceDO = new TemplateOrderDeviceCreateReqVO();
                templateOrderDeviceDO.setDeviceId(e.getDeviceId().toString());
                templateOrderDeviceDO.setStatus(0);
                templateOrderDeviceDO.setOrderId(String.valueOf(templateOrder.getId()));
                Long orderDeviceId = templateOrderDeviceService.createTemplateOrderDevice(templateOrderDeviceDO);
                //查询所关联的产品。获取产品关联的项目
                DeviceRespDTO commonResult = deviceApi.getDevice(e.getDeviceId()).getCheckedData();
                LambdaQueryWrapper<PatrolStandardDO> lqws = Wrappers.lambdaQuery();
                lqws.eq(true, PatrolStandardDO::getDeviceTypeId, commonResult.getProductId());
                List<TemplateItemsDO> list = templateItemsMapper.selectListByDeviceTypeId(Long.valueOf(commonResult.getProductId()));
                for (TemplateItemsDO pa : list) {
                    TemplateOrderDeitemsDO patrolOrderDeitemsDO = new TemplateOrderDeitemsDO();
                    patrolOrderDeitemsDO.setDeviceInfId(orderDeviceId.toString());
                    patrolOrderDeitemsDO.setColumn1(pa.getColumn1());
                    patrolOrderDeitemsDO.setItemId(pa.getId().toString());
                    patrolOrderDeitemsDO.setItemsName(pa.getName());
                    patrolOrderDeitemsDO.setColumn2(pa.getColumn2());
                    patrolOrderDeitemsDO.setColumn3(pa.getColumn3());
                    patrolOrderDeitemsDO.setItemsType(Integer.valueOf(pa.getToolType()));
                    templateOrderDeitemsMapper.insert(patrolOrderDeitemsDO);
                }
            });
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void distributionMaintenance(Long id, Long userId, String procTaskId) {
        TemplateOrderDO templateOrderDO1 = templateOrderMapper.selectById(id);
        BpmTaskTodoPageReqDTO dto = new BpmTaskTodoPageReqDTO();
        dto.setProcessInstanceId(templateOrderDO1.getInstanceId());
        LambdaQueryWrapper<TemplateOrderDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, TemplateOrderDO::getStatus, 1);
        TemplateOrderDO templateOrderDO = new TemplateOrderDO();
        templateOrderDO.setId(id);
        templateOrderDO.setStatus(1);
        templateOrderDO.setUserId(userId);
        templateOrderDO.setPeriodEndTime(new Date());
        templateOrderMapper.updateById(templateOrderDO);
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
        createReqDTO.setEventType(EventTypeEnum.MAINTENANCE_TEMPLATE.getValue());
        createReqDTO.setEventName(EventTypeEnum.MAINTENANCE_TEMPLATE.getCode());
        createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
        createReqDTO.setStatus(Integer.valueOf(MaintenanceAndPatrolOrderStateEnum.IN_PROGRESS.getCode()));
        createReqDTO.setBusinessKey(String.valueOf(id));
        createReqDTO.setUserId(userId);
        createReqDTO.setOriginId(userId.toString());
        CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
        if (event.isError() || StringUtils.isBlank(event.getData())) {
            throw exception("修改事件失败！");
        }
        // 通过审批操作
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(templateOrderHandlingReqVo);
        System.out.println(commonResult.getData());
        commonResult.checkError();
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("维保工单事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(templateOrderHandlingReqVo), JSONObject.toJSON(commonResult));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createTemplateOrderByJob() {
        LocalDateTime now = LocalDateTime.now();
        List<TemplatePlanDO> list = templatePlanMapper.selectList(now);
        //获取本日的开始时间和结束时间
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        // 转换为毫秒级时间戳
        long startTimestampMillis = startTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        long endTimestampMillis = endTime.toEpochSecond(ZoneOffset.UTC) * 1000L;
        list.forEach(e -> {
            String cron = e.getCronString();
            if (StrUtil.isBlankIfStr(cron)) {
                log.info(" cron 为空，不执行: [{}]", JSONObject.toJSON(e));
                return;
            }
            //获取cron
            CronPattern cronPattern = CronPattern.of(cron);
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
                matchedDates.forEach(m -> {
                    //根据返回的时间列表,增加工单数据
                    TemplateOrderCreateReqVO createReqVO = new TemplateOrderCreateReqVO();
                    createReqVO.setPlanId(e.getId());
                    m.setHours(m.getHours() + e.getRemindTime());
                    createReqVO.setCompleteStartTime(m);
                    this.createMaintenance(createReqVO);
                });

            }
        });
        return true;
    }

    @Override
    public PageResult<TemplateOrderRespVO> findDeviceMaintenanceList(TemplateOrderDevicePageReqVO pageReqVO) {
        return TemplateOrderConvert.INSTANCE.convertPage(templateOrderMapper.selectLeftPage(pageReqVO));
    }

    @Override
    public List<TemplateOrderDO> exportTemplateOrderExcel(TemplateOrderExportReqVO exportReqVO) {
        return templateOrderMapper.selectExportList(exportReqVO);
    }
}

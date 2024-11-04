package com.sn.platform.module.maintenance.service.report.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.maintenance.controller.admin.report.vo.OrderStatisticsReqVO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceTypeEnum;
import com.sn.platform.module.maintenance.service.report.ReportService;
import com.sn.platform.module.maintenance.service.report.dto.OrderStatisticsQueryDTO;
import com.sn.platform.module.maintenance.service.report.dto.OrderStatisticsResultDTO;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.TENANT_NOT_EXISTS;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表 Service 实现类
 * @date 2024/10/31
 */
@Service
@Validated
@Slf4j
public class ReportServiceImpl implements ReportService {

    @Resource
    private TenantApi tenantApi;

    @Resource
    private TemplateOrderMapper templateOrderMapper;

    @Resource
    private PatrolOrderMapper patrolOrderMapper;

    @Resource
    private RepairOrderMapper repairOrderMapper;

    @Override
    public List<OrderStatisticsResultDTO> getStatusTotal(OrderStatisticsReqVO reqVO) {
        //1、查询园区租户列表
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception(TENANT_NOT_EXISTS);
        }
        List<TenantRespDTO> tenantList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(tenantList)){
            throw exception(TENANT_NOT_EXISTS);
        }
        //2、查询园区工单统计结果
        List<Long> tenantIdList = tenantList.stream()
                .map(TenantRespDTO::getId)
                .collect(Collectors.toList());
        //3、忽略租户
        TenantContextHolder.setIgnore(true);
        //4、执行查询
        OrderStatisticsQueryDTO queryVO = OrderStatisticsQueryDTO.builder()
                .startTime(reqVO.getStartTime())
                .endTime(reqVO.getEndTime())
                .status(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue())
                .tenantIdList(tenantIdList).build();
        //TODO：根据类型处理查询
        List<OrderStatisticsResultDTO> statisticsList = null;
        if (MaintenanceTypeEnum.TEMPLATE.getCode().equals(reqVO.getType())){
            //保养
            queryVO.setStatus(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue());
            statisticsList = templateOrderMapper.countStatusTotal(queryVO);
        }else if(MaintenanceTypeEnum.PATROL.getCode().equals(reqVO.getType())){
            //巡检
            queryVO.setStatus(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue());
            statisticsList = patrolOrderMapper.countStatusTotal(queryVO);
        }else if (MaintenanceTypeEnum.REPAIR.getCode().equals(reqVO.getType())){
            //报修
            queryVO.setStatus(MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue());
            statisticsList = repairOrderMapper.countStatusTotal(queryVO);
        }
        //5、结果处理
        //5.1 默认返回(数据均为0)
        List<OrderStatisticsResultDTO> templateList = tenantList.stream().map(
                tenant -> OrderStatisticsResultDTO.builder()
                        .tenantId(tenant.getId())
                        .tenantName(tenant.getName())
                        .processed(0)
                        .pending(0)
                        .summation(0).build()
        ).collect(Collectors.toList());
        if (CollUtil.isEmpty(statisticsList)){
            //所有租户都没数据
            return templateList;
        }
        //5.2 统计数据填充
        Map<Long, OrderStatisticsResultDTO> statisticsMap = statisticsList.stream()
                .collect(Collectors.toMap(OrderStatisticsResultDTO::getTenantId, vo -> vo));
        templateList.forEach(
                template -> {
                    OrderStatisticsResultDTO match = statisticsMap.get(template.getTenantId());
                    if (ObjectUtil.isNotNull(match)){
                        template.setProcessed(match.getProcessed());
                        template.setPending(match.getPending());
                        template.setSummation(match.getSummation());
                    }
                }
        );
        return templateList;
    }
}

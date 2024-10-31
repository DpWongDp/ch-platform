package com.sn.platform.module.maintenance.service.templatereport;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.maintenance.service.templatereport.dto.TemplateOrderStatisticsQueryDTO;
import com.sn.platform.module.maintenance.service.templatereport.dto.TemplateOrderStatisticsResultDTO;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.TENANT_NOT_EXISTS;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 保养工单报表 Service 实现类
 * @date 2024/10/31
 */
@Service
@Validated
@Slf4j
public class TemplateReportServiceImpl implements TemplateReportService{

    @Resource
    private TenantApi tenantApi;

    @Resource
    private TemplateOrderMapper orderMapper;

    @Override
    public List<TemplateOrderStatisticsResultDTO> getStatusTotal(LocalDateTime startTime, LocalDateTime endTime) {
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
        TemplateOrderStatisticsQueryDTO reqVO = TemplateOrderStatisticsQueryDTO.builder()
                .startTime(startTime)
                .endTime(endTime)
                .status(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue())
                .tenantIdList(tenantIdList).build();
        List<TemplateOrderStatisticsResultDTO> statisticsList = orderMapper.countStatusTotal(reqVO);
        //5、结果处理
        //5.1 默认返回(数据均为0)
        List<TemplateOrderStatisticsResultDTO> templateList = tenantList.stream().map(
                tenant -> TemplateOrderStatisticsResultDTO.builder()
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
        Map<Long, TemplateOrderStatisticsResultDTO> statisticsMap = statisticsList.stream()
                .collect(Collectors.toMap(TemplateOrderStatisticsResultDTO::getTenantId, vo -> vo));
        templateList.forEach(
                template -> {
                    TemplateOrderStatisticsResultDTO match = statisticsMap.get(template.getTenantId());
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

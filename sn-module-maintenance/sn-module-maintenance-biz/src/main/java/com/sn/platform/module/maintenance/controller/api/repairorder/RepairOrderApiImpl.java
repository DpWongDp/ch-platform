package com.sn.platform.module.maintenance.controller.api.repairorder;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.*;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 报修工单 RPC 实现类
 *
 * @author LLD
 * @date 2024/12/2
 */
@RestController
@Validated
public class RepairOrderApiImpl implements RepairOrderApi {

    private final RepairOrderMapper repairOrderMapper;
    private final RepairOrderService repairOrderService;

    public RepairOrderApiImpl(RepairOrderMapper repairOrderMapper, RepairOrderService repairOrderService) {
        this.repairOrderMapper = repairOrderMapper;
        this.repairOrderService = repairOrderService;
    }

    @Override
    @TenantIgnore
    public CommonResult<OrderCountDTO> countFinishRate(BaseCountDTO countDTO) {
        return CommonResult.success(repairOrderMapper.countFinishRate(countDTO));
    }

    @Override
    public CommonResult<List<OrderMonthCountRespDTO>> countByMonth(BaseCountDTO countDTO) {
        if ("1".equals(countDTO.getDeviceLocationCode()) || StringUtils.isBlank(countDTO.getDeviceLocationCode())) {
            TenantContextHolder.setIgnore(true);
        }else if(ChPlatformTenantEnum.F.getCode().equals(countDTO.getDeviceLocationCode())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        }else if (ChPlatformTenantEnum.D.getCode().equals(countDTO.getDeviceLocationCode())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(ChPlatformTenantEnum.D.getTenantId());
        }
        return CommonResult.success(repairOrderService.countByMonth(countDTO));
    }

    @Override
    public CommonResult<List<OrderDayCountRespDTO>> countByDay(BaseCountDTO countDTO) {
        if ("1".equals(countDTO.getDeviceLocationCode()) || StringUtils.isBlank(countDTO.getDeviceLocationCode())) {
            TenantContextHolder.setIgnore(true);
        }else if(ChPlatformTenantEnum.F.getCode().equals(countDTO.getDeviceLocationCode())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        }else if (ChPlatformTenantEnum.D.getCode().equals(countDTO.getDeviceLocationCode())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(ChPlatformTenantEnum.D.getTenantId());
        }
        return CommonResult.success(repairOrderService.countByDay(countDTO));
    }

}

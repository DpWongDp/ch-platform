package com.sn.platform.module.maintenance.controller.api.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.maintenance.api.patrolorder.PatrolOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


/**
 * @author LLD
 * @date 2024/12/2
 */
@RestController
@Validated
public class PatrolOrderApiImpl implements PatrolOrderApi {

    private final PatrolOrderMapper patrolOrderMapper;

    public PatrolOrderApiImpl(PatrolOrderMapper patrolOrderMapper) {
        this.patrolOrderMapper = patrolOrderMapper;
    }

    @Override
    @TenantIgnore
    public CommonResult<OrderCountDTO> countFinishRate(BaseCountDTO countDTO) {
        return CommonResult.success(patrolOrderMapper.countFinishRate(countDTO));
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
        return CommonResult.success(patrolOrderMapper.countByMonth(countDTO));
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
        return CommonResult.success(patrolOrderMapper.countByDay(countDTO));
    }
}

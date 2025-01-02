package com.sn.platform.module.maintenance.controller.api.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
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
        return CommonResult.success(patrolOrderMapper.countByMonth(countDTO));
    }

    @Override
    @TenantIgnore
    public CommonResult<List<OrderDayCountRespDTO>> countByDay(BaseCountDTO countDTO) {
        //转换租户ID
        String locationCode = countDTO.getDeviceLocationCode();
        if (StringUtils.isBlank(locationCode) || "1".equals(locationCode)) {
            // 为1或为空则set所有租户
            List<String> tenantIds = Arrays.stream(ChPlatformTenantEnum.values())
                    .map(ChPlatformTenantEnum::getTenantId)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.toList());

            if (tenantIds.isEmpty()) {
                return CommonResult.success(Collections.emptyList());
            }

            countDTO.setTenantIds(tenantIds);
        } else {
            String tenantId = ChPlatformTenantEnum.findByCode(locationCode);
            if (StringUtils.isNotBlank(tenantId)) {
                countDTO.setTenantIds(Collections.singletonList(tenantId));
            }
        }
        return CommonResult.success(patrolOrderMapper.countByDay(countDTO));
    }
}

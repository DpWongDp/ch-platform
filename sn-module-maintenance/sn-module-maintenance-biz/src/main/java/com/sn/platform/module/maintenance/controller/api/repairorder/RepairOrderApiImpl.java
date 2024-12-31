package com.sn.platform.module.maintenance.controller.api.repairorder;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.RepairOrderDayCountRespDTO;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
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
    @TenantIgnore
    public CommonResult<List<KeyValue<Integer, Object>>> countByMonth() {
        return CommonResult.success(repairOrderService.countByMonth());
    }

    @Override
    public CommonResult<List<RepairOrderDayCountRespDTO>> countByDay(BaseCountDTO countDTO) {
        return CommonResult.success(repairOrderService.countByDay(countDTO));
    }

}

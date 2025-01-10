package com.sn.platform.module.maintenance.controller.api.repairorder;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.CountOrderStatusRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.service.orderreport.OrderReportService;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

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

    private final OrderReportService orderReportService;

    public RepairOrderApiImpl(RepairOrderMapper repairOrderMapper,
                              RepairOrderService repairOrderService,
                              OrderReportService orderReportService) {
        this.repairOrderMapper = repairOrderMapper;
        this.repairOrderService = repairOrderService;
        this.orderReportService = orderReportService;
    }

    @Override
    @TenantIgnore
    public CommonResult<OrderCountDTO> countFinishRate(BaseCountDTO countDTO) {
        return success(repairOrderMapper.countFinishRate(countDTO));
    }

    @Override
    public CommonResult<List<OrderMonthCountRespDTO>> countByMonth(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(repairOrderMapper.countByMonth(countDTO));
    }

    @Override
    public CommonResult<List<OrderDayCountRespDTO>> countByDay(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(repairOrderMapper.countByDay(countDTO));
    }

    @Override
    public CommonResult<List<DeviceTypeOrderCountRespDTO>> countByDeviceType(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(repairOrderMapper.countBySystemCatoryName(countDTO));
    }

    @Override
    public CommonResult<CountOrderStatusRespDTO> countOderStatus(CountOrderStatusReqDTO reqDTO) {
        ParkOrderStatisticsRespVO orderStatisticsRespVO = orderReportService.countOderStatus(reqDTO);
        CountOrderStatusRespDTO result = BeanUtil.toBean(orderStatisticsRespVO, CountOrderStatusRespDTO.class);
        return success(result);
    }

    @Override
    public CommonResult<List<OrderCompletedRateRespDTO>> countRateByDay(CountOrderStatusReqDTO reqDTO) {
        List<OrderCompletedRateRespDTO> resultList = repairOrderService.countRateByDay(reqDTO);
        return success(resultList);
    }
}

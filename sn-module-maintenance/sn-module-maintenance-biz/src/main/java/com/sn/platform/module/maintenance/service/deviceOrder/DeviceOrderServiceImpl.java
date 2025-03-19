package com.sn.platform.module.maintenance.service.deviceOrder;
/**
 * 生产设备工单 Service 实现类
 *
 * @author 广西文船
 */

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.maintenance.controller.admin.deviceorder.vo.DeviceOrderCountRespVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;

@Service
@Validated
@Slf4j
@AllArgsConstructor
public class DeviceOrderServiceImpl implements DeviceOrderService{
    @Resource
    private PatrolOrderMapper patrolOrderMapper;
    @Resource
    private TemplateOrderMapper templateOrderMapper;
    @Resource
    private RepairOrderMapper repairOrderMapper;

    @Override
    public DeviceOrderCountRespVO findDevicOrderCount(String deviceId) {
        DeviceOrderCountRespVO dto=new DeviceOrderCountRespVO();
        dto.setPatrolOrderNum(new BigDecimal(patrolOrderMapper.selectDeviceOrderCount(deviceId)));
        dto.setMaintenanceOrderNum(new BigDecimal(templateOrderMapper.selectDeviceOrderCount(deviceId)));
        LambdaQueryWrapper<RepairOrderDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,RepairOrderDO::getRepairDeviceId,deviceId);
        dto.setRepairOrderNum(new BigDecimal(repairOrderMapper.selectCount(lqw)));
        return dto;
    }
}

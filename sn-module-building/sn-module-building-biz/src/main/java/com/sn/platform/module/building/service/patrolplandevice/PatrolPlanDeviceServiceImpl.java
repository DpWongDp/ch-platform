package com.sn.platform.module.building.service.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.building.dal.mysql.patrolplandevice.PatrolPlanDeviceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.PATROL_PLAN_DEVICE_NOT_EXISTS;

/**
 * 资产计划设备 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class PatrolPlanDeviceServiceImpl implements PatrolPlanDeviceService {

    @Resource
    private PatrolPlanDeviceMapper patrolPlanDeviceMapper;

    @Override
    public Long createPatrolPlanDevice(PatrolPlanDeviceSaveReqVO createReqVO) {
        // 插入
        PatrolPlanDeviceDO patrolPlanDevice = BeanUtils.toBean(createReqVO, PatrolPlanDeviceDO.class);
        patrolPlanDeviceMapper.insert(patrolPlanDevice);
        // 返回
        return patrolPlanDevice.getId();
    }

    @Override
    public void updatePatrolPlanDevice(PatrolPlanDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validatePatrolPlanDeviceExists(updateReqVO.getId());
        // 更新
        PatrolPlanDeviceDO updateObj = BeanUtils.toBean(updateReqVO, PatrolPlanDeviceDO.class);
        patrolPlanDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolPlanDevice(Long id) {
        // 校验存在
        validatePatrolPlanDeviceExists(id);
        // 删除
        patrolPlanDeviceMapper.deleteById(id);
    }

    private void validatePatrolPlanDeviceExists(Long id) {
        if (patrolPlanDeviceMapper.selectById(id) == null) {
            throw exception(PATROL_PLAN_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public PatrolPlanDeviceDO getPatrolPlanDevice(Long id) {
        return patrolPlanDeviceMapper.selectById(id);
    }

    @Override
    public PageResult<PatrolPlanDeviceDO> getPatrolPlanDevicePage(PatrolPlanDevicePageReqVO pageReqVO) {
        return patrolPlanDeviceMapper.selectPage(pageReqVO);
    }

}
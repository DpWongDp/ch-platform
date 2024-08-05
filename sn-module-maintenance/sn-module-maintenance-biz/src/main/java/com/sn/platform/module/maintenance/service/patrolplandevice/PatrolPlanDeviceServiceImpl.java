package com.sn.platform.module.maintenance.service.patrolplandevice;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolplandevice.PatrolPlanDeviceConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolplandevice.PatrolPlanDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_PLAN_DEVICE_NOT_EXISTS;

/**
 * 巡检关联设备 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolPlanDeviceServiceImpl implements PatrolPlanDeviceService {

    @Resource
    private PatrolPlanDeviceMapper patrolPlanDeviceMapper;

    @Override
    public Long createPatrolPlanDevice(PatrolPlanDeviceCreateReqVO createReqVO) {
        // 插入
        PatrolPlanDeviceDO patrolPlanDevice = PatrolPlanDeviceConvert.INSTANCE.convert(createReqVO);
        patrolPlanDeviceMapper.insert(patrolPlanDevice);
        // 返回
        return patrolPlanDevice.getId();
    }

    @Override
    public void updatePatrolPlanDevice(PatrolPlanDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolPlanDeviceExists(updateReqVO.getId());
        // 更新
        PatrolPlanDeviceDO updateObj = PatrolPlanDeviceConvert.INSTANCE.convert(updateReqVO);
        patrolPlanDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolPlanDevice(Long id) {
        // 校验存在
        validatePatrolPlanDeviceExists(id);
        // 删除
        patrolPlanDeviceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private PatrolPlanDeviceDO validatePatrolPlanDeviceExists(Long id) {
        PatrolPlanDeviceDO result = patrolPlanDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(PATROL_PLAN_DEVICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPatrolPlanDevice(Set<Long> ids) {
        // 校验存在
        validatePatrolPlanDeviceExists(ids);
        // 删除
        patrolPlanDeviceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PatrolPlanDeviceDO> validatePatrolPlanDeviceExists(Set<Long> ids) {
        List<PatrolPlanDeviceDO> resultList = patrolPlanDeviceMapper
            .selectList(PatrolPlanDeviceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(PatrolPlanDeviceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_PLAN_DEVICE_NOT_EXISTS.getCode(),
            PATROL_PLAN_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PatrolPlanDeviceDO getPatrolPlanDevice(Long id) {
        return patrolPlanDeviceMapper.selectById(id);
    }

    @Override
    public List<PatrolPlanDeviceDO> getPatrolPlanDeviceList(Collection<Long> ids) {
        return patrolPlanDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolPlanDeviceDO> getPatrolPlanDevicePage(PatrolPlanDevicePageReqVO pageReqVO) {
        return patrolPlanDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PatrolPlanDeviceDO> getPatrolPlanDeviceList(PatrolPlanDeviceExportReqVO exportReqVO) {
        return patrolPlanDeviceMapper.selectList(exportReqVO);
    }

}

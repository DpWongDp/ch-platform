package com.sn.platform.module.maintenance.service.patrolorderdevice;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolorderdevice.PatrolOrderDeviceConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_ORDER_DEVICE_NOT_EXISTS;

/**
 * 巡检工单关联设备管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolOrderDeviceServiceImpl implements PatrolOrderDeviceService {

    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;

    @Override
    public Long createPatrolOrderDevice(PatrolOrderDeviceCreateReqVO createReqVO) {
        // 插入
        PatrolOrderDeviceDO patrolOrderDevice = PatrolOrderDeviceConvert.INSTANCE.convert(createReqVO);
        patrolOrderDeviceMapper.insert(patrolOrderDevice);
        // 返回
        return patrolOrderDevice.getId();
    }

    @Override
    public void updatePatrolOrderDevice(PatrolOrderDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolOrderDeviceExists(updateReqVO.getId());
        // 更新
        PatrolOrderDeviceDO updateObj = PatrolOrderDeviceConvert.INSTANCE.convert(updateReqVO);
        patrolOrderDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolOrderDevice(Long id) {
        // 校验存在
        validatePatrolOrderDeviceExists(id);
        // 删除
        patrolOrderDeviceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private PatrolOrderDeviceDO validatePatrolOrderDeviceExists(Long id) {
        PatrolOrderDeviceDO result = patrolOrderDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(PATROL_ORDER_DEVICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPatrolOrderDevice(Set<Long> ids) {
        // 校验存在
        validatePatrolOrderDeviceExists(ids);
        // 删除
        patrolOrderDeviceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PatrolOrderDeviceDO> validatePatrolOrderDeviceExists(Set<Long> ids) {
        List<PatrolOrderDeviceDO> resultList = patrolOrderDeviceMapper
            .selectList(PatrolOrderDeviceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(PatrolOrderDeviceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_ORDER_DEVICE_NOT_EXISTS.getCode(),
            PATROL_ORDER_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PatrolOrderDeviceDO getPatrolOrderDevice(Long id) {
        return patrolOrderDeviceMapper.selectById(id);
    }

    @Override
    public List<PatrolOrderDeviceDO> getPatrolOrderDeviceList(Collection<Long> ids) {
        return patrolOrderDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolOrderDeviceDO> getPatrolOrderDevicePage(PatrolOrderDevicePageReqVO pageReqVO) {
        return patrolOrderDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PatrolOrderDeviceDO> getPatrolOrderDeviceList(PatrolOrderDeviceExportReqVO exportReqVO) {
        return patrolOrderDeviceMapper.selectList(exportReqVO);
    }

    @Override
    public List<PatrolOrderDeviceDO> getAllPatrolOrderDeviceList() {
        return patrolOrderDeviceMapper.selectList(new PatrolOrderDeviceExportReqVO());
    }

}

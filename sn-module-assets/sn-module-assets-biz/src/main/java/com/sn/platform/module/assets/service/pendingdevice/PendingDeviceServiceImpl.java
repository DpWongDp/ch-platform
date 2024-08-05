package com.sn.platform.module.assets.service.pendingdevice;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDevicePageReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceUpdateReqVO;
import com.sn.platform.module.assets.convert.pendingdevice.PendingDeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import com.sn.platform.module.assets.dal.mysql.pendingdevice.PendingDeviceMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import org.apache.commons.collections4.SetUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PENDING_DEVICE_NOT_EXISTS;

/**
 * 运行时长待定设备 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class PendingDeviceServiceImpl implements PendingDeviceService {

    @Resource
    private PendingDeviceMapper pendingDeviceMapper;

    @Override
    public Long createPendingDevice(PendingDeviceCreateReqVO createReqVO) {
        // 插入
        PendingDeviceDO pendingDevice = PendingDeviceConvert.INSTANCE.convert(createReqVO);
        pendingDeviceMapper.insert(pendingDevice);
        // 返回
        return pendingDevice.getId();
    }

    @Override
    public void updatePendingDevice(PendingDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validatePendingDeviceExists(updateReqVO.getId());
        // 更新
        PendingDeviceDO updateObj = PendingDeviceConvert.INSTANCE.convert(updateReqVO);
        pendingDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deletePendingDevice(Long id) {
        // 校验存在
        validatePendingDeviceExists(id);
        // 删除
        pendingDeviceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private PendingDeviceDO validatePendingDeviceExists(Long id) {
        PendingDeviceDO result = pendingDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(PENDING_DEVICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPendingDevice(Set<Long> ids) {
        // 校验存在
        validatePendingDeviceExists(ids);
        // 删除
        pendingDeviceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PendingDeviceDO> validatePendingDeviceExists(Set<Long> ids) {
        List<PendingDeviceDO> resultList = pendingDeviceMapper
            .selectList(PendingDeviceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(PendingDeviceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PENDING_DEVICE_NOT_EXISTS.getCode(),
            PENDING_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PendingDeviceDO getPendingDevice(Long id) {
        return pendingDeviceMapper.selectById(id);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.PENDING_DEVICE_BY_CODE, key = "#deviceCode",
            unless = "#result == null")
    public PendingDeviceDO getPendingDeviceByCode(String deviceCode) {
        return pendingDeviceMapper.selectOne(Wrappers.<PendingDeviceDO>lambdaQuery()
                .eq(PendingDeviceDO::getDeviceCode, deviceCode));
    }

    @Override
    public List<PendingDeviceDO> getPendingDeviceList(Collection<Long> ids) {
        return pendingDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PendingDeviceDO> getPendingDevicePage(PendingDevicePageReqVO pageReqVO) {
        return pendingDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PendingDeviceDO> getPendingDeviceList(PendingDeviceExportReqVO exportReqVO) {
        return pendingDeviceMapper.selectList(exportReqVO);
    }

    @Override
    public List<PendingDeviceDO> getAllPendingDeviceList() {
        return pendingDeviceMapper.selectList(new PendingDeviceExportReqVO());
    }

}
